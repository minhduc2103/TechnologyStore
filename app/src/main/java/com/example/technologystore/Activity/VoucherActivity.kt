package com.example.technologystore.Activity

import android.os.Build
import android.os.Bundle
import androidx.annotation.RequiresApi
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.technologystore.Adapter.VoucherAdapter
import com.example.technologystore.Helper.ManagmentCart
import com.example.technologystore.Model.VoucherModel
import com.example.technologystore.ViewModel.VoucherViewModel
import com.example.technologystore.databinding.ActivityVoucherBinding

class VoucherActivity : BaseActivity() {

    private lateinit var binding: ActivityVoucherBinding
    private lateinit var managmentCart: ManagmentCart
    private val voucherViewModel = VoucherViewModel()

    @RequiresApi(Build.VERSION_CODES.TIRAMISU)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityVoucherBinding.inflate(layoutInflater)
        setContentView(binding.root)

        managmentCart = ManagmentCart(this)

        initUI()
        vouchers()
    }

    private fun initUI() {
        binding.btnBack.setOnClickListener {
            finish()
        }
    }

    private fun vouchers() {
        val totalCartPrice = managmentCart.getTotalFee()

        voucherViewModel.loadVouchers(this)
        voucherViewModel.vouchers.observe(this) { list ->
            val adapter = VoucherAdapter(list.toMutableList(), totalCartPrice) { selectedVoucher ->
                voucherViewModel.setSelectedVoucher(this, selectedVoucher)
            }
            binding.rcvVoucher.layoutManager = LinearLayoutManager(this)
            binding.rcvVoucher.adapter = adapter
        }
    }
}

