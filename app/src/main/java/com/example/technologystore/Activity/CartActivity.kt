package com.example.technologystore.Activity

import android.content.Intent
import android.content.res.ColorStateList
import android.os.Bundle
import android.util.Log
import android.view.View
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.technologystore.Adapter.CartAdapter
import com.example.technologystore.Helper.ChangeNumberItemsListener
import com.example.technologystore.Helper.Currency
import com.example.technologystore.Helper.ManagmentCart
import com.example.technologystore.R
import com.example.technologystore.ViewModel.AddressViewModel
import com.example.technologystore.ViewModel.VoucherViewModel
import com.example.technologystore.databinding.ActivityCartBinding

class CartActivity : BaseActivity() {
    private lateinit var binding : ActivityCartBinding
    private lateinit var managmentCart: ManagmentCart
    private val voucherViewModel = VoucherViewModel()
    private val addressViewModel = AddressViewModel()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityCartBinding.inflate(layoutInflater)
        setContentView(binding.root)

        managmentCart = ManagmentCart(this)

        setVariable()
        initList()
    }


    override fun onResume() {
        super.onResume()
        calculatorCart()
        getVoucher()
        getAddress()

    }

    private fun initList() {
        binding.viewCart.layoutManager = LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false)
        binding.viewCart.adapter = CartAdapter(managmentCart.getListCart(), this,
            object : ChangeNumberItemsListener {
                override fun onChanged() {
                    calculatorCart()
                }
            })

        Log.d("CartActivity", "Loaded: ${managmentCart.getListCart()}")
        with(binding){
            emptyTxt.visibility = if(managmentCart.getListCart().isEmpty()) View.VISIBLE else View.GONE
            scrollView.visibility = if (managmentCart.getListCart().isEmpty()) View.GONE else View.VISIBLE
        }
    }

    private fun setVariable() {
        binding.apply {
            btnBack.setOnClickListener{
                finish()
            }
            method1.setOnClickListener {
                it.setBackgroundResource(R.drawable.light_green_bg_selected)
                methodIc1.imageTintList = ColorStateList.valueOf(ContextCompat.getColor(this@CartActivity, R.color.green))
                methodTitle1.setTextColor(resources.getColor(R.color.green))
                methodSubTitle1.setTextColor(resources.getColor(R.color.green))

                method2.setBackgroundResource(R.drawable.gray_bg_selected)
                methodIc2.imageTintList = ColorStateList.valueOf(ContextCompat.getColor(this@CartActivity, R.color.black))
                methodTitle2.setTextColor(resources.getColor(R.color.black))
                methodSubTitle2.setTextColor(resources.getColor(R.color.gray))
            }

            method2.setOnClickListener {
                it.setBackgroundResource(R.drawable.light_green_bg_selected)
                methodIc2.imageTintList = ColorStateList.valueOf(ContextCompat.getColor(this@CartActivity, R.color.green))
                methodTitle2.setTextColor(resources.getColor(R.color.green))
                methodSubTitle2.setTextColor(resources.getColor(R.color.green))

                method1.setBackgroundResource(R.drawable.gray_bg_selected)
                methodIc1.imageTintList = ColorStateList.valueOf(ContextCompat.getColor(this@CartActivity, R.color.black))
                methodTitle1.setTextColor(resources.getColor(R.color.black))
                methodSubTitle1.setTextColor(resources.getColor(R.color.gray))
            }

            layoutAddress.setOnClickListener {
                startActivity(Intent(this@CartActivity, AddressActivity::class.java))
            }

            binding.layoutVoucher.setOnClickListener {
                startActivity(Intent(this@CartActivity, VoucherActivity::class.java))
            }

            binding.btnCheckOut.setOnClickListener {
                startActivity(Intent(this@CartActivity, ReceiptOrderActivity::class.java))
                finish()
            }
        }
    }

    private fun calculatorCart() {
        val subtotal = managmentCart.getTotalFee()
        val delivery = 30000.0

        val voucher = voucherViewModel.getSavedVoucher(this)
        var discountAmount = 0.0


        if(voucher != null) {
            discountAmount = subtotal * (voucher.discount / 100.0)
        }

        val total = subtotal + delivery - discountAmount

        with(binding) {
            totalFeeTxt.text = Currency.formatToVndWithSymbol(subtotal)
            deliveryTxt.text = Currency.formatToVndWithSymbol(delivery)
            taxTxt.text = "-" + Currency.formatToVndWithSymbol(discountAmount)
            totalTxt.text = Currency.formatToVndWithSymbol(total)
        }

    }

    private fun getVoucher(){
        val voucher = voucherViewModel.getSavedVoucher(this)
        voucher?.let {
            binding.tvVoucher.text = it.title
            binding.tvVoucherDetail.text = it.minimumText
        }
    }

    private fun getAddress(){
        val address = addressViewModel.getSavedAddress(this)
        if (address != null) {
            binding.tvAddress.text = "${address.name} ${address.phone}"
            binding.tvAddressDetail.text = address.address
        } else {
            binding.tvAddress.text = "Chưa có địa chỉ"
            binding.tvAddressDetail.text = "Vui lòng chọn hoặc thêm địa chỉ giao hàng"
        }
    }
}