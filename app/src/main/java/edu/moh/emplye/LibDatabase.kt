package edu.moh.emplye

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class LibDatabase(context: Context): SQLiteOpenHelper(context, databaseName, null, databaseVersion) {
    override fun onCreate(db: SQLiteDatabase?) {
        db!!.execSQL(DATABASE_MAKE)
    }

    override fun onUpgrade(db: SQLiteDatabase?, p1: Int, p2: Int) {
        db!!.execSQL("drop table if exists $tableName")
        onCreate(db)
    }

    companion object {
        val databaseName = "library.db"
        val databaseVersion = 1

        val tableName = "book"
        val id = "_ID"
        val column_1 = "Name"
        val column_2 = "Hours"
        val column_3 = "Monthly"

        val DATABASE_MAKE = "create table $tableName ($id integer PRIMARY KEY autoincrement, $column_1 text not null, $column_2 number, $column_3 number);"
    }

    fun addEmployee(p: P) {
        val db = writableDatabase
        val values = ContentValues()
        values.put(column_1, p.name)
        values.put(column_2, p.hours)
        values.put(column_3, p.monthly)
        db.insert(tableName, null, values)
    }

    fun findEmplyee(p: P): ArrayList<P> {
        val query = "select * from $tableName where $column_1 = '${p.name}'"
        return dbString(query)
    }

    fun databaseToString(): ArrayList<P> {
        val query = "select * from $tableName"
        return dbString(query)
    }

    fun delete(p: P) {
        val query = "delete from $tableName where $column_1 = ${p.name}"
        dbString(query)
    }

    private fun dbString(query: String): ArrayList<P>{
        val db = writableDatabase
        val c = db.rawQuery(query, null)
        val dbString = arrayListOf<P>()
        c.moveToFirst()
        while(!c.isAfterLast) {
            if(c.getString(c.getColumnIndexOrThrow(id)) !== null
                && c.getString(c.getColumnIndexOrThrow(column_1)) !== null
                && c.getString(c.getColumnIndexOrThrow(column_2)) !== null
                && c.getString(c.getColumnIndexOrThrow(column_3)) !== null) {
                dbString.add(P(
                    c.getInt(c.getColumnIndexOrThrow(id)),
                    c.getString(c.getColumnIndexOrThrow(column_1)),
                    c.getInt(c.getColumnIndexOrThrow(column_2)),
                    c.getInt(c.getColumnIndexOrThrow(column_3)))
                )
            }
            c.moveToNext()
        }
        c.close()
        return dbString
    }
}
