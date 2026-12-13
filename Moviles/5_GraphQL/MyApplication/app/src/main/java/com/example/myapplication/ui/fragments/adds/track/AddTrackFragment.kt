package com.example.myapplication.ui.fragments.adds.track

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import com.example.myapplication.databinding.AddTrackFragmentBinding
import com.example.myapplication.domain.model.Track
import com.example.myapplication.ui.commons.UiEvent
import com.example.myapplication.utils.Constants
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class AddTrackFragment : Fragment() {
    private var _binding : AddTrackFragmentBinding? = null
    private val binding get() = _binding!!
    private val args : AddTrackFragmentArgs by navArgs()
    private val viewModel : AddTrackViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = AddTrackFragmentBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        events()
        observarViewModel()

        (requireActivity() as AppCompatActivity).supportActionBar?.title =
            Constants.NEW_TRACK
    }

    private fun events() {
        with(binding) {
            buttonSaveTrack.setOnClickListener {
                val minutes = editTrackMinutes.text.toString().toInt()
                val seconds = editTrackSeconds.text.toString().toInt()

                if (minutes == null || seconds == null) {
                    // Mostrar error: campos obligatorios
                    return@setOnClickListener
                }

                if (seconds !in 0..59) {
                    editTrackSeconds.error = Constants.SECONDS_ERROR
                    return@setOnClickListener
                }

                val duration = (minutes * 60) + seconds

                viewModel.handleEvent(
                    ListadoAddTrackEvent.AddTrack(
                        Track(
                            title = editTrackTitle.text.toString(),
                            duration = duration,
                            isSingle = switchTrackSingle.isChecked,
                            idAlbum = args.albumId
                        )
                    )
                )
            }

            buttonCancelTrack.setOnClickListener {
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

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}