
package com.mindmatrix.channapatna

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.mindmatrix.channapatna.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.verifyButton.setOnClickListener {
            val toyId = binding.toyIdInput.text.toString()

            if (toyId == "123456") {
                binding.resultText.text =
                    "Artisan: Ramesh Kumar\nToy: Wooden Horse\nMade using natural lac dyes."
            } else {
                binding.resultText.text = "Invalid Toy ID"
            }
        }
    }
}
