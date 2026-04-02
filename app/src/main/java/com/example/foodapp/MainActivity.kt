package com.example.foodapp

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.Spinner
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        //elements
        val btnConfirm = findViewById<Button>(R.id.btnConfirm)
        val btnReset = findViewById<Button>(R.id.btnReset)
        val spnOptions = findViewById<Spinner>(R.id.spnOptions)
        val tvOutput = findViewById<TextView>(R.id.tvOutput)
        //variables
        var output = ""
        var option = ""
        //spinner adapter
        spnOptions.adapter = ArrayAdapter<MealType>(this,
            android.R.layout.simple_list_item_1,
            MealType.entries)//or MealType.values()
        tvOutput.visibility = TextView.INVISIBLE
        //on click listeners
        btnReset.setOnClickListener {
            output = "Your meal will be displayed here"
            tvOutput.text = output
            spnOptions.setSelection(0)
            tvOutput.visibility = TextView.INVISIBLE
        }
        btnConfirm.setOnClickListener {
            option = spnOptions.selectedItem.toString()
            when(option) {
                MealType.Breakfast.toString() -> output = "You'll be having beans and toast"
                MealType.Brunch.toString() -> output = "You'll be having a sandwich"
                MealType.Lunch.toString() -> output = "You'll be having a chicken salad"
                MealType.Snack.toString() -> output = "You'll be having Lays chips"
                MealType.Dinner.toString() -> output = "You'll be having a steak"
                MealType.Dessert.toString() -> output = "You'll be having ice cream"
                MealType.Midnightsnack.toString() -> output = "You'll be having a packet of peanuts"
                MealType.Options.toString() -> output = "You haven't made a selection"
                else -> output = "You have made an invalid selection"
            }
            tvOutput.text = output

            tvOutput.visibility = TextView.VISIBLE
        }
    }
}//MainActivity class bracket
enum class MealType {
    Options,
    Breakfast,
    Brunch,
    Lunch,
    Snack,
    Dinner,
    Dessert,
    Midnightsnack
}