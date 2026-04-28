package com.example.mylab

data class User(
    val name: String,
    val age: Int,
    var favoriteColor: Int? = null
) {
    override fun toString(): String {
        val colorHex = favoriteColor?.let { color ->
            val rgb = color and 0x00FFFFFF
            String.format("#%06X", rgb)
        } ?: "не указан"
        return "User(name='$name', age=$age, favoriteColor=$colorHex)"
    }
}