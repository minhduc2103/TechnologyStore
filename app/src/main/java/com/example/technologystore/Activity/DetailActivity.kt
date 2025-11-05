package com.example.technologystore.Activity

import android.content.Intent
import android.os.Bundle
import android.util.Log
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.foundation.text.selection.SelectionContainer
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModel
import androidx.recyclerview.widget.LinearLayoutManager
import com.bumptech.glide.Glide
import com.example.technologystore.Adapter.PicAdapter
import com.example.technologystore.Adapter.SelectModelAdapter
import com.example.technologystore.Helper.Currency
import com.example.technologystore.Helper.ManagmentCart
import com.example.technologystore.Model.ItemsModel
import com.example.technologystore.R
import com.example.technologystore.ViewModel.MainViewModel
import com.example.technologystore.databinding.ActivityDetailBinding

class DetailActivity : BaseActivity() {

    private lateinit var binding : ActivityDetailBinding
    private lateinit var item : ItemsModel
    private var numberOder = -1
    private lateinit var managmentCart : ManagmentCart
    private val viewModel = MainViewModel()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        managmentCart = ManagmentCart(this)

        getBundle()
        initList()

        val count = managmentCart.getTotalItemCount()
        viewModel.updateCartCount(count)

        viewModel.totalItemCount.observe(this) { count ->
            binding.tvCountItems.text = count.toString()
        }
    }


    private fun initList() {
        val modelList = ArrayList<String>()
        for (models in item.model) {
            modelList.add(models)
        }
        binding.rcvModel.adapter = SelectModelAdapter(modelList)
        binding.rcvModel.layoutManager =
            LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)


        val picList = ArrayList<String>()
        for (imgUrl in item.picUrl) {
            picList.add(imgUrl)
        }

        Glide.with(this)
            .load(picList[0])
            .into(binding.imgView)

        binding.rcvPic.adapter = PicAdapter(picList) { selectedImgUrl ->
            Glide.with(this)
                .load(selectedImgUrl)
                .into(binding.imgView)
        }

        binding.rcvPic.layoutManager = LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)

    }


    private fun getBundle(){
        item = intent.getParcelableExtra("object")!!
        Log.d("object", "Loaded: $item")
        binding.apply {
            titleTxt.text = item.title
            priceTxt.text = Currency.formatToVndWithSymbol(item.price)
            descriptionTxt.text = item.description
            rattingTxt.text = "${item.rating} đánh giá"
            addToCartBtn.setOnClickListener{
                item.numberInCart = numberOder
                managmentCart.insertItem(item)
                val count = managmentCart.getTotalItemCount()
                viewModel.updateCartCount(count)
            }
            btnBack.setOnClickListener{
                finish()
            }
            binding.cartBtn.setOnClickListener{
                startActivity(Intent(this@DetailActivity, CartActivity::class.java))
            }
        }


    }
}