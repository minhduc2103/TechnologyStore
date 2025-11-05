package com.example.technologystore.Activity

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.technologystore.Adapter.AddressAdapter
import com.example.technologystore.ViewModel.AddressViewModel
import com.example.technologystore.databinding.ActivityAddressBinding

class AddressActivity : AppCompatActivity() {
    private lateinit var binding : ActivityAddressBinding
    private val addressViewModel = AddressViewModel()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityAddressBinding.inflate(layoutInflater)
        setContentView(binding.root)

        initUI()

    }

    override fun onResume() {
        super.onResume()
        loadAddress()
    }

    private fun initUI() {
        binding.apply {
            btnNewAddress.setOnClickListener {
                startActivity(Intent(this@AddressActivity, AddAddressActivity::class.java))
            }
            btnBack.setOnClickListener {
                finish()
            }
        }
    }

    private fun loadAddress() {
        addressViewModel.loadAddress(this)
        addressViewModel.address.observe(this) { list ->
            val adapter = AddressAdapter(
                list.toMutableList(),
                onAddressSelected = { selectedAddress ->
                    addressViewModel.setSelectedAddress(this, selectedAddress)
                    finish()
                },
                onEditClicked = { addressToEdit ->
                    val intent = Intent(this, UpdateAddressActivity::class.java)
                    intent.putExtra("EXTRA_ADDRESS", addressToEdit)
                    startActivity(intent)
                }
            )
            binding.rcvAddress.layoutManager = LinearLayoutManager(this)
            binding.rcvAddress.adapter = adapter
        }
    }
}