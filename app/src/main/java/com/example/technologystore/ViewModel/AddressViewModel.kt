package com.example.technologystore.ViewModel

import android.content.Context
import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.technologystore.Helper.TinyDB
import com.example.technologystore.Model.AddressModel
import com.example.technologystore.Model.VoucherModel
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener

class AddressViewModel : ViewModel() {

    private val firebaseDatabase = FirebaseDatabase.getInstance()
    private val addressRef = firebaseDatabase.getReference("Address")

    private val _address = MutableLiveData<MutableList<AddressModel>>()
    val address : LiveData<MutableList<AddressModel>> = _address

    private val _selectedAddress = MutableLiveData<AddressModel?>()
    val selectedAddress: LiveData<AddressModel?> = _selectedAddress


    fun loadAddress(context : Context){
        addressRef.addValueEventListener(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                val lists = mutableListOf<AddressModel>()
                val tinyDB = TinyDB(context)
                val savedAddress = try {
                    tinyDB.getObject("SELECTED_VOUCHER", AddressModel::class.java)
                } catch (e: Exception) {
                    null
                }
                for(childSnapshot in  snapshot.children){
                    val address = childSnapshot.getValue(AddressModel::class.java)
                    if(address != null){
                        if (savedAddress != null && address.id == savedAddress.id) {
                            address.isSelected = true
                        }
                        lists.add(address)
                    }
                }
                _address.value = lists
            }
            override fun onCancelled(error: DatabaseError) {
                Log.e("VoucherViewModel", "Firebase error: ${error.message}")
            }
        })
    }


    fun addAddress(address: AddressModel, onComplete: (Boolean) -> Unit) {
        val id = System.currentTimeMillis()

        val newAddress = AddressModel(
            id = id,
            name = address.name,
            phone = address.phone,
            address = address.address,
            detail = address.detail,
            isDefault = address.isDefault
        )

        addressRef.child(id.toString()).setValue(newAddress)
            .addOnSuccessListener {
                onComplete(true)
            }
            .addOnFailureListener { error ->
                Log.e("Firebase", "Error: ${error.message}")
                onComplete(false)
            }
    }

    fun deleteAddress(id: Long, onComplete: (Boolean) -> Unit) {
        addressRef.child(id.toString())
            .removeValue()
            .addOnSuccessListener {
                onComplete(true)
            }
            .addOnFailureListener { e ->
                Log.e("Firebase", "Delete failed: ${e.message}")
                onComplete(false)
            }
    }

    fun updateAddress(address: AddressModel, onComplete: (Boolean) -> Unit) {
        val id = address.id.toString()
        if (id.isEmpty() || id == "0") {
            Log.e("Firebase", "Update failed: ID trống hoặc không hợp lệ")
            onComplete(false)
            return
        }

        addressRef.child(id)
            .setValue(address) // Ghi đè toàn bộ object
            .addOnSuccessListener { onComplete(true) }
            .addOnFailureListener { e ->
                Log.e("Firebase", "Update failed: ${e.message}")
                onComplete(false)
            }
    }

    fun setSelectedAddress(context: Context, address: AddressModel) {
        _selectedAddress.value = address
        val tinyDB = TinyDB(context)
        tinyDB.putObject("SELECTED_ADDRESS", address)
    }

    fun getSavedAddress(context: Context): AddressModel? {
        val tinyDB = TinyDB(context)
        return try {
            tinyDB.getObject("SELECTED_ADDRESS", AddressModel::class.java)
        } catch (e: Exception) {
            null
        }
    }

    fun clearSelectedAddress(context: Context) {
        _selectedAddress.value = null
        TinyDB(context).remove("SELECTED_ADDRESS")
    }
}