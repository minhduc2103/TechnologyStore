package com.example.technologystore.Adapter

import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.example.technologystore.Model.AddressModel
import com.example.technologystore.R
import com.example.technologystore.databinding.ViewholderAddressBinding

class AddressAdapter(
    private val items: MutableList<AddressModel>,
    private val onAddressSelected: (AddressModel) -> Unit,
    private val onEditClicked: (AddressModel) -> Unit
) : RecyclerView.Adapter<AddressAdapter.AddressViewHolder>() {

    private var selectedPosition = RecyclerView.NO_POSITION

    class AddressViewHolder(val binding: ViewholderAddressBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AddressViewHolder {
        return AddressViewHolder(
            ViewholderAddressBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        )
    }

    override fun onBindViewHolder(holder: AddressViewHolder, position: Int) {
        val item = items[position]

        holder.binding.apply {
            tvName.text = item.name
            tvPhone.text = item.phone
            tvAddress.text = item.address
            tvDetailAddress.text = item.detail

            Log.d("Adapter", "Address: ${item.name}, default=${item.isDefault}")

            isDefault.visibility = if(item.isDefault) View.VISIBLE else View.GONE

            checkboxSelect.isChecked = item.isSelected

            checkboxSelect.setOnCheckedChangeListener(null)
            checkboxSelect.isChecked = item.isSelected

            checkboxSelect.setOnCheckedChangeListener { _, isChecked ->
                if (isChecked) {
                    updateSelection(position)
                    onAddressSelected(item)
                } else {

                    if (position == selectedPosition) {
                        item.isSelected = false
                        selectedPosition = RecyclerView.NO_POSITION
                        notifyItemChanged(position)
                    }
                }
            }

            btnEdit.setOnClickListener {
                onEditClicked(item)
            }
        }
    }

    override fun getItemCount(): Int = items.size

    private fun updateSelection(position: Int) {
        if (position == selectedPosition) return

        if (selectedPosition != RecyclerView.NO_POSITION) {
            items[selectedPosition].isSelected = false
            notifyItemChanged(selectedPosition)
        }

        items[position].isSelected = true
        selectedPosition = position
        notifyItemChanged(position)
    }
}
