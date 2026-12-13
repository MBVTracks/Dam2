package com.example.myapplication.ui.fragments.edits.album

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import com.example.myapplication.databinding.EditAlbumFragmentBinding
import com.example.myapplication.ui.commons.UiEvent
import com.example.myapplication.utils.Constants
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class EditAlbumFragment : Fragment() {
    private var _binding : EditAlbumFragmentBinding? = null
    private val binding get() = _binding!!
    private val args : EditAlbumFragmentArgs by navArgs()
    private val viewModel : EditAlbumViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = EditAlbumFragmentBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        events()
        observarViewModel()

        (requireActivity() as AppCompatActivity).supportActionBar?.title =
            Constants.EDIT_ALBUM

        viewModel.handleEvent(
            ListadoEditAlbumEvent.OnSelectAlbum(args.albumId)
        )
    }

    private fun events() {
        with(binding) {
            buttonEditAlbum.setOnClickListener {
                val album = viewModel.uiState.value.album
                if (album != null) {
                    viewModel.handleEvent(
                        ListadoEditAlbumEvent.EditAlbum(
                            album.copy(
                                name = editAlbumName.text.toString(),
                                price = editAlbumPrice.text.toString().toDoubleOrNull(),
                                genre = editAlbumGenre.text.toString()
                            )

                        )
                    )
                }
            }

            buttonCancelAlbum.setOnClickListener {
                findNavController().popBackStack()
            }
        }
    }

    private fun observarViewModel() {
        viewLifecycleOwner.lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.uiState.collect { state ->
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

                        if (state.album != null) {
                            with(binding) {
                                editAlbumName.setText(state.album.name)
                                editAlbumPrice.setText(state.album.price?.toString())
                                editAlbumGenre.setText(state.album.genre)
                            }
                        }
                    }
                }
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}