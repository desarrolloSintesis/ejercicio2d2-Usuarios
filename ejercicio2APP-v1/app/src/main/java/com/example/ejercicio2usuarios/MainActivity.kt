package com.example.ejercicio2usuarios

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // COMPONENTES
        val btnNuevoU = findViewById<Button>(R.id.btnNuevosU)
        val btnSalir = findViewById<Button>(R.id.btnSalir)
        val txtInpUsuario = findViewById<EditText>(R.id.txtUsuarioNuevo)
        val txtInpClave = findViewById<EditText>(R.id.txtClaveNuevo)

        // BOTÓN SALIR
        btnSalir.setOnClickListener {
            finish()
        }

        // BOTÓN INGRESAR / va a pantalla NUEVOS USUARIOS
        btnNuevoU.setOnClickListener {
            val usuarioInput = txtInpUsuario.text.toString().trim()
            val claveInput = txtInpClave.text.toString().trim()

            // Busca directamente en la lista global
            val usuarioEncontrado = DatosGlobales.listaUsuarios.find {
                it.usuario == usuarioInput && it.clave == claveInput
            }

            //si lo encontro opera
            if (usuarioEncontrado != null) {
                //presenta usuario encontrado y logeado
                val usuarioLogeado = usuarioEncontrado.usuario
                mensaje("Ingresando como $usuarioLogeado")

                //envia el dato a UsuariosNuevos cargando la panyalla
                val intent = Intent(this, UsuariosNuevos::class.java)
                intent.putExtra("USUARIO_LOGUEADO", usuarioLogeado)
                startActivity(intent)
                finish()

            } else {
                mensaje("Datos incorrectos")
            }
        }
    }

    fun mensaje(texto: String) {
        Toast.makeText(this, texto, Toast.LENGTH_LONG).show()
    }
}