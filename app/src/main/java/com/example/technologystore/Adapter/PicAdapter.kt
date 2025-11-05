package com.example.technologystore.Adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.ImageView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.technologystore.R
import com.example.technologystore.databinding.ViewholderPicBinding

class PicAdapter(val items : MutableList<String>, private val onImageSelected:(String) -> Unit)
    : RecyclerView.Adapter<PicAdapter.PicViewHolder>() {

    private var selectedPosition = -1
    private var lastSelectedPosition = -1

    inner class PicViewHolder(val binding : ViewholderPicBinding) : RecyclerView.ViewHolder(binding.root){
        init{
            binding.root.setOnClickListener{
                val position = adapterPosition
                if(position != RecyclerView.NO_POSITION){
                    lastSelectedPosition = selectedPosition
                    selectedPosition = position
                    notifyItemChanged(lastSelectedPosition)
                    notifyItemChanged(selectedPosition)
                }
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PicViewHolder {
        return PicViewHolder(
            ViewholderPicBinding.inflate(LayoutInflater.from(parent.context), parent, false))
    }

    override fun onBindViewHolder(holder: PicViewHolder, position: Int) {
        val item = items[position]
        holder.binding.apply {
            picItem.loadImage(item)
            root.setOnClickListener {
                lastSelectedPosition = selectedPosition
                selectedPosition = position
                notifyItemChanged(lastSelectedPosition)
                notifyItemChanged(selectedPosition)

                onImageSelected(item)
            }
            if(selectedPosition == position){
                holder.binding.picItem.setBackgroundResource(R.drawable.light_green_bg_selected)
            }else{
                holder.binding.picItem.setBackgroundResource(R.drawable.gray_bg)
            }

        }


    }

    override fun getItemCount(): Int = items.size

    fun ImageView.loadImage(url : String){
        Glide.with(this.context)
            .load(url)
            .into(this)
    }
}