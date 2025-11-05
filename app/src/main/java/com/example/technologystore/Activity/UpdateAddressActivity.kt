package com.example.technologystore.Activity

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.technologystore.Model.AddressModel
import com.example.technologystore.ViewModel.AddressViewModel
import com.example.technologystore.databinding.ActivityUpdateAddressBinding

class UpdateAddressActivity : AppCompatActivity() {
    private lateinit var binding: ActivityUpdateAddressBinding
    private val viewModel = AddressViewModel()
    private lateinit var editingAddress: AddressModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityUpdateAddressBinding.inflate(layoutInflater)
        setContentView(binding.root)

        editingAddress = intent.getParcelableExtra("EXTRA_ADDRESS")!!
        setupUI()
    }

    private fun setupUI() {
        binding.edtName.setText(editingAddress.name)
        binding.edtPhoneNum.setText(editingAddress.phone)
        binding.edtAddress.setText(editingAddress.address)
        binding.edtDetailAddress.setText(editingAddress.detail)
        val id = editingAddress.id

        binding.btnComplete.setOnClickListener {
            updateAddress()
        }

        binding.btnDelete.setOnClickListener {
            deleteAddress(id)
        }

        binding.btnBack.setOnClickListener { finish() }
    }

    private fun deleteAddress(id : Long) {
        viewModel.deleteAddress(id) { success ->
            if (success) finish()
            else Toast.makeText(this, "Xóa địa chỉ nhật thất bại", Toast.LENGTH_SHORT).show()
        }
    }

    private fun updateAddress() {
        val name = binding.edtName.text.toString().trim()
        val phone = binding.edtPhoneNum.text.toString().trim()
        val address = binding.edtAddress.text.toString().trim()
        val detail = binding.edtDetailAddress.text.toString().trim()

        if (!validate(name, phone, address, detail)) {
            Toast.makeText(this, "Vui lòng nhập đúng và đầy đủ thông tin", Toast.LENGTH_SHORT).show()
            return
        }

        val addressModel = AddressModel(
            id = editingAddress.id,
            name = name,
            phone = phone,
            address = address,
            detail = detail
        )

        viewModel.updateAddress(addressModel) { success ->
            if (success) {
                Toast.makeText(this, "Cập nhật thành công", Toast.LENGTH_SHORT).show()
                finish()
            } else {
                Toast.makeText(this, "Cập nhật thất bại", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun validate(name: String, phone: String, address: String, detail: String): Boolean {
        if (name.isBlank() || phone.isBlank() || address.isBlank()) return false
        val phoneRegex = Regex("^0\\d{9}$")
        return phone.matches(phoneRegex)
    }


}
