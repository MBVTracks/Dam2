package com.example.myapplication.ui.fragments.home

import android.os.Bundle
import android.view.LayoutInflater
import android.view.Menu
import android.view.MenuInflater
import android.view.MenuItem
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.widget.SearchView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.MenuHost
import androidx.core.view.MenuProvider
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.myapplication.R
import com.example.myapplication.databinding.HomeFragmentBinding
import com.example.myapplication.domain.model.Album
import com.example.myapplication.ui.commons.MarginItemDecoration
import com.example.myapplication.ui.commons.UiEvent
import com.example.myapplication.utils.Constants
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch
import kotlin.getValue

@AndroidEntryPoint
class HomeFragment : Fragment(), MenuProvider {
    private var _binding : HomeFragmentBinding? = null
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
        configAppBar()

        (requireActivity() as AppCompatActivity).supportActionBar?.title =
            Constants.ALBUMS
    }

    private fun events() {
        with(binding) {
            buttonAddAlbum.setOnClickListener {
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
        binding.recyclerView.layoutManager = layoutManager
        binding.recyclerView.adapter = adapter

        binding.recyclerView.addItemDecoration(
            MarginItemDecoration(
                (resources.getDimensionPixelSize(R.dimen.margin))
            )
        )
    }

    private fun navigateToDetail(album: Album) {
        val action = HomeFragmentDirections.actionHomeFragmentToDetalleFragment(album, false)
        findNavController().navigate(action)
    }
    private fun navigateFromAddButton() {
        val action = HomeFragmentDirections.actionHomeFragmentToAddAlbumFragment()
        findNavController().navigate(action)
    }

    private fun observarViewModel() {
        viewLifecycleOwner.lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.uiState.collect { state ->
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
    }

    override fun onCreateMenu(menu: Menu, menuInflater: MenuInflater) {
        //Añade opciones al topAppBar.
        menuInflater.inflate(R.menu.menu_appbar_search, menu)

        //Controla la busqueda en el topAppBar.
        val actionSearch = menu.findItem(R.id.search).actionView as SearchView
        actionSearch.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
            override fun onQueryTextChange(newText: String?): Boolean {
                newText?.let {
                    val filtered = viewModel.uiState.value.albumList.filter { album ->
                        album.name?.contains(newText, ignoreCase = true)  == true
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

    override fun onResume() {
        super.onResume()
        viewModel.handleEvent(ListadoHomeEvent.OnSelectAlbum)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}