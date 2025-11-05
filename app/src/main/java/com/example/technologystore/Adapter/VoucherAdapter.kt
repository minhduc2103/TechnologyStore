package com.example.technologystore.Adapter

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.example.technologystore.Model.VoucherModel
import com.example.technologystore.R
import com.example.technologystore.databinding.ViewhoderVoucherBinding

class VoucherAdapter(
    private val list: MutableList<VoucherModel>,
    private val price: Double,
    private val onVoucherSelected: (VoucherModel) -> Unit
) : RecyclerView.Adapter<VoucherAdapter.VoucherViewHolder>() {

    private lateinit var context: Context
    private var selectedPosition = RecyclerView.NO_POSITION

    class VoucherViewHolder(val binding: ViewhoderVoucherBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VoucherViewHolder {
        context = parent.context
        return VoucherViewHolder(
            ViewhoderVoucherBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        )
    }

    override fun onBindViewHolder(holder: VoucherViewHolder, position: Int) {
        val item = list[position]

        holder.binding.apply {
            tvVoucher.text = item.title
            tvDetailVoucher.text = item.minimumText

            val conditionText = item.getCondition(price)
            tvVoucherCondition.visibility =
                if (conditionText.isEmpty()) View.GONE else View.VISIBLE
            tvVoucherCondition.text = conditionText

            if (item.isVoucherEnable(price)) {
                tvVoucher.setTextColor(ContextCompat.getColor(context, R.color.textColorHeading))
                tvDetailVoucher.setTextColor(ContextCompat.getColor(context, R.color.textColorSecondary))
                voucherSelected.visibility = View.VISIBLE
            } else {
                tvVoucher.setTextColor(ContextCompat.getColor(context, R.color.textColorAccent))
                tvDetailVoucher.setTextColor(ContextCompat.getColor(context, R.color.textColorAccent))
                voucherSelected.visibility = View.GONE
            }

            voucherSelected.isChecked = item.isSelected || (position == selectedPosition)


            root.setOnClickListener {
                handleSelection(position, item)
            }

            voucherSelected.setOnClickListener {
                handleSelection(position, item)
            }
        }
    }

    private fun handleSelection(position: Int, voucher: VoucherModel) {
        if (position != selectedPosition) {
            selectedPosition = position

            for (index in list.indices) {
                if (list[index].isSelected) {
                    list[index].isSelected = false
                    notifyItemChanged(index)
                    break
                }
            }
            list[position].isSelected = true
            notifyItemChanged(position)
            onVoucherSelected(voucher)
        }
    }

    override fun getItemCount(): Int = list.size
}
