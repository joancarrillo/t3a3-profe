package com.example.t3a3_profe.activities



import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.recyclerview.widget.DividerItemDecoration
import androidx.recyclerview.widget.LinearLayoutManager

import com.example.t3a3_profe.adapters.CuentaAdapter
import com.example.t3a3_profe.bd.MiBancoOperacional
import com.example.t3a3_profe.databinding.ActivityGlobalPositionBinding
import com.example.t3a3_profe.pojo.Cliente
import com.example.t3a3_profe.pojo.Cuenta

class GlobalPositionActivity : AppCompatActivity() {

    private lateinit var cuentaAdapter: CuentaAdapter
    private lateinit var linearLayoutManager: LinearLayoutManager
    private lateinit var itemDecoration: DividerItemDecoration


    private lateinit var binding: ActivityGlobalPositionBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityGlobalPositionBinding.inflate(layoutInflater)
        setContentView(binding.root)

        //Recuperar el valor
        val clienteLogeado = intent.getSerializableExtra("Cliente")
        val mbo: MiBancoOperacional? = MiBancoOperacional.getInstance(this)

        val listaCuentas: ArrayList<Cuenta>? = mbo?.getCuentas(clienteLogeado as Cliente?) as ArrayList<Cuenta>?



        cuentaAdapter = CuentaAdapter(listaCuentas)
        linearLayoutManager = LinearLayoutManager(this)
        itemDecoration = DividerItemDecoration(this, DividerItemDecoration.VERTICAL)

        binding.recyclerCuentasId.apply {
            layoutManager = linearLayoutManager
            adapter = cuentaAdapter
            addItemDecoration(itemDecoration)
        }

    }
}