package com.example.myapplication.ui.fragments.detalle

import android.os.Bundle
import android.view.LayoutInflater
import android.view.Menu
import android.view.MenuInflater
import android.view.MenuItem
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.widget.SearchView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.MenuHost
import androidx.core.view.MenuProvider
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.myapplication.R
import com.example.myapplication.databinding.DetalleFragmentBinding
import com.example.myapplication.domain.model.Track
import com.example.myapplication.ui.commons.MarginItemDecoration
import com.example.myapplication.ui.commons.UiEvent
import com.example.myapplication.utils.Constants
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch
import kotlin.String
import kotlin.getValue

@AndroidEntryPoint
class DetalleFragment : Fragment(), MenuProvider {
    private var _binding : DetalleFragmentBinding? = null
    private val binding get() = _binding!!
    private lateinit var adapter : TrackAdapter
    private val args : DetalleFragmentArgs by navArgs()
    private val viewModel : DetalleViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = DetalleFragmentBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        events()
        recyclerViewConfig()
        observarViewModel()
        configAppBar()

        (requireActivity() as AppCompatActivity).supportActionBar?.title =
            args.album.name

    }

    private fun events() {
        with(binding) {
            buttonEditAlbum.setOnClickListener {
                findNavController().navigate(
                    DetalleFragmentDirections.actionDetalleFragmentToEditAlbumFragment(
                        args.album.id!!
                    )
                )
            }

            buttonEditFormat.setOnClickListener {
                findNavController().navigate(
                    DetalleFragmentDirections
                        .actionDetalleFragmentToEditFormatFragment(
                            args.album.id!!
                        )
                )
            }

            buttonDeleteAlbum.setOnClickListener {
                AlertDialog.Builder(requireContext())
                    .setTitle(Constants.DELETE_ALBUM_1)
                    .setMessage(Constants.DELETE_ALBUM_2 + args.album.name + Constants.QUESTION)
                    .setPositiveButton(Constants.DELETE) { _, _ ->

                        viewModel.handleEvent(
                            ListadoDetalleEvent.DeleteAlbum(
                                args.album
                            )
                        )
                    }
                    .setNegativeButton(Constants.CANCEL, null)
                    .show()
            }

            buttonAddTrack.setOnClickListener {
                findNavController().navigate(
                    DetalleFragmentDirections.actionDetalleFragmentToAddTrackFragment(
                        args.album.id!!
                    )
                )
            }
        }
    }

    private fun navigateToDetail(track : Track) {
        val action = DetalleFragmentDirections.
        actionDetalleFragmentToEditTracksFragment(
            args.album.id!!,
            track.id!!)
        findNavController().navigate(action)
    }

    private fun recyclerViewConfig(){
        adapter = TrackAdapter(itemClick = { track ->
            navigateToDetail(track)
        },
            actions = object : TrackAdapter.TrackActions {
                override fun onClick(track: Track) {
                    track.id?.let { navigateToDetail(track) }
                }
            })

        val layoutManager = LinearLayoutManager(requireContext())
        binding.recyclerViewTracks.layoutManager = layoutManager
        binding.recyclerViewTracks.adapter = adapter

        binding.recyclerViewTracks.addItemDecoration(
            MarginItemDecoration(
                (resources.getDimensionPixelSize(R.dimen.margin))
            )
        )
    }

    private fun observarViewModel() {
        viewLifecycleOwner.lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.uiState.collect { state ->
                    adapter.submitList(state.album?.trackList)
                    state.let {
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
                    state.album?.let { album ->
                        with(binding) {
                            val totalDuration = album.trackList?.sumOf { track -> track.duration ?: 0 }
                            val minutes = totalDuration?.div(60)
                            val seconds = totalDuration?.rem(60)

                            val minutesEdit = String.format("%02d", minutes)
                            val secondsEdit = String.format("%02d", seconds)

                            textAlbumGenre.text = album.genre
                            textAlbumPrice.text = album.price?.toString()

                            textFormatType.text = album.format?.type
                            textFormatEdition.text = album.format?.edition
                            textFormatReleaseDate.text = album.format?.releaseDate
                            switchFormatAvailable.isChecked = album.format?.available ?: false

                            textAlbumDuration.text = "$minutesEdit:$secondsEdit"
                        }
                    }
                }
            }
        }
    }

    override fun onResume() {
        super.onResume()

        viewModel.handleEvent(
            ListadoDetalleEvent.OnSelectAlbum(args.album.id!!)
        )
    }

    override fun onCreateMenu(menu: Menu, menuInflater: MenuInflater) {
        //Añade opciones al topAppBar.
        menuInflater.inflate(R.menu.menu_appbar_search, menu)

        //Controla la busqueda en el topAppBar.
        val actionSearch = menu.findItem(R.id.search).actionView as SearchView
        actionSearch.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
            override fun onQueryTextChange(newText: String?): Boolean {
                newText?.let {
                    val filtered = viewModel.uiState.value.album?.trackList?.filter { track ->
                        track.title?.contains(newText, ignoreCase = true) == true
                    }
                    adapter.submitList(filtered)
                }

                return false
            }

            override fun onQueryTextSubmit(query: String?): Boolean {
                return false
            }
        })
    }

    override fun onMenuItemSelected(menuItem: MenuItem): Boolean {
        return false
    }

    private fun configAppBar() {
        val menuHost : MenuHost = requireActivity()
        menuHost.addMenuProvider(this, viewLifecycleOwner, Lifecycle.State.RESUMED)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}