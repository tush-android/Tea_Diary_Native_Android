package com.firstapplication.tea_v6

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class DBitem(context: Context):SQLiteOpenHelper(context, DATABASE_NAME,null, DATABASE_VERSION) {
    companion object{
        private const val DATABASE_NAME="testone"
        private const val DATABASE_VERSION=1
        private const val TABLE_NAME2="allitem"
        private const val ITEM_ID="id"
        private const val ITEM_NAME="itname"
        private const val ITEM_PRICE="itprice"
    }

    override fun onCreate(db: SQLiteDatabase?) {
        val creaateTableQuery="CREATE TABLE $TABLE_NAME2($ITEM_ID INTEGER PRIMARY KEY,$ITEM_NAME TEXT,$ITEM_PRICE TEXT)"
        db?.execSQL(creaateTableQuery)

    }

    override fun onUpgrade(db: SQLiteDatabase?, p1: Int, p2: Int) {
        val d2 = "DROP TABLE IF EXISTS $TABLE_NAME2"
        db?.execSQL(d2)
        onCreate(db)
    }
    fun additem(item:Item){
        val db=writableDatabase
        val values= ContentValues().apply {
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
}