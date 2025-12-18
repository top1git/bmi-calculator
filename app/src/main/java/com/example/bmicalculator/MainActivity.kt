package com.example.bmicalculator

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.bmicalculator.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnCalculate.setOnClickListener{
            val heightCm = binding.etHeight.text.toString()
            val weightkg =binding.etWeight.text.toString()

            if(heightCm.isNotEmpty() && weightkg.isNotEmpty()){

                val heightMeter = heightCm.toDouble()/100
                val weight = weightkg.toDouble()
                val bmi = weight/(heightMeter * heightMeter)
                binding.tvResult.text ="Your BMi: %.2f".format(bmi)
        }else {
                binding.tvResult.text = "Please enter height & weight"
            }
            }





        enableEdgeToEdge()

    }
}