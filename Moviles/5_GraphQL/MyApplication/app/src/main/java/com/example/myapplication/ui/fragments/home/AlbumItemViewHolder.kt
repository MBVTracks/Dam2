package com.example.myapplication.ui.fragments.home

import android.view.View
import androidx.recyclerview.widget.RecyclerView
import com.example.myapplication.databinding.DetalleViewBinding
import com.example.myapplication.domain.model.Album

class AlbumItemViewHolder(
    itemView: View,
    val actions: AlbumAdapter.AlbumActions
) : RecyclerView.ViewHolder(itemView) {
    private val binding = DetalleViewBinding.bind(itemView)

    fun bind(album: Album){
        with(binding) {
            textView2.text = album.name
            textView3.text = album.genre
            textView4.text = "$%.2f".format(album.price)
            textViewFormat.text = album.format?.type

            itemView.setOnLongClickListener{
                true
            }

            itemView.setOnClickListener {
                actions.onClick(album)
            }
        }
    }
}