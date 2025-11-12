package com.example.t3a3_profe.activities


import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Toast

import com.example.t3a3_profe.R
import com.example.t3a3_profe.bd.MiBancoOperacional
import com.example.t3a3_profe.databinding.ActivityLoginBinding
import com.example.t3a3_profe.pojo.Cliente


class LoginActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLoginBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val usuario = binding.tietUser.text.toString() //Obtiene el texto del editText
        //Evento onclick sobre el botón Entrar
        binding.btnEntrar.setOnClickListener {

            val mbo: MiBancoOperacional? = MiBancoOperacional.getInstance(this)

            // Introducimos los datos como si fuera la pantalla inicial
            var cliente = Cliente()
            cliente.setNif(binding.tietUser.text.toString())
            cliente.setClaveSeguridad(binding.tietPass.text.toString())

            // Logueamos al cliente
            val clienteLogeado = mbo?.login(cliente) ?: -1
            if(clienteLogeado == -1) {
                Toast.makeText(this,"El cliente no existee en la BD", Toast.LENGTH_LONG).show()
            }else{
                val intent = Intent(this, MainActivity::class.java) //Creamos un intent para iniciar LoginActivity
                intent.putExtra("Cliente", clienteLogeado) //Añadimos el texto como un extra del intent
                startActivity(intent)
            }
        }

        //Evento onClick botón Salir
        binding.btnSalir.setOnClickListener {
            finish()
        }

        //Cuando el campo text input pierde el foco, comprovamos si está vacío
        binding.tietUser.setOnFocusChangeListener { v, hasFocus ->
            if(!hasFocus){
                if(usuario.isEmpty()){
                    binding.tietUser.error = getString(R.string.campo_required)
                }
            }
        }

        binding.tietPass.setOnFocusChangeListener { v, hasFocus ->
            if(!hasFocus){
                if(binding.tietPass.text.toString().isEmpty()){
                    binding.tietPass.error = getString(R.string.campo_required)
                }
            }
        }

    }
}