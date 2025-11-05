package com.example.technologystore.Activity

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import com.example.technologystore.Model.AddressModel
import com.example.technologystore.R
import com.example.technologystore.ViewModel.AddressViewModel
import com.example.technologystore.databinding.ActivityAddAddressBinding

class AddAddressActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAddAddressBinding
    private val viewModel = AddressViewModel()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAddAddressBinding.inflate(layoutInflater)
        setContentView(binding.root)

        initUI()
    }

    private val textWatcher = object : TextWatcher {
        override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
        override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
            updateButtonState()
        }
        override fun afterTextChanged(s: Editable?) {}
    }


    private fun initUI(){
        binding.btnComplete.isEnabled = false
        binding.btnComplete.background = ContextCompat.getDrawable(this, R.drawable.gray_bg)

        with(binding) {
            edtName.addTextChangedListener(textWatcher)
            edtPhoneNum.addTextChangedListener(textWatcher)
            edtAddress.addTextChangedListener(textWatcher)
            edtDetailAddress.addTextChangedListener(textWatcher)
        }

        binding.btnComplete.setOnClickListener {
            newAddress()
        }

        binding.btnBack.setOnClickListener{
            finish()
        }
    }

    private fun newAddress() {
        val name = binding.edtName.text.toString().trim()
        val phone = binding.edtPhoneNum.text.toString().trim()
        val address = binding.edtAddress.text.toString().trim()
        val detail = binding.edtDetailAddress.text.toString().trim()

        if (!validate(name, phone, address, detail)) {
            Toast.makeText(this, "Vui lòng nhập thông tin hợp lệ", Toast.LENGTH_SHORT).show()
            return
        }

        val addressModel = AddressModel(
            name = name,
            phone = phone,
            address = address,
            detail = detail
        )

        viewModel.addAddress(addressModel) { success ->
            if (success) {
                Toast.makeText(this, "Thêm địa chỉ thành công", Toast.LENGTH_SHORT).show()
                finish()
            } else {
                Toast.makeText(this, "Thêm địa chỉ thất bại", Toast.LENGTH_SHORT).show()
                updateButtonState()
            }
        }
    }

    private fun updateButtonState() {
        val name = binding.edtName.text.toString().trim()
        val phone = binding.edtPhoneNum.text.toString().trim()
        val address = binding.edtAddress.text.toString().trim()
        val detail = binding.edtDetailAddress.text.toString().trim()

        val isValid = validate(name, phone, address, detail)
        binding.btnComplete.isEnabled = isValid
        binding.btnComplete.background = ContextCompat.getDrawable(
            this,
            if (isValid) R.drawable.green_bg_selected else R.drawable.gray_bg
        )
    }

    private fun validate(name: String, phone: String, address: String, detail: String): Boolean {
        return (name.isBlank() || phone.isBlank() || address.isBlank() || detail.isBlank())
    }
}
