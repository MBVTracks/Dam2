package com.example.myapplication.ui.fragments.detalle

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import com.example.myapplication.R
import com.example.myapplication.domain.model.Track

class TrackAdapter(
    val itemClick : (Track) -> Unit,
    val actions: TrackActions
) : ListAdapter<Track, TrackItemViewHolder>(DiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TrackItemViewHolder {
        return TrackItemViewHolder(
            LayoutInflater.from(parent.context)
                .inflate(R.layout.track_view, parent, false) ,actions
        )
    }

    override fun onBindViewHolder(holder: TrackItemViewHolder, position: Int) {
        val item = getItem(position)
        holder.bind(item)
    }

    class DiffCallback : DiffUtil.ItemCallback<Track>(){
        override fun areItemsTheSame(oldItem: Track, newItem: Track): Boolean {
            return oldItem.id == newItem.id
        }
        override fun areContentsTheSame(oldItem: Track, newItem: Track): Boolean {
            return oldItem == newItem
        }
    }

    interface TrackActions {
        fun onClick(track: Track)
    }
}