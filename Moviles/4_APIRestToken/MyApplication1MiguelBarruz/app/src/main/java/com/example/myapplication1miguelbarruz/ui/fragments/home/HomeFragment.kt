package com.example.myapplication1miguelbarruz.ui.fragments.home

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.myapplication1miguelbarruz.R
import com.example.myapplication1miguelbarruz.databinding.HomeFragmentBinding
import com.example.myapplication1miguelbarruz.domain.model.Album
import com.example.myapplication1miguelbarruz.ui.commons.MarginItemDecoration
import com.example.myapplication1miguelbarruz.ui.commons.UiEvent
import dagger.hilt.android.AndroidEntryPoint
import kotlin.getValue

@AndroidEntryPoint
class HomeFragment : Fragment() {
    private var _binding: HomeFragmentBinding? = null
    private val binding get() = _binding!!
    private lateinit var adapter : AlbumAdapter
    private val viewModel: HomeViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = HomeFragmentBinding.inflate(inflater, container, false)
        return binding.root
    }
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        events()
        observarViewModel()
        recyclerViewConfig()

        viewModel.handleEvent(
            ListadoHomeActivityEvent.OnSelectAlbum
        )
    }
    private fun events() {
        with(binding) {
            button4?.setOnClickListener {
                navigateFromAddButton()
            }
        }
    }
    private fun recyclerViewConfig(){
        adapter = AlbumAdapter(itemClick = { album ->
            album.id?.let { navigateToDetail(album) }
        },
            actions = object : AlbumAdapter.AlbumActions {
                override fun onClick(album: Album) {
                    album.id?.let { navigateToDetail(album) }
                }
            }
        )

        val layoutManager = LinearLayoutManager(requireContext())
        binding.recyclerView?.layoutManager = layoutManager
        binding.recyclerView?.adapter = adapter

        binding.recyclerView?.addItemDecoration(
            MarginItemDecoration(
                (resources.getDimensionPixelSize(R.dimen.margin))
            )
        )
    }
    private fun navigateToDetail(album: Album) {
        val action = HomeFragmentDirections.actionHomeFragmentToAlbumDetalleFragment(album, false)
        findNavController().navigate(action)
    }
    private fun navigateFromAddButton() {
        val action = HomeFragmentDirections.actionHomeFragmentToAlbumDetalleFragment(Album(),true)
        findNavController().navigate(action)
    }
    private fun observarViewModel() {
        viewModel.uiState.observe(viewLifecycleOwner) { state ->
            adapter.submitList(state.albumList)
            state.event?.let { event ->
                if (event is UiEvent.PopBackStack) {
                    findNavController().popBackStack()
                } else if (event is UiEvent.ShowSnackbar) {
                    Toast.makeText(context, event.message, Toast.LENGTH_SHORT)
                        .show()
                }

                viewModel.eventoConsumido()
            }
        }
    }
}