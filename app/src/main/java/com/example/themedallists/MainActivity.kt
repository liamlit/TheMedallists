package com.example.themedallists

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.Menu
import android.view.MenuItem
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.themedallists.databinding.ActivityMainBinding
import com.google.android.material.snackbar.Snackbar

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    // keys for shared preferences
    val PREFS_NAME = "MedalllistPrefs"
    val KEY_NAME = "last_name"
    val KEY_COUNTRY = "last_country"
    val KEY_SPORT = "last_sport"
    val KEY_GOLD = "last_gold"
    val KEY_SILVER = "last_silver"
    val KEY_BRONZE = "last_bronze"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setSupportActionBar(binding.toolbar)
        title = "Olympic Medallists"

        // read the csv file and build a list
        val medallistList = mutableListOf<MedallistItem>()

        try {
            val inputStream = assets.open("medallists.csv")
            val reader = inputStream.bufferedReader()
            val lines = reader.readLines()

            // skip the first line (header)
            for (i in 1 until lines.size) {
                val line = lines[i]
                if (line.isNotEmpty()) {
                    val parts = line.split(",")
                    val item = MedallistItem(
                        name = parts[0].trim(),
                        country = parts[1].trim(),
                        sport = parts[2].trim(),
                        gold = parts[3].trim().toInt(),
                        silver = parts[4].trim().toInt(),
                        bronze = parts[5].trim().toInt()
                    )
                    medallistList.add(item)
                }
            }

            Log.d("MainActivity", "loaded " + medallistList.size + " items from csv")

        } catch (e: Exception) {
            // TODO: show an error message to the user maybe?
            Log.e("MainActivity", "error reading csv: " + e.message)
            Toast.makeText(this, "Error loading data", Toast.LENGTH_SHORT).show()
        }

        val adapter = MedallistAdapter(medallistList) { item ->

            // save the clicked item to shared preferences
            val prefs = getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
            val editor = prefs.edit()
            editor.putString(KEY_NAME, item.name)
            editor.putString(KEY_COUNTRY, item.country)
            editor.putString(KEY_SPORT, item.sport)
            editor.putInt(KEY_GOLD, item.gold)
            editor.putInt(KEY_SILVER, item.silver)
            editor.putInt(KEY_BRONZE, item.bronze)
            editor.commit()

            Log.d("MainActivity", "saved: " + item.name)

            // show a snackbar with their medal info
            Snackbar.make(
                binding.root,
                item.name + " – 🥇 " + item.gold + "  🥈 " + item.silver + "  🥉 " + item.bronze,
                Snackbar.LENGTH_LONG
            ).show()
        }

        binding.recyclerView.layoutManager = LinearLayoutManager(this)
        binding.recyclerView.adapter = adapter
    }

    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        menuInflater.inflate(R.menu.menu_main, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        if (item.itemId == R.id.action_last_clicked) {
            val intent = Intent(this, LastClickedActivity::class.java)
            startActivity(intent)
            return true
        }
        return super.onOptionsItemSelected(item)
    }
}
