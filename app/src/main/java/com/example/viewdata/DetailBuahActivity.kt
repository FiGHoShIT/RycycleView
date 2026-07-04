package com.example.viewdata

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.viewdata.databinding.ActivityDetailBuahBinding

class DetailBuahActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetailBuahBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityDetailBuahBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val namaBuah = intent.getStringExtra("nama")
        val image = intent.getIntExtra("gambar", 0)

        binding.tvNamaBuah.text = namaBuah
        binding.imgBuah.setImageResource(image)
    }
}