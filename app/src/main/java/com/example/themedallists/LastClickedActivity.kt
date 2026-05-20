package com.example.themedallists

import android.content.Context
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.themedallists.databinding.ActivityLastClickedBinding

// this activity shows the last medallist that was clicked
// data comes from shared preferences (set in MainActivity)
class LastClickedActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLastClickedBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLastClickedBinding.inflate(layoutInflater)
        setContentView(binding.root)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        title = "Last Viewed"

        val prefs = getSharedPreferences("MedalllistPrefs", Context.MODE_PRIVATE)
        val name = prefs.getString("last_name", null)

        if (name == null) {
            // nothing has been clicked yet
            binding.tvNoData.text = "No medallist viewed yet!\nGo back and tap one."
            binding.tvNoData.visibility = android.view.View.VISIBLE
            binding.cardDetail.visibility = android.view.View.GONE
        } else {
            val country = prefs.getString("last_country", "")
            val sport = prefs.getString("last_sport", "")
            val gold = prefs.getInt("last_gold", 0)
            val silver = prefs.getInt("last_silver", 0)
            val bronze = prefs.getInt("last_bronze", 0)
            val total = gold + silver + bronze

            binding.tvDetailName.text = name
            binding.tvDetailCountry.text = country
            binding.tvDetailSport.text = sport
            binding.tvDetailGold.text = gold.toString()
            binding.tvDetailSilver.text = silver.toString()
            binding.tvDetailBronze.text = bronze.toString()
            binding.tvDetailTotal.text = total.toString() + " medals overall"

            // colour the stripe depending on how many gold medals
            // same logic as the adapter
            val stripeColor: Int
            if (gold >= 5) {
                stripeColor = android.graphics.Color.parseColor("#FFD700")
            } else if (gold >= 2) {
                stripeColor = android.graphics.Color.parseColor("#B0BEC5")
            } else {
                stripeColor = android.graphics.Color.parseColor("#CD7F32")
            }
            binding.viewTierStripe.setBackgroundColor(stripeColor)

            binding.cardDetail.visibility = android.view.View.VISIBLE
            binding.tvNoData.visibility = android.view.View.GONE
        }
    }

    // back button in toolbar
    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}
