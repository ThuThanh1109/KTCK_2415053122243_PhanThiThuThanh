package com.example.thuthanh_ktgk

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.RecyclerView
import androidx.recyclerview.widget.LinearLayoutManager

class MainActivity : AppCompatActivity() {

    private val ds = mutableListOf<DonHang>()
    private lateinit var adapter: DonHangAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val rv = findViewById<RecyclerView>(R.id.rvDon)

        adapter = DonHangAdapter(ds) { maDon ->
        }

        rv.layoutManager = LinearLayoutManager(this)
        rv.adapter = adapter
    }
}
