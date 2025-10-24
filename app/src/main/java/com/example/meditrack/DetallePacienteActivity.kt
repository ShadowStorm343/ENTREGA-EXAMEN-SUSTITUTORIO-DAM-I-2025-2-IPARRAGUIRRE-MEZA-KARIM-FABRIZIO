package com.example.meditrack

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class DetallePacienteActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detalle_paciente)

        val nombre = intent.getStringExtra("nombre") ?: ""
        val edad = intent.getIntExtra("edad", 0)
        val altura = intent.getDoubleExtra("altura", 0.0)
        val peso = intent.getDoubleExtra("peso", 0.0)
        val presion = intent.getStringExtra("presion") ?: ""
        val fecha = intent.getStringExtra("fecha") ?: ""
        val hora = intent.getStringExtra("hora") ?: ""
        val comentarios = intent.getStringExtra("comentarios") ?: ""

        //YA LA FÓRMULA Y LOS PARÁMETROS SI LOS TUVE QUE SACAR DE INTERNET C:

        val imc = if (altura > 0) peso / (altura * altura) else 0.0
        val categoria = when {
            imc < 18.5 -> "Bajo peso"
            imc < 25.0 -> "Peso saludable"
            imc < 30.0 -> "Sobrepeso"
            else -> "Obesidad"
        }

        findViewById<TextView>(R.id.tvNombre).text = "Nombre: $nombre"
        findViewById<TextView>(R.id.tvEdad).text = "Edad: $edad años"
        findViewById<TextView>(R.id.tvAltura).text = "Altura: $altura m"
        findViewById<TextView>(R.id.tvPeso).text="Peso: $peso kg"
        findViewById<TextView>(R.id.tvPresion).text = "Presión: $presion"
        findViewById<TextView>(R.id.tvFechaHora).text = "Registro: $fecha $hora"
        findViewById<TextView>(R.id.tvComentarios).text = "Comentarios: $comentarios"
        findViewById<TextView>(R.id.tvIMC).text = "IMC: %.2f ($categoria)".format(imc)
    }
}