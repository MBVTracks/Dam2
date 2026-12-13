package com.example.myapplication.ui.fragments.edits.tracks

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import com.example.myapplication.databinding.EditTrackFragmentBinding
import com.example.myapplication.ui.commons.UiEvent
import com.example.myapplication.utils.Constants
import com.google.android.material.snackbar.Snackbar
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class EditTracksFragment : Fragment() {
    private var _binding : EditTrackFragmentBinding? = null
    private val binding get() = _binding!!
    private val args : EditTracksFragmentArgs by navArgs()
    private val viewModel : EditTracksViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = EditTrackFragmentBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        events()
        observarViewModel()

        (requireActivity() as AppCompatActivity).supportActionBar?.title =
            Constants.EDIT_TRACK

        viewModel.handleEvent(
            ListadoEditTracksEvent.OnSelectTrack(
                albumId = args.albumId,
                trackId = args.trackId
            )
        )
    }

    private fun events() {
        with(binding) {
            buttonSaveTrack.setOnClickListener {
                val track = viewModel.uiState.value?.track

                val minutes = editTrackMinutes.text.toString().toIntOrNull()
                val seconds = editTrackSeconds.text.toString().toIntOrNull()

                if (minutes == null || minutes < 0) {
                    editTrackMinutes.error = Constants.ERROR_MINUTOS
                    return@setOnClickListener
                }

                if (seconds == null || seconds !in 0..59) {
                    editTrackSeconds.error = Constants.SECONDS_ERROR
                    return@setOnClickListener
                }

                val duration = (minutes * 60) + seconds

                if (track != null) {
                    viewModel.handleEvent(
                        ListadoEditTracksEvent.EditTrack(
                            track.copy(
                                title = editTrackTitle.text.toString(),
                                duration = duration,
                                isSingle = switchTrackSingle.isChecked
                            )
                        )
                    )
                }
            }

            buttonDeleteTrack.setOnClickListener {
                AlertDialog.Builder(requireContext())
                    .setTitle(Constants.DELETE_TRACK_1)
                    .setMessage(Constants.DELETE_TRACK_2 + viewModel.uiState.value?.track?.title + Constants.QUESTION)
                    .setPositiveButton(Constants.DELETE) { _, _ ->
                        viewModel.handleEvent(
                            ListadoEditTracksEvent.DeleteTrack(
                                args.trackId
                            )
                        )
                    }
                    .setNegativeButton(Constants.CANCEL, null)
                    .show()
            }

            buttonCancelTrack.setOnClickListener {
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
                        //UNDO. Autor ChatGPT.
                        val mys = Snackbar.make(binding.root, event.message, Snackbar.LENGTH_SHORT)
                        mys.setAction(Constants.UNDO) {
                            viewModel.handleEvent(
                                ListadoEditTracksEvent.UndoDeleteTrack
                            )
                        }
                        mys.addCallback(object : Snackbar.Callback() {

                            override fun onDismissed(
                                transientBottomBar: Snackbar?,
                                event: Int
                            ) {
                                super.onDismissed(transientBottomBar, event)

                                // Si NO se ha pulsado UNDO, volvemos atrás
                                if (event != DISMISS_EVENT_ACTION) {
                                    findNavController().popBackStack()
                                }
                            }
                        })
                        mys.show()
                    }

                    viewModel.eventoConsumido()
                }

                state.track?.let { track ->
                    with(binding) {

                        val minutes = track.duration?.div(60)
                        val seconds = track.duration?.rem(60)

                        val minutesEdit = String.format("%02d", minutes)
                        val secondsEdit = String.format("%02d", seconds)

                        editTrackTitle.setText(track.title)
                        editTrackMinutes.setText(
                            minutesEdit
                        )
                        editTrackSeconds.setText(
                            secondsEdit
                        )
                        switchTrackSingle.isChecked = track.isSingle ?: false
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