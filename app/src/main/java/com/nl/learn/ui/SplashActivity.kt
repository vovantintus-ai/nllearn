package com.nl.learn.ui

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.nl.learn.core.WordDatabase
import com.nl.learn.data.db.AppDatabase
import com.nl.learn.data.prefs.UserPrefs
import com.nl.learn.databinding.ActivitySplashBinding
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class SplashActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySplashBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySplashBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val prefs = UserPrefs(this)

        lifecycleScope.launch {
            // Загружаем слова в БД если ещё не загружены
            if (!prefs.wordsLoaded) {
                binding.tvStatus.text = "Загружаем слова..."
                withContext(Dispatchers.IO) {
                    val db = AppDatabase.get(this@SplashActivity)
                    val words = WordDatabase.getAllWords()
                    db.wordDao().insertAll(words)
                }
                prefs.wordsLoaded = true
            }

            binding.tvStatus.text = "Готово!"

            Handler(Looper.getMainLooper()).postDelayed({
                startActivity(Intent(this@SplashActivity, MainActivity::class.java))
            }, 800)
        }
    }
}
