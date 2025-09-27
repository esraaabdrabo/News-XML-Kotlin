package com.sr.news

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.sr.news.databinding.ActivityHomeBinding

class NewsHomeActivity : AppCompatActivity() {
    lateinit var binding : ActivityHomeBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityHomeBinding.inflate(layoutInflater )
        setContentView(binding.root)
        supportFragmentManager.beginTransaction().replace(R.id.home_fragment_container,NewsFragment()).commit()
    }
}