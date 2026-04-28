package com.example.mylab

import android.view.View

fun View.setRandomBackground() {
    val randomColor = generateRandomColor()
    this.setBackgroundColor(randomColor)
}

fun generateRandomColor(): Int {
    return (0..0xFFFFFF).random() or 0xFF000000.toInt()
}