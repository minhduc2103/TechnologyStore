package com.example.technologystore.ViewModel

import android.content.Context
import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.technologystore.Helper.ManagmentCart
import com.example.technologystore.Model.CategoryModel
import com.example.technologystore.Model.ItemsModel
import com.example.technologystore.Model.SliderModel
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener

class MainViewModel() : ViewModel() {

    private val firebaseDatabase = FirebaseDatabase.getInstance()

    private val _banner = MutableLiveData<List<SliderModel>>()
    private val _category = MutableLiveData<MutableList<CategoryModel>>()
    private val _recommended = MutableLiveData<MutableList<ItemsModel>>()
    private val _totalItemCount = MutableLiveData<Int>()


    val banners : LiveData<List<SliderModel>> = _banner
    val categories : LiveData<MutableList<CategoryModel>> = _category
    val recommended : LiveData<MutableList<ItemsModel>> = _recommended
    val totalItemCount: LiveData<Int> get() = _totalItemCount



    fun loadBanners(){
        val Ref = firebaseDatabase.getReference("Banner")
        Ref.addValueEventListener(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                val lists = mutableListOf<SliderModel>()
                for(childSnapshot in  snapshot.children){
                    val list = childSnapshot.getValue(SliderModel::class.java)
                    Log.d("FirebaseBanner", "Loaded: $list")
                    if(list != null){
                        lists.add(list)
                    }
                }
                _banner.value = lists
            }

            override fun onCancelled(error: DatabaseError) {

            }
        })
    }

    fun loadCategory(){
        val Ref = firebaseDatabase.getReference("Category")
        Ref.addValueEventListener(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                val lists = mutableListOf<CategoryModel>()
                for(childSnapshot in  snapshot.children){
                    val list = childSnapshot.getValue(CategoryModel::class.java)
                    Log.d("FirebaseCategory", "Loaded: $list")
                    if(list != null){
                        lists.add(list)
                    }
                }
                _category.value = lists
            }

            override fun onCancelled(error: DatabaseError) {

            }
        })
    }

    fun loadRecommended(){
        val Ref = firebaseDatabase.getReference("Items")
        val query = Ref.orderByChild("showRecommended").equalTo(true)
        query.addValueEventListener(object : ValueEventListener{
            override fun onDataChange(snapshot: DataSnapshot) {
                val lists = mutableListOf<ItemsModel>()
                for(childSnapshot in  snapshot.children){
                    val list = childSnapshot.getValue(ItemsModel::class.java)
                    Log.d("FirebaseRecommended", "Loaded: $list")
                    if(list != null){
                        lists.add(list)
                    }
                }
                _recommended.value = lists
            }

            override fun onCancelled(error: DatabaseError) {

            }
        })
    }


    fun loadFiltered(id : String){
        val Ref = firebaseDatabase.getReference("Items")
        val query = Ref.orderByChild("categoryId").equalTo(id.toDouble())
        query.addValueEventListener(object : ValueEventListener{
            override fun onDataChange(snapshot: DataSnapshot) {
                val lists = mutableListOf<ItemsModel>()
                for(childSnapshot in  snapshot.children){
                    val list = childSnapshot.getValue(ItemsModel::class.java)
                    Log.d("FirebaseCategoryItems", "Loaded: $list")
                    if(list != null){
                        lists.add(list)
                    }
                }
                _recommended.value = lists
            }

            override fun onCancelled(error: DatabaseError) {

            }
        })
    }


    fun updateCartCount(itemCount: Int) {
        _totalItemCount.value = itemCount
    }
}