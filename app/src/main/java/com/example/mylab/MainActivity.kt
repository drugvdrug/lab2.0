package com.example.mylab

import android.os.Bundle
import android.util.Log
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.commit

class MainActivity : AppCompatActivity() {

    private val TAG = "MainActivity"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        Log.d(TAG, "onCreate() вызван")

        val user = User("Алексей", 25)
        user.favoriteColor = 0x3366FF
        Log.d(TAG, "Информация о пользователе: ${user.toString()}")

        val button = findViewById<Button>(R.id.buttonToFragment)
        button.setOnClickListener {
            Log.d(TAG, "Кнопка нажата, генерируем случайный цвет")
            val randomColor = generateRandomColor()
            val fragment = DetailFragment.newInstance(randomColor)
            supportFragmentManager.commit {
                replace(R.id.fragmentContainer, fragment)
                addToBackStack(null)
            }
        }
    }

    private fun generateRandomColor(): Int {
        return (0..0xFFFFFF).random() or 0xFF000000.toInt()
    }

    override fun onStart() { super.onStart(); Log.d(TAG, "onStart() вызван") }
    override fun onResume() { super.onResume(); Log.d(TAG, "onResume() вызван") }
    override fun onPause() { super.onPause(); Log.d(TAG, "onPause() вызван") }
    override fun onStop() { super.onStop(); Log.d(TAG, "onStop() вызван") }
    override fun onDestroy() { super.onDestroy(); Log.d(TAG, "onDestroy() вызван") }
}