package com.example.technologystore.Activity

import android.os.Bundle
import android.util.Log
import android.view.View
import androidx.lifecycle.Observer
import androidx.recyclerview.widget.GridLayoutManager
import com.example.technologystore.Adapter.RecommendedAdapter
import com.example.technologystore.R
import com.example.technologystore.ViewModel.MainViewModel
import com.example.technologystore.databinding.ActivityListItemsBinding


class ListItemsActivity : BaseActivity() {

    private lateinit var binding : ActivityListItemsBinding
    private val viewModel = MainViewModel()
    private var id : String = ""
    private var title : String = ""


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityListItemsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        getBundle()
        initList()

        binding.btnBack.setOnClickListener{
            finish()
        }

    }

    private fun initList() {
        binding.apply {
            progressBarList.visibility = View.VISIBLE
            viewModel.recommended.observe(this@ListItemsActivity, Observer {
                rcvItem.layoutManager = GridLayoutManager(this@ListItemsActivity, 2)
                rcvItem.adapter = RecommendedAdapter(it)
                progressBarList.visibility = View.GONE
            })
            viewModel.loadFiltered(id)
        }
    }

    private fun getBundle() {
        id = intent.getStringExtra("id")!!
        title = intent.getStringExtra("title")!!
        binding.titleTxt.text = title
    }
}