package com.example.technologystore.Adapter

import android.content.Intent
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.technologystore.Activity.DetailActivity
import com.example.technologystore.Helper.Currency
import com.example.technologystore.Model.ItemsModel
import com.example.technologystore.databinding.ViewholderRecommendedBinding

class RecommendedAdapter(val items : MutableList<ItemsModel>) : RecyclerView.Adapter<RecommendedAdapter.RecommendedViewHolder>(){
    class RecommendedViewHolder(val binding : ViewholderRecommendedBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecommendedViewHolder {
        return RecommendedViewHolder(
            ViewholderRecommendedBinding.inflate(LayoutInflater.from(parent.context), parent, false))
    }

    override fun onBindViewHolder(holder: RecommendedViewHolder, position: Int) {
        val item = items[position]

        with(holder.binding){
            titleItem.text = item.title
            priceItem.text = Currency.formatToVndWithSymbol(item.price)
            rattingItem.text = item.rating.toString().trim()

            Glide.with(holder.itemView.context)
                .load(item.picUrl[0])
                .into(picItem)

            root.setOnClickListener{
                val intent = Intent(holder.itemView.context, DetailActivity::class.java).apply {
                    putExtra("object", item)
                }
                ContextCompat.startActivity(holder.itemView.context, intent, null)
            }
        }
    }

    override fun getItemCount(): Int = items.size
}