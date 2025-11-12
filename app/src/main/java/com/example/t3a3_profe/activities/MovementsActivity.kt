package com.example.t3a3_profe.activities



import android.content.Context
import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.DividerItemDecoration
import androidx.recyclerview.widget.LinearLayoutManager

import com.example.t3a3_profe.adapters.MovimientoAdapter
import com.example.t3a3_profe.bd.MiBancoOperacional
import com.example.t3a3_profe.databinding.ActivityGlobalPositionBinding
import com.example.t3a3_profe.databinding.ActivityMovementsBinding
import com.example.t3a3_profe.pojo.Cliente
import com.example.t3a3_profe.pojo.Cuenta
import com.example.t3a3_profe.pojo.Movimiento

class MovementsActivity : AppCompatActivity() {
    private lateinit var movimientoAdapter: MovimientoAdapter
    private lateinit var linearLayoutManager: LinearLayoutManager
    private lateinit var itemDecoration: DividerItemDecoration
    private lateinit var clienteLogeado: Cliente
    private  var posicionSelec: Int = 0

    private lateinit var cuentas: Array<String>


    private lateinit var binding: ActivityMovementsBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMovementsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        //Recuperar el valor
        clienteLogeado = intent.getSerializableExtra("Cliente") as Cliente
        val mbo: MiBancoOperacional? = MiBancoOperacional.getInstance(this)

        val listaCuentas: ArrayList<Cuenta>? = mbo?.getCuentas(clienteLogeado as Cliente?) as ArrayList<Cuenta>?


        //Pasamos el listado de cuentas, a un array de strings para poder pasarlo al spinner
        if (listaCuentas != null) {
            cuentas = Array(listaCuentas.size){""}
        }
        for (i in 0 until cuentas.size) {
            val cuenta = listaCuentas?.get(i)
            if (cuenta != null) {
                cuentas[i] = cuenta.getBanco() + "-" + cuenta.getSucursal() + "-" + cuenta.getDc() + "-" + cuenta.getNumeroCuenta()
            }
        }

        //Spinner
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, cuentas)
        val spinner = binding.spMovementsAccounts
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinner.adapter = adapter

        //Evento de seleccionar una cuenta
        spinner.setOnItemSelectedListener(object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {
                posicionSelec = position
                if (mbo != null) {
                    if (parent != null) {
                        rellenarMovimientos(mbo, parent.context)
                    }
                }
            }

            override fun onNothingSelected(parent: AdapterView<*>?) {

            }
        })
        if (mbo != null) {
            rellenarMovimientos(mbo,this)
        }
    }

    private fun rellenarMovimientos(mbo: MiBancoOperacional, context: Context){
        var listaMovimientos = mbo.getMovimientos(mbo.getCuentas(clienteLogeado)?.get(posicionSelec) as Cuenta?)
        movimientoAdapter = MovimientoAdapter(listaMovimientos as ArrayList<Movimiento>?)
        linearLayoutManager = LinearLayoutManager(this)
        itemDecoration = DividerItemDecoration(this, DividerItemDecoration.VERTICAL)

        binding.recyclerIngresosId.apply {
            layoutManager = linearLayoutManager
            adapter = movimientoAdapter
            addItemDecoration(itemDecoration)
        }

    }
}