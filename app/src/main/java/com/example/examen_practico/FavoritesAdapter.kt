package com.example.examen_practico

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.examen_practico.databinding.ItemFavoriteBinding

class FavoritesAdapter(
    private val onDeleteClick: (PokemonEntity) -> Unit
) : RecyclerView.Adapter<FavoritesAdapter.ViewHolder>() {

    private var list = listOf<PokemonEntity>()

    fun updateList(newList: List<PokemonEntity>) {
        list = newList
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemFavoriteBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = list[position]
        holder.binding.tvName.text = item.name

        Glide.with(holder.itemView).load(item.imageUrl).into(holder.binding.ivPokemon)

        holder.binding.btnDelete.setOnClickListener { onDeleteClick(item) }
    }

    class ViewHolder(val binding: ItemFavoriteBinding) : RecyclerView.ViewHolder(binding.root)
    override fun getItemCount() = list.size
}