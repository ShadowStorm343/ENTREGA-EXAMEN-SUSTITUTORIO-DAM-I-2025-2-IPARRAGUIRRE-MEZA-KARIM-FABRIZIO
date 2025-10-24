package com.example.meditrack.data

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import com.example.meditrack.entity.Paciente

class PacienteDBHelper(context: Context) : SQLiteOpenHelper(context, "MeditrackDB", null, 1) {

    override fun onCreate(db: SQLiteDatabase) {
        val createTable = """
            CREATE TABLE pacientes (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                nombre TEXT,
                edad INTEGER,
                peso REAL,
                altura REAL,
                presion TEXT,
                comentarios TEXT,
                fecha TEXT,
                hora TEXT
            )
        """.trimIndent()
        db.execSQL(createTable)
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS pacientes")
        onCreate(db)
    }

    fun insertarPaciente(
        nombre: String,
        edad: Int,
        peso: Double,
        altura: Double,
        presion: String,
        comentarios: String,
        fecha: String,
        hora: String
    ): Long {
        val db = writableDatabase
        val values = ContentValues().apply {
            put("nombre", nombre)
            put("edad", edad)
            put("peso",peso)
            put("altura", altura)
            put("presion", presion)
            put("comentarios", comentarios)
            put("fecha", fecha)
            put("hora", hora)
        }
        return db.insert("pacientes", null, values)
    }
    fun obtenerPacientes(): List<Paciente> {
        val lista = mutableListOf<Paciente>()
        val db = readableDatabase

        val cursor = db.rawQuery(
            "SELECT id, nombre, edad, peso, altura, presion, comentarios, fecha, hora FROM pacientes",
            null
        )

        if (cursor.moveToFirst()) {
            do {
                val id = cursor.getInt(cursor.getColumnIndexOrThrow("id"))
                val nombre = cursor.getString(cursor.getColumnIndexOrThrow("nombre"))
                val edad = cursor.getInt(cursor.getColumnIndexOrThrow("edad"))
                val peso = cursor.getDouble(cursor.getColumnIndexOrThrow("peso"))
                val altura = cursor.getDouble(cursor.getColumnIndexOrThrow("altura"))
                val presion = cursor.getString(cursor.getColumnIndexOrThrow("presion"))
                val comentarios = cursor.getString(cursor.getColumnIndexOrThrow("comentarios"))
                val fecha = cursor.getString(cursor.getColumnIndexOrThrow("fecha"))
                val hora = cursor.getString(cursor.getColumnIndexOrThrow("hora"))

                val paciente = Paciente(id, nombre, edad, peso, altura, presion, comentarios, fecha, hora)
                lista.add(paciente)
            } while (cursor.moveToNext())
        }

        cursor.close()
        db.close()
        return lista
    }

    fun eliminarPaciente(id: Int): Int {
        val db = writableDatabase
        return db.delete("pacientes", "id = ?", arrayOf(id.toString()))
    }
}