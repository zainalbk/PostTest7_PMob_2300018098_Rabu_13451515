package com.zainal.posttest7_pmob_2300018098_rabu_13451515

import android.graphics.BitmapFactory
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.zainal.posttest7_pmob_2300018098_rabu_13451515.databinding.ActivityDetailBinding



class DetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val title = intent.getStringExtra("title")
        val release = intent.getStringExtra("release")
        val desc = intent.getStringExtra("desc")
        val pages = intent.getStringExtra("pages")
        val cover = intent.getStringExtra("cover")

        binding.tvTitleDetail.text = title
        binding.tvReleaseDetail.text = release
        binding.tvDescDetail.text = desc
        binding.tvPagesDetail.text = "Pages: $pages"

        if (!cover.isNullOrEmpty()) loadImage(cover)
    }

    private fun loadImage(url: String) {
        Thread {
            try {
                val input = java.net.URL(url).openStream()
                val bitmap = BitmapFactory.decodeStream(input)

                runOnUiThread {
                    binding.imgCoverDetail.setImageBitmap(bitmap)
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }.start()
    }
}

