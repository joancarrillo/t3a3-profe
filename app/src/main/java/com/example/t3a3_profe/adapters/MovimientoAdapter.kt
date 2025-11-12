package com.example.t3a3_profe.adapters


import android.content.Context
import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView

import com.example.t3a3_profe.R
import com.example.t3a3_profe.databinding.ItemListMovimientoBinding
import com.example.t3a3_profe.pojo.Movimiento

class MovimientoAdapter(private val movimientos: ArrayList<Movimiento>?): RecyclerView.Adapter<MovimientoAdapter.ViewHolder>() {

    private lateinit var context: Context


    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        //Inflar la vista item_tarea en el Recycler
        context = parent.context
        val view = LayoutInflater.from(context).inflate(R.layout.item_list_movimiento, parent, false)
        return ViewHolder(view)

    }

    override fun getItemCount(): Int = movimientos?.size!!

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val movimiento = movimientos?.get(position)
        with(holder){
            if(movimiento?.getImporte()!! < 0 ){
                binding.lblDetalles.setTextColor(Color.RED)
            }else{
                binding.lblDetalles.setTextColor(Color.GREEN)
            }
            binding.lblMovimiento.text = movimiento.getDescripcion()
            binding.lblDetalles.text = movimiento.getImporte().toString()

        }

    }

    inner class ViewHolder(view: View): RecyclerView.ViewHolder(view){
        val binding = ItemListMovimientoBinding.bind(view) //Vinculamos la vista a nuestro adapter

    }
}