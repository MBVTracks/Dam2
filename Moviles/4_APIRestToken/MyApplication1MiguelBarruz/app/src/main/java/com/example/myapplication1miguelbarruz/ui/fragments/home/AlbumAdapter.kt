package com.example.myapplication1miguelbarruz.ui.fragments.home

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import com.example.myapplication1miguelbarruz.R
import com.example.myapplication1miguelbarruz.domain.model.Album

class AlbumAdapter(
    val itemClick : (Album) -> Unit,
    val actions: AlbumActions
) : ListAdapter<Album, AlbumItemViewHolder>(DiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AlbumItemViewHolder {
        return AlbumItemViewHolder(
            LayoutInflater.from(parent.context)
                .inflate(R.layout.album_view, parent, false),actions
        )
    }
    override fun onBindViewHolder(holder: AlbumItemViewHolder, position: Int) {
        val item = getItem(position)
        holder.bind(item)
    }

    class DiffCallback : DiffUtil.ItemCallback<Album>(){
        override fun areItemsTheSame(oldItem: Album, newItem: Album): Boolean {
            return oldItem.id == newItem.id
        }
        override fun areContentsTheSame(oldItem: Album, newItem: Album): Boolean {
            return oldItem == newItem
        }
    }
    interface AlbumActions {
        fun onClick(album: Album)
    }
}