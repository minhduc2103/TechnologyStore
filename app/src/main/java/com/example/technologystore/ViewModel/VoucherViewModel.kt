package com.example.technologystore.ViewModel

import android.content.Context
import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.technologystore.Helper.TinyDB
import com.example.technologystore.Model.VoucherModel
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener


class VoucherViewModel : ViewModel() {

    private val firebaseDatabase = FirebaseDatabase.getInstance()

    private val _vouchers = MutableLiveData<MutableList<VoucherModel>>()
    val vouchers : LiveData<MutableList<VoucherModel>> = _vouchers

    private val _selectedVoucher = MutableLiveData<VoucherModel?>()
    val selectedVoucher: LiveData<VoucherModel?> = _selectedVoucher


    fun loadVouchers(context : Context){
        val Ref = firebaseDatabase.getReference("Voucher")
        Ref.addValueEventListener(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                val lists = mutableListOf<VoucherModel>()
                val tinyDB = TinyDB(context)
                val savedVoucher = try {
                    tinyDB.getObject("SELECTED_VOUCHER", VoucherModel::class.java)
                } catch (e: Exception) {
                    null
                }
                for(childSnapshot in  snapshot.children){
                    val voucher = childSnapshot.getValue(VoucherModel::class.java)
                    if(voucher != null){
                        if (savedVoucher != null && voucher.id == savedVoucher.id) {
                            voucher.isSelected = true
                        }
                        lists.add(voucher)
                    }
                }
                _vouchers.value = lists
            }
            override fun onCancelled(error: DatabaseError) {
                Log.e("VoucherViewModel", "Firebase error: ${error.message}")
            }
        })
    }

    fun setSelectedVoucher(context: Context, voucher: VoucherModel) {
        _selectedVoucher.value = voucher
        val tinyDB = TinyDB(context)
        tinyDB.putObject("SELECTED_VOUCHER", voucher)
    }

    fun getSavedVoucher(context: Context): VoucherModel? {
        val tinyDB = TinyDB(context)
        return try {
            tinyDB.getObject("SELECTED_VOUCHER", VoucherModel::class.java)
        } catch (e: Exception) {
            null
        }
    }


}