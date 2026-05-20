package com.example.themedallists

// data class to hold each row from the csv
data class MedallistItem(
    val name: String,
    val country: String,
    val sport: String,
    val gold: Int,
    val silver: Int,
    val bronze: Int
) {
    fun getTotal(): Int {
        return gold + silver + bronze
    }
}
