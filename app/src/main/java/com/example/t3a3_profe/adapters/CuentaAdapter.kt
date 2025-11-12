package com.example.t3a3_profe.adapters



import android.content.Context
import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView

import com.example.t3a3_profe.R
import com.example.t3a3_profe.databinding.ItemListCuentaBinding
import com.example.t3a3_profe.pojo.Cuenta

class CuentaAdapter(private val cuentas: ArrayList<Cuenta>?):RecyclerView.Adapter<CuentaAdapter.ViewHolder>() {

    private lateinit var context: Context


    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        //Inflar la vista item_tarea en el Recycler
        context = parent.context
        val view = LayoutInflater.from(context).inflate(R.layout.item_list_cuenta, parent, false)
        return ViewHolder(view)

    }

    override fun getItemCount(): Int = cuentas?.size!!

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val cuenta = cuentas?.get(position)
        with(holder){
            if(cuenta?.getSaldoActual()!! < 0 ){
                binding.lblSaldo.setTextColor(Color.RED)
            }else{
                binding.lblSaldo.setTextColor(Color.GREEN)
            }
            binding.lblCuenta.text = cuenta. getBanco() + " - " + cuenta.getSucursal() + " - " + cuenta.getDc() + " - " + cuenta?.getNumeroCuenta() ?: ""
            binding.lblSaldo.text = cuenta?.getSaldoActual().toString()
        }

    }

    inner class ViewHolder(view: View): RecyclerView.ViewHolder(view){
        val binding = ItemListCuentaBinding.bind(view) //Vinculamos la vista a nuestro adapter

    }
}