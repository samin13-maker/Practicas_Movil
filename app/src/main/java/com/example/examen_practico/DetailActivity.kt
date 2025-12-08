package com.example.examen_practico

import android.annotation.SuppressLint
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.bumptech.glide.Glide
import kotlinx.coroutines.launch
import com.example.examen_practico.databinding.ActivityDetailBinding

class DetailActivity : AppCompatActivity() {
    private lateinit var binding: ActivityDetailBinding
    private lateinit var db: AppDatabase
    private var currentPokemon: PokemonEntity? = null

    @SuppressLint("SetTextI18n")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        db = AppDatabase.getDatabase(this)

        val id = intent.getIntExtra("id", 0)
        val name = intent.getStringExtra("name") ?: ""
        val image = intent.getStringExtra("image") ?: ""
        val height = intent.getIntExtra("height", 0)
        val weight = intent.getIntExtra("weight", 0)
        val type = intent.getStringExtra("type") ?: ""

        binding.tvName.text = name.uppercase()
        binding.tvHeight.text = "$height dm"
        binding.tvWeight.text = "$weight hg"
        binding.tvType.text = type.uppercase()

        Glide.with(this).load(image).into(binding.ivPokemon)

        currentPokemon = PokemonEntity(id, name, image, height, weight, type)

        checkIfFavorite(name)

        binding.btnFavorite.setOnClickListener {
            saveToFavorites()
        }
    }

    private fun checkIfFavorite(name: String) {
        lifecycleScope.launch {
            lifecycleScope.launch {
                val existe = db.pokemonDao().isFavorite(name)
                if (existe) {
                    binding.btnFavorite.setImageResource(android.R.drawable.btn_star_big_on)
                } else {
                    binding.btnFavorite.setImageResource(android.R.drawable.btn_star_big_off)
                }
            }
        }
    }

    private fun saveToFavorites() {
        currentPokemon?.let { pokemon ->
            lifecycleScope.launch {
                try {
                    db.pokemonDao().insert(pokemon)

                    binding.btnFavorite.setImageResource(android.R.drawable.btn_star_big_on)

                    Toast.makeText(this@DetailActivity, "¡Guardado Correctamente!", Toast.LENGTH_SHORT).show()
                } catch (e: Exception) {
                    Toast.makeText(this@DetailActivity, "Error: ${e.message}", Toast.LENGTH_LONG).show()
                }
            }
        }
    }
}