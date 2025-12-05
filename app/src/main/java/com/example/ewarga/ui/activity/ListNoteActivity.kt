package com.example.ewarga.ui.activity

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.LinearLayout
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.navigation.ui.AppBarConfiguration
import androidx.recyclerview.widget.StaggeredGridLayoutManager
import com.example.ewarga.data.model.Note
import com.example.ewarga.databinding.ActivityListNoteBinding
import com.example.ewarga.listener.OnNoteClickListener
import com.example.ewarga.ui.adapter.ListNoteAdapter
import com.example.ewarga.ui.viewmodel.NoteViewModel
import dagger.hilt.android.AndroidEntryPoint
import kotlin.jvm.java
import kotlin.let

@AndroidEntryPoint
class ListNoteActivity : AppCompatActivity() {

    private lateinit var appBarConfiguration: AppBarConfiguration
    private lateinit var binding: ActivityListNoteBinding
//    private val binding by lazy { ActivityListNoteBinding.inflate(layoutInflater) }
    private val noteViewModel: NoteViewModel by viewModels()
    private lateinit var adapter: ListNoteAdapter
//    private val noteViewModel: NoteViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityListNoteBinding.inflate(layoutInflater)
        setContentView(binding.root)
//        setupViewModel()

//        setSupportActionBar(binding.toolbar)

        adapter = ListNoteAdapter(applicationContext, object : OnNoteClickListener {
            override fun onDelete(note: Note) {
//                noteViewModel.delete(note)
                Toast.makeText(applicationContext, note.title, Toast.LENGTH_SHORT).show()
            }
        })
//
        binding.recyclerView.setHasFixedSize(true)
        binding.recyclerView.layoutManager = StaggeredGridLayoutManager(2, LinearLayout.VERTICAL)
//        binding.recyclerView.layoutManager = LinearLayoutManager(this)
        binding.recyclerView.adapter = adapter

//        val navController = findNavController(R.id.nav_host_fragment_content_list_note)
//        appBarConfiguration = AppBarConfiguration(navController.graph)
//        setupActionBarWithNavController(navController, appBarConfiguration)

        binding.fab.setOnClickListener { view ->
//            Snackbar.make(view, "Replace with your own action", Snackbar.LENGTH_LONG)
//                .setAction("Action", null)
//                .setAnchorView(R.id.fab).show()
            val intent = Intent(applicationContext, AddNoteActivity::class.java)
            startActivity(intent)
        }

        noteViewModel.getAll().observe(this) { listNote ->
            listNote.let {
                Log.d("ListNoteActivity", "Notes observed: ${listNote.size}")
                adapter.updateList(it)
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