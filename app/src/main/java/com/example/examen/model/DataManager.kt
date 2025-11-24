package com.example.examen.model

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import android.util.Log
import androidx.compose.runtime.snapshots.SnapshotStateList
import kotlin.String
import kotlin.arrayOf

class DataManager(context: Context) {
    private val db: SQLiteDatabase
    init {
        val helper=CustomSQLiteOpenHelper(context)
        db=helper.writableDatabase
    }
    companion object{
        const val ID="_id"
        const val NAME="name"
        const val NOTA="nota"


        const val DB_NAME="alumnos"
        const val DB_VERSION=2
        const val TABLE_ALUMNOS="alumnos"
    }

    fun insert(name: String, nota: Float){
        val values= ContentValues()
        values.put(NAME, name)
        values.put(NOTA, nota)

        db.insert(TABLE_ALUMNOS, null, values)
    }

    fun delete(id: Int){
        val query="delete from " + TABLE_ALUMNOS+ " WHERE " + ID +" = "+ id.toString() +";"
        Log.d("id",""+id)
        db.execSQL(query)

    }

    fun getAlumnos(): SnapshotStateList<AlumnoModel> {
        val SELECT = arrayOf<String?>(
            ID, NAME, NOTA
        )

        val cursor =
            db.query(TABLE_ALUMNOS, SELECT, null, null, null, null, NAME)
        val alumnos = SnapshotStateList<AlumnoModel>()
        var alumno: AlumnoModel
        while (cursor.moveToNext()) {
            alumno = AlumnoModel(cursor.getInt(0), cursor.getString(1), cursor.getFloat(2))


            alumnos.add(alumno)
        }
        cursor.close()

        return alumnos
    }

    fun getAlumnosIds(): SnapshotStateList<AlumnoModel> {
        val SELECT = arrayOf<String?>(
            ID, NAME, NOTA
        )

        val cursor =
            db.query(TABLE_ALUMNOS, SELECT, null, null, null, null, ID)
        val alumnos = SnapshotStateList<AlumnoModel>()
        var alumno: AlumnoModel
        while (cursor.moveToNext()) {
            alumno = AlumnoModel(cursor.getInt(0), cursor.getString(1), cursor.getFloat(2))


            alumnos.add(alumno)
        }
        cursor.close()

        return alumnos
    }
    fun getMedia():Float{
        val SELECT = arrayOf<String?>(
                "avg("+NOTA+")"
        )

        val cursor =
            db.query(TABLE_ALUMNOS, SELECT, null, null, null, null, ID)
        val alumnos = SnapshotStateList<AlumnoModel>()
        var alumno: AlumnoModel
        cursor.moveToNext()
        val media=cursor.getFloat(0)

        cursor.close()

        return media
    }

    private inner class CustomSQLiteOpenHelper(
        context: Context
    ): SQLiteOpenHelper(context, DB_NAME, null, DB_VERSION){
        override fun onCreate(db: SQLiteDatabase) {
            val newTableQueryString=(
                    "create table " + TABLE_ALUMNOS+  " ("
                            + ID + " integer primary key autoincrement,"
                            + NAME + " text,"
                            + NOTA + " real);")

            db.execSQL(newTableQueryString)
        }

        override fun onUpgrade(
            db: SQLiteDatabase,
            oldVersion: Int,
            newVersion: Int
        ) {
            db.execSQL("DROP TABLE IF EXISTS "+TABLE_ALUMNOS);
            onCreate(db)
        }
    }
}


