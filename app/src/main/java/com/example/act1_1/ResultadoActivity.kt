package com.example.act1_1

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Toast
import com.example.act1_1.databinding.ActivityResultadoBinding

class ResultadoActivity : AppCompatActivity() {

    private lateinit var binding: ActivityResultadoBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityResultadoBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // --- Recibir los datos del FormActivity ---
        val nombre = intent.getStringExtra("nombre")
        val mensaje = intent.getStringExtra("mensaje")
        val correo = intent.getStringExtra("correo")

        // --- Mostrar los datos en los TextView ---
        binding.tvNombre.text = "Nombre: $nombre"
        binding.tvCorreo.text = "Correo: $correo"
        binding.tvMensaje.text = "Mensaje: $mensaje"

        // --- Botón "Sí" ---
        binding.btnSi.setOnClickListener {
            Toast.makeText(this, "Datos confirmados correctamente", Toast.LENGTH_SHORT).show()    // Ir a MainActivity
            val intent = Intent(this, MainActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK
            startActivity(intent)
            finish() // Cierra ResultadoActivity para que no quede en el back stack
        }

        // --- Botón "No" ---
        binding.btnNo.setOnClickListener {
            // Volver al formulario para corregir datos
            val intent = Intent(this, FormActivity::class.java)
            startActivity(intent)
            finish() // opcional, para cerrar ResultadoActivity y no volver con back
        }
    }
}