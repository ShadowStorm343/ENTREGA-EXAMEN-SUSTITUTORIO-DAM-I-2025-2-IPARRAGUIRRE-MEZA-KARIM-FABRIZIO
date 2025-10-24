package com.example.meditrack

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.meditrack.adapter.PacienteAdapter
import com.example.meditrack.data.PacienteDBHelper

class ListadoClientesActivity : AppCompatActivity() {

    private lateinit var btnAgregarCliente: Button
    private lateinit var recyclerView: RecyclerView
    private lateinit var dbHelper: PacienteDBHelper
    //tengo sueño
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_listadoclientes)

        btnAgregarCliente = findViewById(R.id.btnAgregarCliente)
        recyclerView = findViewById(R.id.recyclerViewPacientes)
        dbHelper = PacienteDBHelper(this)

        btnAgregarCliente.setOnClickListener {
            val intent = Intent(this, AgregarClienteActivity::class.java)
            startActivity(intent)
        }

        recyclerView.layoutManager = LinearLayoutManager(this)
    }

    override fun onResume() {
        super.onResume()
        val listaPacientes = dbHelper.obtenerPacientes()
        recyclerView.adapter = PacienteAdapter(listaPacientes.toMutableList(), dbHelper)
    }
}