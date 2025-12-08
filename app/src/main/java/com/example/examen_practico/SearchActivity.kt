package com.example.examen_practico

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch
import com.example.examen_practico.databinding.ActivitySearchBinding

class SearchActivity : AppCompatActivity() {
    private lateinit var binding: ActivitySearchBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySearchBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnSearch.setOnClickListener {
            val query = binding.etSearch.text.toString().lowercase().trim()
            if (query.isNotEmpty()) searchPokemon(query)
        }

        binding.btnGoToFavorites.setOnClickListener {
            startActivity(Intent(this, FavoritesActivity::class.java))
        }
    }

    private fun searchPokemon(name: String) {
        lifecycleScope.launch {
            try {
                val response = RetrofitClient.instance.getPokemon(name)

                val intent = Intent(this@SearchActivity, DetailActivity::class.java)
                intent.putExtra("id", response.id)
                intent.putExtra("name", response.name)
                intent.putExtra("image", response.sprites.front_default)
                intent.putExtra("height", response.height)
                intent.putExtra("weight", response.weight)
                val typeName = if (response.types.isNotEmpty()) response.types[0].type.name else "Normal"
                intent.putExtra("type", typeName)
                startActivity(intent)
            } catch (e: Exception) {
                Toast.makeText(this@SearchActivity, "No encontrado", Toast.LENGTH_SHORT).show()
            }
        }
    }
}

