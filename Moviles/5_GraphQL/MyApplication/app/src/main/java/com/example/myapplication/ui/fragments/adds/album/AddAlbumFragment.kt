package com.example.myapplication.ui.fragments.adds.album

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.example.myapplication.R
import com.example.myapplication.databinding.AddAlbumFragmentBinding
import com.example.myapplication.domain.model.Album
import com.example.myapplication.domain.model.Format
import com.example.myapplication.ui.commons.UiEvent
import com.example.myapplication.utils.Constants
import dagger.hilt.android.AndroidEntryPoint
import com.google.android.material.datepicker.MaterialDatePicker
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@AndroidEntryPoint
class AddAlbumFragment : Fragment() {
    private var _binding : AddAlbumFragmentBinding? = null
    private val binding get() = _binding!!
    private val viewModel : AddAlbumViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = AddAlbumFragmentBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        configurarDropdown()
        events()
        observarViewModel()

        (requireActivity() as AppCompatActivity).supportActionBar?.title =
            Constants.NEW_ALBUM
    }

    private fun events() {
        with(binding) {

            editReleaseDate.setOnClickListener {
                showDatePicker()
            }

            layoutReleaseDate.setEndIconOnClickListener {
                showDatePicker()
            }

            buttonSaveAlbum.setOnClickListener {
                viewModel.handleEvent(
                    ListadoAddAlbumEvent.AddAlbum(
                        Album(
                            name = editAlbumName.text.toString(),
                            price = editAlbumPrice.text.toString().toDoubleOrNull(),
                            genre = editAlbumGenre.text.toString(),
                            format = Format(
                                type = autoCompleteFormatType.text.toString(),
                                edition = editFormatEdition.text.toString(),
                                releaseDate = editReleaseDate.text.toString(),
                                available = switchFormatAvailable.isChecked
                            )
                        )
                    )
                )
            }

            buttonCancelAlbum.setOnClickListener {
                findNavController().popBackStack()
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
            }
        }
    }

    private fun showDatePicker() {
        val datePicker = MaterialDatePicker.Builder.datePicker()
            .setTitleText(Constants.SELECT_RELEASE_DATE)
            .build()

        datePicker.addOnPositiveButtonClickListener { selection ->

            val date = Date(selection)

            val format = SimpleDateFormat(Constants.DATE_FORMAT, Locale.getDefault())

            binding.editReleaseDate.setText(format.format(date))
        }

        datePicker.show(
            parentFragmentManager,
            Constants.DATE_PICKER
        )
    }

    private fun configurarDropdown() {
        val types = resources.getStringArray(R.array.format_types)

        val adapter = ArrayAdapter(
            requireContext(),
            android.R.layout.simple_dropdown_item_1line,
            types
        )

        binding.autoCompleteFormatType.setAdapter(adapter)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}