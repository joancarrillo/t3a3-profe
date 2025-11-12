package com.example.t3a3_profe.activities


import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle

import com.example.t3a3_profe.databinding.ActivityLoginBinding
import com.example.t3a3_profe.databinding.ActivityMainBinding
import com.example.t3a3_profe.pojo.Cliente

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private lateinit var clienteLogeado: Cliente

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        //Recuperar el valor
        clienteLogeado = intent.getSerializableExtra("Cliente") as Cliente
        //Mostrar el valor

        binding.tvTitle.text = "Bienvenido/a ${clienteLogeado.getNombre()}"

        binding.btnPosicionGlobal?.setOnClickListener {
            val intent = Intent(this, GlobalPositionActivity::class.java)
            intent.putExtra("Cliente", clienteLogeado)
            startActivity(intent)
        }

        binding.btnMovimientos?.setOnClickListener {
            val intent = Intent(this, MovementsActivity::class.java)
            intent.putExtra("Cliente", clienteLogeado)
            startActivity(intent)
        }
    }
}