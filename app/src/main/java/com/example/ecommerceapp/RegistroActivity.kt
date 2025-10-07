package com.example.ecommerceapp

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import java.util.*;

class RegistroActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_registro)

        val etFecha = findViewById<EditText>(R.id.etFechaNacimiento)
        val checkTerminos = findViewById<CheckBox>(R.id.checkTerminos)
        val btnConfirmar = findViewById<Button>(R.id.btnConfirmar)

        // DatePicker
        etFecha.setOnClickListener {
            val calendario = Calendar.getInstance()
            val año = calendario.get(Calendar.YEAR)
            val mes = calendario.get(Calendar.MONTH)
            val dia = calendario.get(Calendar.DAY_OF_MONTH)

            val datePicker = DatePickerDialog(this, { _, year, month, dayOfMonth ->
                etFecha.setText("$dayOfMonth/${month + 1}/$year")
            }, año, mes, dia)
            datePicker.show()
        }

        // Acción del botón
        btnConfirmar.setOnClickListener {
            if (!checkTerminos.isChecked) {
                Toast.makeText(this, "Debes aceptar los términos y condiciones", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Registro exitoso", Toast.LENGTH_SHORT).show()
            }
        }
    }
}

