package com.example.myapplication.ui.fragments.edits.format

import com.example.myapplication.R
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
import androidx.navigation.fragment.navArgs
import com.example.myapplication.databinding.EditFormatFragmentBinding
import com.example.myapplication.ui.commons.UiEvent
import com.example.myapplication.utils.Constants
import dagger.hilt.android.AndroidEntryPoint
import java.time.LocalDate
import java.time.format.DateTimeFormatter

@AndroidEntryPoint
class EditFormatFragment : Fragment() {
    private val dateFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd")
    private var _binding : EditFormatFragmentBinding? = null
    private val binding get() = _binding!!
    private val args : EditFormatFragmentArgs by navArgs()
    private val viewModel : EditFormatViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = EditFormatFragmentBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        configurarDropdown()
        events()
        observarViewModel()

        (requireActivity() as AppCompatActivity).supportActionBar?.title =
            Constants.EDIT_FORMAT

        viewModel.handleEvent(
            ListadoEditFormatEvent.OnSelectFormat(args.albumId)
        )
    }

    private fun events() {
        with(binding) {
            buttonSaveFormat.setOnClickListener {
                val format = viewModel.uiState.value?.format
                val releaseDateText = editFormatReleaseDate.text.toString()
                val releaseDate = LocalDate.parse(
                    releaseDateText,
                    dateFormatter
                )
                if (format != null) {
                    viewModel.handleEvent(
                        ListadoEditFormatEvent.EditFormat(
                            format.copy(
                                type = editFormatType.text.toString(),
                                edition = editFormatEdition.text.toString(),
                                releaseDate = releaseDate.toString(),
                                available = switchFormatAvailable.isChecked
                            )
                        )
                    )
                }
            }

            buttonCancelFormat.setOnClickListener {
                findNavController().popBackStack()
            }
        }
    }

    private fun observarViewModel() {
        viewModel.uiState.observe(viewLifecycleOwner) { state ->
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

                if (state.format != null) {
                    with(binding) {
                        editFormatType.setText(state.format.type, false)
                        editFormatEdition.setText(state.format.edition)
                        editFormatReleaseDate.setText(state.format.releaseDate?.format(dateFormatter))
                        switchFormatAvailable.isChecked = state.format.available ?: false
                    }
                }
            }
        }
    }

    private fun configurarDropdown() {
        val types = resources.getStringArray(R.array.format_types)

        val adapter = ArrayAdapter(
            requireContext(),
            android.R.layout.simple_dropdown_item_1line,
            types
        )

        binding.editFormatType.setAdapter(adapter)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}