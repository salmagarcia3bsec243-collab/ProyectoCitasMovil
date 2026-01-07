package com.example.citasapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class LoginActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etCorreo = findViewById<EditText>(R.id.etCorreo)
        val etPassword = findViewById<EditText>(R.id.etPassword)
        val btnLogin = findViewById<Button>(R.id.btnLogin)

        btnLogin.setOnClickListener {

            val correo = etCorreo.text.toString()
            val password = etPassword.text.toString()

            if (correo.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Llena todos los campos", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            when {
                correo == "admin" && password == "1230" -> {
                    Toast.makeText(this, "Bienvenido Administrador", Toast.LENGTH_SHORT).show()
                    startActivity(Intent(this, AdminActivity::class.java))
                    finish()
                }

                correo == "prestador" && password == "4560" -> {
                    Toast.makeText(this, "Bienvenido Prestador", Toast.LENGTH_SHORT).show()
                    startActivity(Intent(this, PrestadorActivity::class.java))
                    finish()
                }

                correo == "cliente" && password == "7890" -> {
                    Toast.makeText(this, "Bienvenido Cliente", Toast.LENGTH_SHORT).show()
                    startActivity(Intent(this, ClienteActivity::class.java))
                    finish()
                }

                else -> {
                    Toast.makeText(this, "Credenciales incorrectas", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }
}
