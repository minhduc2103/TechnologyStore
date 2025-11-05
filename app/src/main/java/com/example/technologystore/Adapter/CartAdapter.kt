package com.example.technologystore.Adapter

import android.content.Context
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.technologystore.Helper.ChangeNumberItemsListener
import com.example.technologystore.Helper.Currency
import com.example.technologystore.Helper.ManagmentCart
import com.example.technologystore.Model.ItemsModel
import com.example.technologystore.databinding.ViewholderCartBinding

class CartAdapter(
    private val listItemSelected : ArrayList<ItemsModel>,
    val context : Context,
    val changeNumberItemsListener : ChangeNumberItemsListener
) : RecyclerView.Adapter<CartAdapter.ViewHolder>() {
    class ViewHolder(val binding : ViewholderCartBinding) : RecyclerView.ViewHolder(binding.root)

    private val managmentCart = ManagmentCart(context)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        return ViewHolder(
            ViewholderCartBinding.inflate(LayoutInflater.from(parent.context), parent, false))
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = listItemSelected[position]


        Glide.with(holder.itemView.context)
            .load(item.picUrl[0])
            .into(holder.binding.imageView)

        holder.binding.apply {
            titleTxt.text = item.title
            feeEachTime.text = Currency.formatToVndWithSymbol(item.price)
            totalEachItem.text = Currency.formatToVndWithSymbol((item.numberInCart * item.price).toLong())
            numberItemTxt.text = item.numberInCart.toString()
            plusCartBtn.setOnClickListener {
                managmentCart.plusItem(listItemSelected, position, object : ChangeNumberItemsListener{
                    override fun onChanged() {
                        notifyDataSetChanged()
                        changeNumberItemsListener.onChanged()
                    }
                })
            }

            minusCartBtn.setOnClickListener {
                managmentCart.minusItem(listItemSelected, position, object : ChangeNumberItemsListener{
                    override fun onChanged() {
                        notifyDataSetChanged()
                        changeNumberItemsListener.onChanged()
                    }
                })
            }
        }


    }

    override fun getItemCount(): Int = listItemSelected.size
}