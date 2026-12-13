package com.example.myapplication1miguelbarruz.ui.fragments.home

import android.view.View
import androidx.recyclerview.widget.RecyclerView
import com.example.myapplication1miguelbarruz.databinding.AlbumViewBinding
import com.example.myapplication1miguelbarruz.domain.model.Album

class AlbumItemViewHolder(
    itemView: View,
    val actions: AlbumAdapter.AlbumActions
) : RecyclerView.ViewHolder(itemView) {
    private val binding = AlbumViewBinding.bind(itemView)

    fun bind(album: Album){
        with(binding){
            textView2.text = album.albumName
            textView3.text = album.albumGenre
            textView4.text = "$%.2f".format(album.albumPrice)

            itemView.setOnLongClickListener{
                true
            }

            itemView.setOnClickListener{
                actions.onClick(album)
            }
        }
    }
}