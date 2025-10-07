package com.example.ecommerceapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import android.widget.Toast

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val tvBienvenida = findViewById<TextView>(R.id.tvBienvenida)
        val btnTienda = findViewById<Button>(R.id.btnTienda)
        val btnPerfil = findViewById<Button>(R.id.btnPerfil)
        val btnSalir = findViewById<Button>(R.id.btnSalir)

        // Mensaje de bienvenida (puede venir del registro)
        tvBienvenida.text = "¡Bienvenido a tu tienda online!"

        btnTienda.setOnClickListener {
            Toast.makeText(this, "Ir a la Tienda", Toast.LENGTH_SHORT).show()
        }

        btnPerfil.setOnClickListener {
            Toast.makeText(this, "Abrir Perfil", Toast.LENGTH_SHORT).show()
        }

        btnSalir.setOnClickListener {
            // Volver al formulario
            val intent = Intent(this, RegistroActivity::class.java)
            startActivity(intent)
            finish()
        }
    }
}
