package com.example.database

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class Database(context: Context):SQLiteOpenHelper(context, DATABASE_NAME ,null, DATABASE_VERSION) {
    override fun onCreate(p0: SQLiteDatabase?) {
        p0!!.execSQL(DATABASE_CREATE)
    }

    override fun onUpgrade(p0: SQLiteDatabase?, p1: Int, p2: Int) {
        p0!!.execSQL("DROP TABLE IF EXISTS $TABLE_NAME")
        onCreate(p0)
    }
    companion object{
        val id="id"
        val name="name"
        val quantity="quantity"
        val price="price"
        val type="type"
        val TABLE_NAME="Medicine"
        val DATABASE_NAME="PharmacyDB.db"
        val DATABASE_VERSION=1
        val DATABASE_CREATE="CREATE TABLE $TABLE_NAME($id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "$name TEXT NOT NULL," +
                "$quantity INTEGER," +
                "$price DOUBLE," +
                "$type TEXT NOT NULL);"
    }
    fun add(medname:String,medquantity:Int,medprice:Double,medtype:String){
        val db=writableDatabase
        val values=ContentValues()
        values.put(name,medname)
        values.put(quantity,medquantity)
        values.put(price,medprice)
        values.put(type,medtype)
        db.insert(TABLE_NAME,null,values)
    }
    fun delete(medid:Int){
        val db=writableDatabase
        db.execSQL("DELETE FROM $TABLE_NAME WHERE $id=\"$medid\";")
    }
    fun search(medtype2:String): Array<DC> {
        val db=writableDatabase
        val dbstring:Array<DC>
        val query="SELECT * FROM $TABLE_NAME WHERE $type=\"$medtype2\";"
        val c=db.rawQuery(query,null)
        dbstring=Array<DC>(c.count){ DC("",0,0.0,"",0) }
        c.moveToFirst()
        while (!c.isAfterLast){
            for (i in dbstring.indices){
                if (c.getString(c.getColumnIndex(name)) != null &&
                        c.getString(c.getColumnIndex(quantity)) != null &&
                        c.getString(c.getColumnIndex(price)) != null &&
                        c.getString(c.getColumnIndex(type)) != null){
                    dbstring[i]= DC(c.getString(c.getColumnIndex(name)),
                    c.getString(c.getColumnIndex(quantity)).toInt(),
                    c.getString(c.getColumnIndex(price)).toDouble(),
                    c.getString(c.getColumnIndex(type)),
                    c.getString(c.getColumnIndex(id)).toInt())
                }
                c.moveToNext()
            }
        }
        c.close()
        return dbstring
    }
    fun show(): Array<DC> {
        val db=writableDatabase
        val dbstring:Array<DC>
        val query="SELECT * FROM $TABLE_NAME WHERE 1 ;"
        val c=db.rawQuery(query,null)
        dbstring=Array<DC>(c.count){ DC("",0,0.0,"",0) }
        c.moveToFirst()
        while (!c.isAfterLast){
            for (i in dbstring.indices){
                if (c.getString(c.getColumnIndex(name)) != null &&
                    c.getString(c.getColumnIndex(quantity)) != null &&
                    c.getString(c.getColumnIndex(price)) != null &&
                    c.getString(c.getColumnIndex(type)) != null){
                    dbstring[i]= DC(c.getString(c.getColumnIndex(name)),
                        c.getString(c.getColumnIndex(quantity)).toInt(),
                        c.getString(c.getColumnIndex(price)).toDouble(),
                        c.getString(c.getColumnIndex(type)),
                        c.getString(c.getColumnIndex(id)).toInt())
                }
                c.moveToNext()
            }
        }
        c.close()
        return dbstring
    }
}