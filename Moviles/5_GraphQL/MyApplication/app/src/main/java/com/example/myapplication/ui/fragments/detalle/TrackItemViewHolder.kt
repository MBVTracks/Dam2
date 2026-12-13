package com.example.myapplication.ui.fragments.detalle

import android.view.View
import androidx.recyclerview.widget.RecyclerView
import com.example.myapplication.databinding.TrackViewBinding
import com.example.myapplication.domain.model.Track

class TrackItemViewHolder(
    itemView: View,
    val actions: TrackAdapter.TrackActions
) : RecyclerView.ViewHolder(itemView) {
    private val binding = TrackViewBinding.bind(itemView)

    fun bind(track: Track){
        with(binding) {
            textTrackTitle.text = track.title

            val minutos = track.duration?.div(60)
            val segundos = track.duration?.rem(60)

            textTrackDuration.text =
                String.format("%02d:%02d", minutos, segundos)

            itemView.setOnClickListener{
                actions.onClick(track)
            }
        }
    }
}