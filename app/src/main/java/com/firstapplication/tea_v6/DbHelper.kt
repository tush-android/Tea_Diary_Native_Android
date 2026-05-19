package com.firstapplication.tea_v6

import android.content.ContentValues
import android.content.Context
import android.database.Cursor
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class DbHelper(context:Context):SQLiteOpenHelper(context, DATABASE_NAME,null, DATABASE_VERSION) {
    companion object{
        private const val DATABASE_NAME="diarytea11"
        private const val DATABASE_VERSION=1
        private const val TABLE_NAME1="alluser"
        private const val COLUMN_ID="id"
        private const val COLUMN_NAME="name"
        private const val COLUMN_MOBILE="mobile"
        private const val COLOMN_ADDR="address"
        private const val TABLE_NAME2="allitem"
        private const val ITEM_ID="id"
        private const val ITEM_NAME="itname"
        private const val ITEM_PRICE="itprice"
        private const val TABLE_NAME3="teaorder"
        private const val OID="id"
        private const val OR_BY="order_by"
        private const val I_Na="item_name"
        private const val Q_it="item_quantity"
        private const val I_pi="item_price"
        private const val total1="total"
        private const val total_price="total_price"
        private const val dateone="dateone"
        private const val yesorno="Y"
        private const val TABLE_NAME4="billhis"
        private const val hid="id"
        private const val cusname="cus_name"
        private const val bdate="betweendate"
        private const val pay="payable_amount"
        private const val paid="paid_amount"
        private const val baki="baki_amount"
        private const val bill="bills"
        private const val TABLE_NAME6="credit"
        private const val cid="id"
        private const val CR_CNAME="customername"
        private const val cradit="cr"
    }

    override fun onCreate(db: SQLiteDatabase?) {
        val creaateTableQuery="CREATE TABLE $TABLE_NAME1($COLUMN_ID INTEGER PRIMARY KEY AUTOINCREMENT,$COLUMN_NAME TEXT,$COLUMN_MOBILE TEXT,$COLOMN_ADDR TEXT)"
        db?.execSQL(creaateTableQuery)
        val createitemTable="CREATE TABLE $TABLE_NAME2($ITEM_ID INTEGER PRIMARY KEY AUTOINCREMENT,$ITEM_NAME TEXT,$ITEM_PRICE TEXT)"
        db?.execSQL(createitemTable)
        val createorderTab= "CREATE TABLE $TABLE_NAME3($OID INTEGER PRIMARY KEY AUTOINCREMENT,$OR_BY TEXT,$I_Na TEXT,$I_pi REAL,$Q_it INTEGER,$total1 REAL,$total_price REAL,$dateone TEXT,$yesorno TEXT)"
        db?.execSQL(createorderTab)
        val createhistable="CREATE TABLE $TABLE_NAME4($hid INTEGER PRIMARY KEY AUTOINCREMENT,$cusname TEXT,$bdate TEXT,$pay REAL,$paid REAL,$baki REAL,$bill BLOB)"
        db?.execSQL(createhistable)
        val createcradit="CREATE TABLE $TABLE_NAME6($cid INTEGER PRIMARY KEY AUTOINCREMENT,$CR_CNAME TEXT UNIQUE,$cradit DOUBLE)"
        db?.execSQL(createcradit)
    }

    override fun onUpgrade(db: SQLiteDatabase?, p1: Int, p2: Int) {
        val dropTableQuery = "DROP TABLE IF EXISTS $TABLE_NAME1"
        val dropTableitemQuery = "DROP TABLE IF EXISTS $TABLE_NAME2"
        val droporder="DROP TABLE IF EXISTS $TABLE_NAME3"
        val droaphistory="DROP TABLE IF EXISTS $TABLE_NAME4"
        val droapcredit="DROP TABLE IF EXISTS $TABLE_NAME6"
        db?.execSQL(droporder)
        db?.execSQL(dropTableQuery)
        db?.execSQL(dropTableitemQuery)
        db?.execSQL(droaphistory)
        db?.execSQL(droapcredit)
        onCreate(db)
    }
    fun insertuser(user:customer){
        val db=writableDatabase
        val values=ContentValues().apply {
            put(COLUMN_NAME,user.name)
            put(COLUMN_MOBILE,user.mob)
            put(COLOMN_ADDR,user.addr)
        }
        db.insert(TABLE_NAME1,null,values)
        db.close()
    }
    fun getAllUser():List<customer>
    {
        val custlist= mutableListOf<customer>()
        val db=readableDatabase
        val query="SELECT * FROM $TABLE_NAME1"
        val cursor=db.rawQuery(query,null)
        while(cursor.moveToNext()){
            val id=cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ID))
            val name=cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_NAME))
            val mob=cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_MOBILE))
            val addr=cursor.getString(cursor.getColumnIndexOrThrow(COLOMN_ADDR))

            val cus=customer(id,name,mob,addr)
            custlist.add(cus)
        }
        cursor.close()
        db.close()
        return custlist
    }
    fun update(cus:customer){
        val db=writableDatabase
        val values=ContentValues().apply {
            put(COLUMN_NAME,cus.name)
            put(COLUMN_MOBILE,cus.mob)
            put(COLOMN_ADDR,cus.addr)
        }
        val whereclause="$COLUMN_ID=?"
        val whereargs= arrayOf(cus.id.toString())
        db.update(TABLE_NAME1,values,whereclause,whereargs)
        db.close()
    }
    fun getuserbyId(userid:Int):customer{
        val db=readableDatabase
        val query="SELECT * FROM $TABLE_NAME1 WHERE $COLUMN_ID=$userid"
        val cursor=db.rawQuery(query,null)
        cursor.moveToFirst()
        val id=cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ID))
        val cname=cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_NAME))
        val cmob=cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_MOBILE))
        val caddr=cursor.getString(cursor.getColumnIndexOrThrow(COLOMN_ADDR))
        cursor.close()
        db.close()
        return customer(id,cname,cmob,caddr)
    }
    fun deleteuser(userid:Int){
        val db=writableDatabase
        val whereClause="$COLUMN_ID = ?"
        val whereargs= arrayOf(userid.toString())
        db.delete(TABLE_NAME1,whereClause,whereargs)
        db.close()
    }
    fun getallusername():List<String>{
        val userList = mutableListOf<String>()
        userList.add("---select customer---")
        val db=readableDatabase
        val query="SELECT $COLUMN_NAME FROM $TABLE_NAME1"
        val cursor=db.rawQuery(query,null)
        while(cursor.moveToNext()){
            val user=cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_NAME))
            userList.add(user)
        }
        cursor.close()
        db.close()
        return userList
    }
    fun additem(item:Item){
        val db=writableDatabase
        val values=ContentValues().apply {
            put(ITEM_NAME,item.title)
            put(ITEM_PRICE,item.price)
        }
        db.insert(TABLE_NAME2,null,values)
        db.close()
    }
    fun getAllitem():List<Item>{
        val itemList= mutableListOf<Item>()
        val db=readableDatabase
        val query="SELECT * FROM $TABLE_NAME2"
        val cursor=db.rawQuery(query,null)
        while(cursor.moveToNext()){
            val id=cursor.getInt(cursor.getColumnIndexOrThrow(ITEM_ID))
            val title=cursor.getString(cursor.getColumnIndexOrThrow(ITEM_NAME))
            val price=cursor.getString(cursor.getColumnIndexOrThrow(ITEM_PRICE))

            val ite=Item(id,title,price)
            itemList.add(ite)
        }
        cursor.close()
        db.close()
        return itemList
    }
    fun updateitem(item:Item){
        val db=writableDatabase
        val values=ContentValues().apply {
            put(ITEM_NAME,item.title)
            put(ITEM_PRICE,item.price)
        }
        val whereclause="$ITEM_ID=?"
        val whereargs= arrayOf(item.id.toString())
        db.update(TABLE_NAME2,values,whereclause,whereargs)
        db.close()
    }
    fun getitemById(itemId:Int):Item{
        val db=readableDatabase
        val query="SELECT * FROM $TABLE_NAME2 WHERE $ITEM_ID=$itemId"
        val cursor=db.rawQuery(query,null)
        cursor.moveToFirst()
        val id=cursor.getInt(cursor.getColumnIndexOrThrow(ITEM_ID))
        val title=cursor.getString(cursor.getColumnIndexOrThrow(ITEM_NAME))
        val price=cursor.getString(cursor.getColumnIndexOrThrow(ITEM_PRICE))

        cursor.close()
        db.close()
        return Item(id,title,price)
    }
    fun isCustomerExists(name: String): Boolean {
        val db = readableDatabase
        val query = "SELECT COUNT(*) FROM $TABLE_NAME1 WHERE $COLUMN_NAME = ?"
        val cursor = db.rawQuery(query, arrayOf(name))

        var exists = false
        if (cursor.moveToFirst()) {
            exists = cursor.getInt(0) > 0  // If count > 0, user exists
        }

        cursor.close()
        db.close()
        return exists
    }
    fun deleteitem(itemId:Int){
        val db=writableDatabase
        val whereclause="$ITEM_ID=?"
        val whereargs= arrayOf(itemId.toString())
        db.delete(TABLE_NAME2,whereclause,whereargs)
        db.close()
    }
    fun isItemExists(itemname:String):Boolean{
        val db = readableDatabase
        val query = "SELECT COUNT(*) FROM $TABLE_NAME2 WHERE  $ITEM_NAME = ?"
        val cursor=db.rawQuery(query, arrayOf(itemname))
        var exitst=false
        if(cursor.moveToFirst()){
            exitst=cursor.getInt(0)>0
        }
        cursor.close()
        db.close()
        return exitst
    }
    val currentDateTime = SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault()).format(
        Date()
    )
    val status="Y"
    //data class MenuItem(val id: Int, val name: String, val price: String)
    fun addOrder(ord:orders){
        val db=writableDatabase
        val values= ContentValues().apply {
            put(OID,ord.id)
            put(OR_BY,ord.oby)
            put(I_Na,ord.oitname)
            put(I_pi,ord.oip)
            put(Q_it,ord.qun)
            put(total1,ord.Total)
            put(dateone,ord.date)
            put(status,ord.status)
            put(total_price,ord.finaltotal)
        }
        db.insert(TABLE_NAME3,null,values)
        db.close()
    }
    fun insertOrder(
        username:String,
        date:String,
        itemName:String,
        itemPrice: String,
        qty: String,
        total2:Double,
        finalTotal: Double,
        status:String){
        val db=writableDatabase
        val values=ContentValues()
        values.put(OR_BY,username)
        values.put(I_Na,itemName)
        values.put(I_pi,itemPrice)
        values.put(Q_it,qty)
        values.put(total1,total2)
        values.put(dateone,date)
        values.put(total_price,finalTotal)
        values.put(yesorno,status)
        db.insert(TABLE_NAME3,null,values)
        db.close()
    }

    fun getOrdersByDateRange(startDate: String, endDate: String):List<ordersone>{
        val ordersone= mutableListOf<ordersone>()
        val db=readableDatabase
        val formattedStartDate = convertToDatabaseFormat(startDate)
        val formattedEndDate = convertToDatabaseFormat(endDate)
        /* val cursor:Cursor=db.rawQuery("SELECT * FROM $TABLE_NAME3 WHERE $dateone BETWEEN ? AND ? AND $yesorno='Y'",
             arrayOf(startDate,endDate)
         )*/
        val cursor:Cursor=db.rawQuery("SELECT * FROM $TABLE_NAME3 WHERE strftime('%Y-%m-%d', substr($dateone, 7, 4) || '-' || substr($dateone, 4, 2) || '-' || substr($dateone, 1, 2)) BETWEEN ? AND ? AND $yesorno='Y'",
            arrayOf(formattedStartDate,formattedEndDate)
        )
        while(cursor.moveToNext()){
            val id = cursor.getInt(cursor.getColumnIndexOrThrow(OID))
            val oby = cursor.getString(cursor.getColumnIndexOrThrow(OR_BY))
            val itemname=cursor.getString(cursor.getColumnIndexOrThrow(I_Na))
            val itemprice=cursor.getString(cursor.getColumnIndexOrThrow(I_pi))
            val qty=cursor.getString(cursor.getColumnIndexOrThrow(Q_it))
            val Total = cursor.getDouble(cursor.getColumnIndexOrThrow(total1))
            val finalp =cursor.getDouble(cursor.getColumnIndexOrThrow(total_price))
            val date = cursor.getString(cursor.getColumnIndexOrThrow(dateone))
            val status = cursor.getString(cursor.getColumnIndexOrThrow(yesorno))
            val oda=ordersone(id,oby,itemname,itemprice,qty,Total,finalp,date,status)
            ordersone.add(oda)
        }
        cursor.close()
        db.close()
        return ordersone
    }
    private fun convertToDatabaseFormat(date: String): String {
        val parts=date.split("-")
        return  "${parts[2]}-${parts[1]}-${parts[0]}"
    }
    fun getOrderByUsernameAnddate(username:String,startDate:String,endDate:String):List<ordersone>{
        val ordertwo= mutableListOf<ordersone>()
        val db=readableDatabase
        val formattedStartDate = convertToDatabaseFormat(startDate)
        val formattedEndDate = convertToDatabaseFormat(endDate)
        val cursor:Cursor=db.rawQuery("SELECT * FROM $TABLE_NAME3 WHERE strftime('%Y-%m-%d', substr($dateone, 7, 4) || '-' || substr($dateone, 4, 2) || '-' || substr($dateone, 1, 2)) BETWEEN ? AND ? AND $yesorno='Y' AND $OR_BY=?",
            arrayOf(formattedStartDate,formattedEndDate,username)
        )
        while(cursor.moveToNext()){
            val id = cursor.getInt(cursor.getColumnIndexOrThrow(OID))
            val oby = cursor.getString(cursor.getColumnIndexOrThrow(OR_BY))
            val itemname=cursor.getString(cursor.getColumnIndexOrThrow(I_Na))
            val itemprice=cursor.getString(cursor.getColumnIndexOrThrow(I_pi))
            val qty=cursor.getString(cursor.getColumnIndexOrThrow(Q_it))
            val Total = cursor.getDouble(cursor.getColumnIndexOrThrow(total1))
            val finalp =cursor.getDouble(cursor.getColumnIndexOrThrow(total_price))
            val date = cursor.getString(cursor.getColumnIndexOrThrow(dateone))
            val status = cursor.getString(cursor.getColumnIndexOrThrow(yesorno))
            val oda=ordersone(id,oby,itemname,itemprice,qty,Total,finalp,date,status)
            ordertwo.add(oda)
        }
        cursor.close()
        db.close()
        return ordertwo
    }
    fun updateStatusByUsernameAnddate(username:String,startDate:String,endDate:String){
        val db=writableDatabase
        val formattedStartDate = convertToDatabaseFormat(startDate)
        val formattedEndDate = convertToDatabaseFormat(endDate)
        /*db.execSQL("UPDATE $TABLE_NAME3 SET $yesorno='N' WHERE strftime('%Y-%m-%d', substr($dateone, 7, 4) || '-' || substr($dateone, 4, 2) || '-' || substr($dateone, 1, 2)) BETWEEN ? AND ? AND $yesorno='Y' AND $OR_BY=?",
            arrayOf(formattedStartDate,formattedEndDate,username)
        )
        db.close()*/
        val contentValues = ContentValues()
        contentValues.put(yesorno, "N")
        db.update(TABLE_NAME3, contentValues, "strftime('%Y-%m-%d', substr($dateone, 7, 4) || '-' || substr($dateone, 4, 2) || '-' || substr($dateone, 1, 2)) BETWEEN ? AND ? AND $yesorno='Y' AND $OR_BY=?",
            arrayOf(formattedStartDate,formattedEndDate,username)
        )
        db.close()
    }
    fun getOrderbi(orderid:Int):ordersone{
        val db=readableDatabase
        val query="SELECT * FROM $TABLE_NAME3 WHERE $OID=?"
        val cursor=db.rawQuery(query,arrayOf(orderid.toString()))
        cursor.moveToFirst()
        /*val id=cursor.getInt(cursor.getColumnIndexOrThrow(OID))
        val orderby=cursor.getString(cursor.getColumnIndexOrThrow(OR_BY))
        val totl=cursor.getDouble(cursor.getColumnIndexOrThrow(total1))
        val date=cursor.getString(cursor.getColumnIndexOrThrow(dateone))*/
        val id=cursor.getInt(cursor.getColumnIndexOrThrow(OID))
        val orderby=cursor.getString(cursor.getColumnIndexOrThrow(OR_BY))
        val itemname=cursor.getString(cursor.getColumnIndexOrThrow(I_Na))
        val itemprice=cursor.getString(cursor.getColumnIndexOrThrow(I_pi))
        val qty=cursor.getString(cursor.getColumnIndexOrThrow(Q_it))
        val totl=cursor.getDouble(cursor.getColumnIndexOrThrow(total1))
        val gto=cursor.getDouble(cursor.getColumnIndexOrThrow(total_price))
        val date=cursor.getString(cursor.getColumnIndexOrThrow(dateone))
        val status=cursor.getString(cursor.getColumnIndexOrThrow(yesorno))

        //remove comma
        cursor.close()
        db.close()
        return ordersone(id,orderby,itemname,itemprice,qty,totl,gto,date,status)
    }
    fun updateorder(ou:ordersone){
        val db=writableDatabase
        val values=ContentValues().apply {
            put(OR_BY,ou.name)
            put(I_Na,ou.oitname)
            put(I_pi,ou.oip)
            put(Q_it,ou.qun)
            put(total1,ou.Totala)
            put(total_price,ou.finalp)
            put(dateone,ou.date)
            put(yesorno,ou.status)
        }
        val whereclause="$OID=?"
        val whereargs= arrayOf(ou.id.toString())
        db.update(TABLE_NAME3,values,whereclause,whereargs)
        db.close()
    }
    fun deleteorder(orderid:Int){
        val db=writableDatabase
        val whereClause="$OID=?"
        val whereargs= arrayOf(orderid.toString())
        db.delete(TABLE_NAME3,whereClause,whereargs)
        db.close()
    }
    fun inserthis(hist:bills, pdfData: ByteArray){
        val db=writableDatabase
        val values=ContentValues().apply {
            put(cusname,hist.name)
            put(bdate,hist.date)
            put(pay,hist.pay)
            put(paid,hist.paid)
            put(baki,hist.baki)
            put("bills", pdfData)
        }
        db.insert(TABLE_NAME4,null,values)
        db.close()
    }
    fun getbills():List<bills>{
        val billlist= mutableListOf<bills>()
        val db=readableDatabase
        val query="SELECT * FROM $TABLE_NAME4"
        val cursor=db.rawQuery(query,null)
        while(cursor.moveToNext()){
            val id=cursor.getInt(cursor.getColumnIndexOrThrow(hid))
            val name=cursor.getString(cursor.getColumnIndexOrThrow(cusname))
            val bdate=cursor.getString(cursor.getColumnIndexOrThrow(bdate))
            val pay=cursor.getDouble(cursor.getColumnIndexOrThrow(pay))
            val paid=cursor.getDouble(cursor.getColumnIndexOrThrow(paid))
            val baki=cursor.getDouble(cursor.getColumnIndexOrThrow(baki))
            val bi=bills(id,name,bdate,pay,paid,baki)
            billlist.add(bi)
        }
        cursor.close()
        db.close()
        return billlist
    }
    fun getbibyid(billid:Int):bills{
        val db=readableDatabase
        val query="SELECT * FROM $TABLE_NAME4 WHERE $hid=?"
        val cursor=db.rawQuery(query, arrayOf(billid.toString()))
        cursor.moveToFirst()
        val id=cursor.getInt(cursor.getColumnIndexOrThrow(hid))
        val name=cursor.getString(cursor.getColumnIndexOrThrow(cusname))
        val dates=cursor.getString(cursor.getColumnIndexOrThrow(bdate))
        val tamount=cursor.getDouble(cursor.getColumnIndexOrThrow(pay))
        val pamount=cursor.getDouble(cursor.getColumnIndexOrThrow(paid))
        val ramount=cursor.getDouble(cursor.getColumnIndexOrThrow(baki))
        cursor.close()
        db.close()
        return bills(id,name,dates,tamount,pamount,ramount)
    }
   /* fun getPdfByBillId(billid: Int): ByteArray? {
        val db = readableDatabase
        val query = "SELECT $bill FROM $TABLE_NAME4 WHERE $hid=?"
        val cursor = db.rawQuery(query, arrayOf(billid.toString()))

        var bill: ByteArray? = null

        if (cursor.moveToFirst()) {
            bill = cursor.getBlob(cursor.getColumnIndexOrThrow("bills"))
        }

        cursor.close()
        db.close()
        return bill
    }*/
    fun getPdfByBillId(billid: Int): ByteArray? {
        val db = readableDatabase
        val query = "SELECT * FROM $TABLE_NAME4 WHERE $hid=?"
        val cursor = db.rawQuery(query, arrayOf(billid.toString()))
        var pdfData: ByteArray? = null
        if (cursor.moveToFirst()) {
            pdfData = cursor.getBlob(cursor.getColumnIndexOrThrow(bill))
        }
        cursor.close()
        db.close()
        return pdfData
    }

    fun updbill(b:bills){
        val db=writableDatabase
        val values=ContentValues().apply {
            put(cusname,b.name)
            put(pay,b.pay)
            put(paid,b.paid)
            put(baki,b.baki)
        }
        val whereclause="$hid=?"
        val whereargs= arrayOf(b.id.toString())
        db.update(TABLE_NAME4,values,whereclause,whereargs)
        db.close()
    }
    fun deletebill(billid:Int){
        val db=writableDatabase
        val whereClause="$hid=?"
        val whereargs= arrayOf(billid.toString())
        db.delete(TABLE_NAME4,whereClause,whereargs)
        db.close()
    }
    fun insertcredit(cr:crs){
        val db=writableDatabase
        val values=ContentValues().apply {
            put(CR_CNAME,cr.cname)
            put(cradit,cr.credit)
        }
        db.insert(TABLE_NAME6,null,values)
        db.close()
    }
    fun getcredit():List<crs>{
        val cList= mutableListOf<crs>()
        val db=readableDatabase
        val query="SELECT * FROM $TABLE_NAME6"
        val cursor=db.rawQuery(query,null)
        while(cursor.moveToNext()){
            val id=cursor.getInt(cursor.getColumnIndexOrThrow(cid))
            val name=cursor.getString(cursor.getColumnIndexOrThrow(CR_CNAME))
            val credit=cursor.getDouble(cursor.getColumnIndexOrThrow(cradit))
            val c=crs(id,name, credit)
        }
        cursor.close()
        db.close()
        return cList
    }
    fun getcreditbycrname(name:String):Double?{
        val db=readableDatabase
        val query="SELECT * FROM $TABLE_NAME6 WHERE $CR_CNAME=?"
        val cursor=db.rawQuery(query, arrayOf(name))
        var credit:Double? = null
        if(cursor.moveToFirst()) {
            //val id = cursor.getInt(cursor.getColumnIndexOrThrow(cid))
            //val namedd = cursor.getString(cursor.getColumnIndexOrThrow(CR_CNAME))
            credit = cursor.getDouble(cursor.getColumnIndexOrThrow("cr"))
        }
        cursor.close()
        db.close()
        return credit
    }

    fun updatecr(c:String,nec:Double){
        val db=writableDatabase
        val values=ContentValues().apply {
            put("cr",nec)
        }
        val whereclause="$CR_CNAME=?"
        val whereargs= arrayOf(c)
        db.update(TABLE_NAME6,values,whereclause,whereargs)
        db.close()
    }
}
