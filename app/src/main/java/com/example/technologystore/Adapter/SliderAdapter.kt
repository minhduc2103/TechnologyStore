package com.example.technologystore.Adapter

import android.content.Context
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import androidx.viewpager2.widget.ViewPager2
import com.bumptech.glide.Glide
import com.bumptech.glide.load.resource.bitmap.CenterCrop
import com.bumptech.glide.load.resource.bitmap.CenterInside
import com.bumptech.glide.request.RequestOptions
import com.example.technologystore.Model.SliderModel
import com.example.technologystore.databinding.SliderItemContainerBinding
import com.google.android.material.slider.Slider

class SliderAdapter(
    private var sliderItems: List<SliderModel>,
) : RecyclerView.Adapter<SliderAdapter.SliderViewHolder>() {

    private lateinit var context : Context

    class SliderViewHolder(private val binding : SliderItemContainerBinding) : RecyclerView.ViewHolder(binding.root){

        fun bindImage(slider : SliderModel, context: Context){
            binding.imageSlider.setImageDrawable(null)

            Glide.with(context)
                .load(slider.url)
                .apply{RequestOptions().transform(CenterInside())}
                .into(binding.imageSlider)
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SliderViewHolder {
        context = parent.context
        return SliderViewHolder(
            SliderItemContainerBinding.inflate(LayoutInflater.from(parent.context), parent, false))
    }

    override fun onBindViewHolder(holder: SliderViewHolder, position: Int) {
        holder.bindImage(sliderItems[position], context)

    }

    override fun getItemCount(): Int = sliderItems.size


}