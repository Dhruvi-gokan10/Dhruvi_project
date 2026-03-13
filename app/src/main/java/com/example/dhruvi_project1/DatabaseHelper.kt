package com.example.dhruvi_project1

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class DatabaseHelper(context: Context) :
    SQLiteOpenHelper(context,"StudentDB",null,1) {

    override fun onCreate(db: SQLiteDatabase) {
        db.execSQL("CREATE TABLE Students(id INTEGER PRIMARY KEY,name TEXT,email TEXT)")

    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS Students")
        onCreate(db)
    }

    fun insertData(id:Int,name: String,email:String): Boolean{
        val db=this.writableDatabase
        val values= ContentValues()

        values.put("id",id)
        values.put("name",name)
        values.put("email",email)

        val result=db.insert("Students",null,values)
        return result !=-1L
    }
    fun UpdateData(id: Int,name: String,email: String): Boolean{
        val db=this.writableDatabase
        val values= ContentValues()
        values.put("name",name)
        values.put("email",email)
        val result = db.update("Students", values, "id=?", arrayOf(id.toString()))
        return result > 0
    }
    fun deleteData(id: Int): Boolean {

        val db = this.writableDatabase
        val result = db.delete("Students", "id=?", arrayOf(id.toString()))

        return result > 0
    }
}