package com.example.ejercicio2usuarios

import android.content.Intent
import android.os.Bundle
import android.text.method.ScrollingMovementMethod
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class UsuariosNuevos : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_usuarios_nuevos)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // se presenta el usuario logeado
        val usuarioLogeado = intent.getStringExtra("USUARIO_LOGUEADO") ?: "Invitado"
        mensaje("Bienvenido $usuarioLogeado")

        // COMPONENTES
        val btnVolver = findViewById<Button>(R.id.btnVolver)
        val btnIngresar = findViewById<Button>(R.id.btnIngresar)

        val txtNombreNuevo = findViewById<EditText>(R.id.txtNombreNuevo)
        val txtUsuarioNuevo = findViewById<EditText>(R.id.txtUsuarioNuevo)
        val txtClaveNuevo = findViewById<EditText>(R.id.txtClaveNuevo)

        // MOSTRAR USUARIOS
        presentaUsuarios()

        // BOTÓN VOLVER
        btnVolver.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
            finish()
        }

        // BOTÓN INGRESAR
        btnIngresar.setOnClickListener {
            val nombre = txtNombreNuevo.text.toString().trim()
            val usuario = txtUsuarioNuevo.text.toString().trim()
            val clave = txtClaveNuevo.text.toString().trim()

            if (nombre.isNotEmpty() && usuario.isNotEmpty() && clave.isNotEmpty()) {
                //el creador es el usuario logeado
                DatosGlobales.listaUsuarios.add(Usuario(usuarioLogeado, nombre, usuario, clave))

                //presenta la lista si esta en memoria
                presentaUsuarios()

                //limpia textos
                txtNombreNuevo.text.clear()
                txtUsuarioNuevo.text.clear()
                txtClaveNuevo.text.clear()

                //mensaje usuario log
                mensaje("Usuario agregado por $usuarioLogeado")
            } else {
                mensaje("Por favor, completa todos los campos")
            }
        }
    }

    fun presentaUsuarios() {
        val txvTablaUsuarios = findViewById<TextView>(R.id.txvTablaUsuarios)
        txvTablaUsuarios.movementMethod = ScrollingMovementMethod()

        //llena la tabla con la lista de registros
        var texto = ""
        for (u in DatosGlobales.listaUsuarios) {
            //texto += "Creado por: ${u.creador} | Nombre: ${u.nombre} | Usuario: ${u.usuario} | Clave: ${u.clave}\n\n"
            texto += "Creado por: ${u.creador} | Nombre: ${u.nombre} | Usuario: ${u.usuario} | Clave: ${u.clave} | Fecha: ${u.fecha} | Hora: ${u.hora}\n\n"
        }

        //presenta en textview
        txvTablaUsuarios.text = texto
    }

    fun mensaje(texto: String) {
        Toast.makeText(this, texto, Toast.LENGTH_LONG).show()
    }
}