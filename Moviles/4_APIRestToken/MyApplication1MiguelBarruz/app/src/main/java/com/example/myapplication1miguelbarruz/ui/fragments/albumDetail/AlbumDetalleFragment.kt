package com.example.myapplication1miguelbarruz.ui.fragments.albumDetail

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.core.R
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import com.example.myapplication1miguelbarruz.databinding.AlbumDetalleBinding
import com.example.myapplication1miguelbarruz.ui.commons.UiEvent
import dagger.hilt.android.AndroidEntryPoint
import kotlin.getValue

@AndroidEntryPoint
class AlbumDetalleFragment : Fragment() {
    private var _binding: AlbumDetalleBinding? = null
    private val binding get() = _binding!!
    private val args: AlbumDetalleFragmentArgs by navArgs()
    private val viewModel: AlbumDetailViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = AlbumDetalleBinding.inflate(inflater, container, false)
        return binding.root
    }
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        mode()
        events()
        observarViewModel()
    }

    private fun mode() {
        if (args.isNew) {
            //Add
            binding.textView5.text = "Add Album"

            binding.button6.visibility = View.GONE
            binding.button7.visibility = View.GONE
            binding.button9.visibility = View.VISIBLE

        }
        else {
            //Update/Delete
            binding.textView5.text = "Edit Album"

            binding.button6.visibility = View.VISIBLE
            binding.button7.visibility = View.VISIBLE
            binding.button9.visibility = View.GONE
        }
    }

    private fun events() {
        with(binding) {
            button6.setOnClickListener {
                viewModel.handleEvent(
                    ListadoAlbumDetalleActivityEvent.EditAlbum(
                        id = args.album.id!!,
                        name = editTextView8.text.toString(),
                        price = textView10.text.toString().toDouble(),
                        genre = textView9.text.toString()
                    )
                )

                viewModel.eventoConsumido()
            }
            button7.setOnClickListener {
                viewModel.handleEvent(
                    ListadoAlbumDetalleActivityEvent.DeleteAlbum(args.album)
                )

                viewModel.eventoConsumido()
            }
            button9.setOnClickListener {
                //Add
                viewModel.handleEvent(
                    ListadoAlbumDetalleActivityEvent.AddAlbum(
                        name = editTextView8.text.toString(),
                        price = textView10.text.toString().toDouble(),
                        genre = textView9.text.toString()
                    )
                )
            }
        }
    }

    private fun observarViewModel() {
        viewModel.uiState.observe(viewLifecycleOwner) { state ->
            state?.let {
                state.event?.let { event ->
                    if (event is UiEvent.PopBackStack) {
                        findNavController().popBackStack()
                    } else if (event is UiEvent.ShowSnackbar) {
                        Toast.makeText(context, event.message, Toast.LENGTH_SHORT)
                            .show()
                    }
                    viewModel.eventoConsumido()
                }
                if (state.event == null) {
                    with(binding) {
                        val album = args.album

                        editTextView8.setText(album.albumName)
                        textView9.setText(album.albumGenre)
                        textView10.setText(album.albumPrice?.toString())
                    }
                }
            }
        }
    }
}