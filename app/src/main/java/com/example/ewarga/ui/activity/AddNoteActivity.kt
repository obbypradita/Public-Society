package com.example.ewarga.ui.activity

import android.os.Bundle
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.example.ewarga.data.model.Note
import com.example.ewarga.databinding.ActivityAddNoteBinding
import com.example.ewarga.ui.viewmodel.NoteViewModel
import dagger.hilt.android.AndroidEntryPoint
import kotlin.text.isNullOrEmpty

@AndroidEntryPoint
class AddNoteActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAddNoteBinding
    private val noteViewModel: NoteViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityAddNoteBinding.inflate(layoutInflater)
        setContentView(binding.root)
//        setupViewModel()

        binding.fab.setOnClickListener { view ->
//            Snackbar.make(view, "Save", Snackbar.LENGTH_LONG)
//                .setAction("Action", null)
//                .setAnchorView(R.id.fab).show()
            val title = binding.etTitle.text.toString()
            val desc = binding.etDesc.text.toString()

            if (title.isNullOrEmpty() || desc.isNullOrEmpty()) {
                Toast.makeText(applicationContext, "Insert Data", Toast.LENGTH_SHORT).show()
            } else {
//                Note.id = title
                // Insert into DB
                noteViewModel.insert(Note(null, title, desc))
                Toast.makeText(applicationContext, "Saved", Toast.LENGTH_SHORT).show()
                finish()
            }
        }
    }

//    private fun setupViewModel() {
//        val noteRepository = NoteRepository(AppDatabase.getInstance(applicationContext))
//        val viewModelProvideFactory = NoteViewModelFactory(noteRepository)
//
//        noteViewModel = ViewModelProvider(this, viewModelProvideFactory).get(NoteViewModel::class.java)
//    }
}