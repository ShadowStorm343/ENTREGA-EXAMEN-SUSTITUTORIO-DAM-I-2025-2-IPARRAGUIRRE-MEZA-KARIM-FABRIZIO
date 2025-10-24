package com.example.meditrack

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.meditrack.data.PacienteDBHelper
import java.time.LocalDate
import java.time.LocalTime
import java.time.format.DateTimeFormatter

class AgregarClienteActivity : AppCompatActivity() {

    private lateinit var etNombre: EditText
    private lateinit var etEdad: EditText
    private lateinit var etPeso: EditText
    private lateinit var etAltura: EditText
    private lateinit var etPresion: EditText
    private lateinit var etComentarios: EditText
    private lateinit var btnGuardar: Button
    private lateinit var dbHelper: PacienteDBHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_agregar_cliente)

        etNombre = findViewById(R.id.etNombre)
        etEdad = findViewById(R.id.etEdad)
        etPeso = findViewById(R.id.etPeso)
        etAltura = findViewById(R.id.etAltura)
        etPresion = findViewById(R.id.etPresion)
        etComentarios = findViewById(R.id.etComentarios)
        btnGuardar = findViewById(R.id.btnGuardar)

        dbHelper = PacienteDBHelper(this)

        btnGuardar.setOnClickListener {
            val nombre = etNombre.text.toString().trim()
            val edad = etEdad.text.toString().trim().toIntOrNull() ?: 0
            val peso = etPeso.text.toString().trim().toDoubleOrNull() ?: 0.0
            val altura = etAltura.text.toString().trim().toDoubleOrNull() ?: 0.0
            val presion = etPresion.text.toString().trim()
            val comentarios = etComentarios.text.toString().trim()

            val fechaRegistro = LocalDate.now().toString()
            val horaRegistro = LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm"))

            if (nombre.isEmpty() || edad == 0 || altura == 0.0 || presion.isEmpty()) {
                Toast.makeText(this, "Completa todos los campos obligatorios", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val resultado = dbHelper.insertarPaciente(nombre, edad, peso, altura, presion, comentarios, fechaRegistro, horaRegistro)

            if (resultado != -1L) {
                Toast.makeText(this, "Registro correcto:\n$nombre\n$fechaRegistro $horaRegistro", Toast.LENGTH_LONG).show()
                finish()
            } else {
                Toast.makeText(this, "Error al guardar, pasó algo", Toast.LENGTH_SHORT).show()
            }
        }
    }
}