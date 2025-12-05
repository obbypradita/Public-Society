package com.example.ewarga.ui.activity

import android.os.Bundle
import android.util.Log
import android.widget.LinearLayout
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.Observer
import androidx.navigation.ui.AppBarConfiguration
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.StaggeredGridLayoutManager
import com.example.ewarga.data.model.Note
import com.example.ewarga.databinding.ActivityListProductBinding
import com.example.ewarga.listener.OnNoteClickListener
import com.example.ewarga.ui.adapter.ListNoteAdapter
import com.example.ewarga.ui.adapter.ListProductAdapter
import com.example.ewarga.ui.viewmodel.ProductViewModel
import dagger.hilt.android.AndroidEntryPoint
import kotlin.let

@AndroidEntryPoint
class ListProductActivity : AppCompatActivity() {

    private lateinit var appBarConfiguration: AppBarConfiguration
    private lateinit var binding: ActivityListProductBinding
//    private val binding by lazy { ActivityListNoteBinding.inflate(layoutInflater) }
    private val productViewModel: ProductViewModel by viewModels()
    private lateinit var adapter: ListProductAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityListProductBinding.inflate(layoutInflater)
        setContentView(binding.root)

//        binding.recyclerView.setHasFixedSize(true)
//        binding.recyclerView.layoutManager = LinearLayoutManager(this)
//        binding.recyclerView.adapter = adapter

        productViewModel.getAll()
//        productViewModel.productList.observe(this , Observer {
//            binding.recyclerView.layoutManager = LinearLayoutManager(this)
//            binding.recyclerView.adapter = adapter
//        })
        productViewModel.productList.observe(this) { listProduct ->
            listProduct.let {
                Log.d("ListProductActivity", "Products observed: ${it}")
            }
        }
    }
}