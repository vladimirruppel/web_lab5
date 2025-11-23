package com.example.notesapp.ui

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.ProgressBar
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.notesapp.R
import com.example.notesapp.data.RetrofitClient
import com.example.notesapp.models.Note
import kotlinx.coroutines.*
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class MainActivity : AppCompatActivity() {
    private lateinit var recyclerView: RecyclerView
    private lateinit var addNoteBtn: Button
    private lateinit var progressBar: ProgressBar
    private lateinit var emptyView: TextView
    private lateinit var adapter: NotesAdapter
    private val notes = mutableListOf<Note>()
    private val scope = MainScope()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        recyclerView = findViewById(R.id.notesRecyclerView)
        addNoteBtn = findViewById(R.id.addNoteBtn)
        progressBar = findViewById(R.id.progressBar)
        emptyView = findViewById(R.id.emptyView)

        adapter = NotesAdapter(notes, ::onEditNote, ::onDeleteNote)
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = adapter

        addNoteBtn.setOnClickListener {
            startActivity(Intent(this, AddEditNoteActivity::class.java))
        }

        loadNotes()
    }

    private fun loadNotes() {
        progressBar.visibility = View.VISIBLE
        emptyView.visibility = View.GONE

        RetrofitClient.api.getNotes().enqueue(object : Callback<List<Note>> {
            override fun onResponse(call: Call<List<Note>>, response: Response<List<Note>>) {
                progressBar.visibility = View.GONE

                if (response.isSuccessful && response.body() != null) {
                    val newNotes = response.body()!!
                    if (newNotes.isEmpty()) {
                        emptyView.visibility = View.VISIBLE
                    } else {
                        emptyView.visibility = View.GONE
                    }
                    adapter.updateNotes(newNotes)
                } else {
                    Toast.makeText(
                        this@MainActivity,
                        "Ошибка загрузки заметок",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }

            override fun onFailure(call: Call<List<Note>>, t: Throwable) {
                progressBar.visibility = View.GONE
                emptyView.visibility = View.VISIBLE
                emptyView.text = "Ошибка подключения к серверу.\nУбедитесь, что:\n1. Backend запущен (http://10.0.2.2:3000)\n2. Эмулятор может подключиться к локальному серверу"
                Toast.makeText(
                    this@MainActivity,
                    "Ошибка подключения: ${t.message}",
                    Toast.LENGTH_LONG
                ).show()
            }
        })
    }

    private fun onEditNote(note: Note) {
        val intent = Intent(this, AddEditNoteActivity::class.java)
        intent.putExtra("note_id", note.id)
        intent.putExtra("note_title", note.title)
        intent.putExtra("note_content", note.content)
        startActivity(intent)
    }

    private fun onDeleteNote(note: Note) {
        android.app.AlertDialog.Builder(this)
            .setTitle("Удалить заметку?")
            .setMessage("Вы уверены, что хотите удалить '${note.title}'?")
            .setPositiveButton("Удалить") { _, _ ->
                deleteNote(note)
            }
            .setNegativeButton("Отмена", null)
            .show()
    }

    private fun deleteNote(note: Note) {
        RetrofitClient.api.deleteNote(note.id).enqueue(object : Callback<Void> {
            override fun onResponse(call: Call<Void>, response: Response<Void>) {
                if (response.isSuccessful) {
                    adapter.removeNote(note)
                    Toast.makeText(
                        this@MainActivity,
                        "Заметка удалена",
                        Toast.LENGTH_SHORT
                    ).show()
                    if (notes.isEmpty()) {
                        emptyView.visibility = View.VISIBLE
                    }
                } else {
                    Toast.makeText(
                        this@MainActivity,
                        "Ошибка при удалении заметки",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }

            override fun onFailure(call: Call<Void>, t: Throwable) {
                Toast.makeText(
                    this@MainActivity,
                    "Ошибка подключения: ${t.message}",
                    Toast.LENGTH_SHORT
                ).show()
            }
        })
    }

    override fun onResume() {
        super.onResume()
        loadNotes() // Refresh notes when returning to this activity
    }

    override fun onDestroy() {
        super.onDestroy()
        scope.cancel()
    }
}
