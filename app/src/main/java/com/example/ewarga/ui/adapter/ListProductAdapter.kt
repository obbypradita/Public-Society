package com.example.ewarga.ui.adapter

import android.content.Context
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.ewarga.data.model.Product
import com.example.ewarga.databinding.ItemProductBinding
import com.example.ewarga.listener.OnNoteClickListener

class ListProductAdapter(private val products: List<Product>): RecyclerView.Adapter<ListProductAdapter.ViewHolder>() {
    class ViewHolder(val binding: ItemProductBinding): RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ViewHolder {
        return ViewHolder(ItemProductBinding.inflate(LayoutInflater.from(parent.context), parent, false))
    }

    override fun onBindViewHolder(
        holder: ViewHolder,
        position: Int
    ) {
        val product = products.get(position)
        holder.binding.productItemTitleTv.setText(product.title)
        holder.binding.productItemAmtTv.setText((product.price.toString()))
//        Glide.with(itemView).load(product.image).into(holder.binding.productItemAmtTv)
    }

    override fun getItemCount() = products.size
}