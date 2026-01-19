package com.example.rviratoon

import android.os.Bundle
import android.view.LayoutInflater
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.rviratoon.adapter.AnimePopularAdapter
import com.example.rviratoon.data.AnimeDummyData
import com.example.rviratoon.model.AnimeDetail

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val recyclerviewpopular = findViewById<RecyclerView>(R.id.rvPopular)
        recyclerviewpopular.layoutManager = LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL,false)
        val popularAdapter = AnimePopularAdapter(AnimeDummyData.AnimePopular)
        recyclerviewpopular.adapter = popularAdapter

    }
}