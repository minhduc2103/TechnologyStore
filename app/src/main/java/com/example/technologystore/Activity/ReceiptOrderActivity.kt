package com.example.technologystore.Activity

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.technologystore.R
import com.example.technologystore.databinding.ActivityReceiptOrderBinding
import java.text.SimpleDateFormat
import java.util.*

class ReceiptOrderActivity : AppCompatActivity() {

    private lateinit var binding: ActivityReceiptOrderBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityReceiptOrderBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setTransactionInfo()
        setupButton()
    }

    private fun setTransactionInfo() {
        val currentTime = Calendar.getInstance().time
        val formatter = SimpleDateFormat("dd-MM-yyyy, hh:mm a", Locale.getDefault())
        val formattedTime = formatter.format(currentTime)

        val transactionCode = "ORD" + (1000000000..9999999999).random()

        binding.tvTime.text = formattedTime
        binding.tvCode.text = transactionCode
    }

    private fun setupButton() {
        binding.btnBackHome.setOnClickListener {
            finish()
        }
    }
}
