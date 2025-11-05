package com.example.technologystore.Adapter

import android.content.Context
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.technologystore.Helper.Currency
import com.example.technologystore.Model.ItemsModel
import com.example.technologystore.databinding.ViewholderOrderBinding

class OrderAdapter(
    private val listOrderItems: ArrayList<ItemsModel>,
    private val context: Context
) : RecyclerView.Adapter<OrderAdapter.ViewHolder>() {

    class ViewHolder(val binding: ViewholderOrderBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ViewholderOrderBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = listOrderItems[position]

        holder.binding.apply {
            Glide.with(context)
                .load(item.picUrl[0])
                .into(imageView)

            titleTxt.text = item.title
            feeEachTime.text = Currency.formatToVndWithSymbol(item.price)
            totalEachItem.text =
                Currency.formatToVndWithSymbol((item.price * item.numberInCart).toLong())

            numberItem.text = "x${item.numberInCart}"
        }
    }

    override fun getItemCount(): Int = listOrderItems.size
}
