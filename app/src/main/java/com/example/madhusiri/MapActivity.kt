package com.example.madhusiri

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton
import kotlin.random.Random

class MapActivity : AppCompatActivity() {

    private lateinit var rvHives: RecyclerView
    private val hiveList = mutableListOf<Hive>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_map)

        rvHives = findViewById(R.id.rvHives)
        rvHives.layoutManager = LinearLayoutManager(this)
        
        generateRandomHives()
        
        val adapter = HiveAdapter(hiveList)
        rvHives.adapter = adapter

        findViewById<ExtendedFloatingActionButton>(R.id.fabAddHive).setOnClickListener {
            val newId = hiveList.size + 1
            val newHive = Hive(
                newId, 
                "My New Hive", 
                "0.1 km", 
                "Healthy", 
                12.97 + Random.nextDouble(0.01), 
                77.59 + Random.nextDouble(0.01)
            )
            hiveList.add(0, newHive)
            adapter.notifyItemInserted(0)
            rvHives.scrollToPosition(0)
            Toast.makeText(this, "Hive pinned at your current location!", Toast.LENGTH_SHORT).show()
        }
    }

    private fun generateRandomHives() {
        val owners = listOf("Ramu", "Somu", "Kiran", "Vijay", "Anand")
        for (i in 1..8) {
            val randomDist = String.format("%.1f", Random.nextDouble(0.2, 2.0))
            hiveList.add(
                Hive(
                    i,
                    owners.random() + "'s Hive",
                    "$randomDist km",
                    if (Random.nextBoolean()) "Active" else "Foraging",
                    12.97 + Random.nextDouble(-0.02, 0.02),
                    77.59 + Random.nextDouble(-0.02, 0.02)
                )
            )
        }
    }

    class HiveAdapter(private val hives: List<Hive>) : RecyclerView.Adapter<HiveAdapter.ViewHolder>() {
        class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
            val name: TextView = view.findViewById(android.R.id.text1)
            val details: TextView = view.findViewById(android.R.id.text2)
        }

        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
            val view = LayoutInflater.from(parent.context)
                .inflate(android.R.layout.simple_list_item_2, parent, false)
            return ViewHolder(view)
        }

        override fun onBindViewHolder(holder: ViewHolder, position: Int) {
            val hive = hives[position]
            holder.name.text = "📍 ${hive.ownerName}"
            holder.details.text = "Distance: ${hive.distance} | Status: ${hive.status}"
        }

        override fun getItemCount() = hives.size
    }
}