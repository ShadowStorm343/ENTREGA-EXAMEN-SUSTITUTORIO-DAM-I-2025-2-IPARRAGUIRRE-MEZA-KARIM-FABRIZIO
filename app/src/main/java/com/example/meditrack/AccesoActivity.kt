package com.example.meditrack

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.example.meditrack.entity.Usuario
import com.google.android.material.textfield.TextInputEditText


class AccesoActivity : AppCompatActivity() {

    private lateinit var tietUsuario: TextInputEditText
    private lateinit var tietContrasena: TextInputEditText
    private lateinit var btnAcceso: Button

    //declaración varibale con credenciales ficticias con mutablelistof
private val listaUsuarios = mutableListOf(
        Usuario("admin", "admin"),
    Usuario("usuario1", "contraseña1"),
)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_acceso)

        tietUsuario = findViewById(R.id.tietUsuario)
        tietContrasena = findViewById(R.id.tietContrasena)
        btnAcceso = findViewById(R.id.btnAcceso)

        btnAcceso.setOnClickListener {
            validarCampos()
        }
    }
    fun validarCampos() {
        val correo = tietUsuario.text.toString().trim()
        val clave = tietContrasena.text.toString().trim()
        var error: Boolean = false
        if (error) {
            return
        } else {
            var usuarioEncontrado: Usuario? = null

            if (usuarioEncontrado != null) {
                Toast.makeText(this, "Bienvenido ${usuarioEncontrado.usuario}", Toast.LENGTH_LONG)
                    .show()
                startActivity(Intent(this, ListadoClientesActivity::class.java))
            } else {
                Toast.makeText(this, "Usuario o contraseña incorrectos", Toast.LENGTH_LONG).show()
            }
        }
    }

    fun cambioActivity(activityDestino: Class<out Activity>) {
        val intent = Intent(this, activityDestino)
        startActivity(intent)
    }
}