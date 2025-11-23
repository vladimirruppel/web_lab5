package com.example.notesapp.ui

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.notesapp.R
import com.example.notesapp.data.NoteRequest
import com.example.notesapp.data.RetrofitClient
import com.example.notesapp.models.Note
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class AddEditNoteActivity : AppCompatActivity() {
    private lateinit var titleInput: EditText
    private lateinit var contentInput: EditText
    private lateinit var saveBtn: Button
    private var noteId: Int? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_edit_note)

        titleInput = findViewById(R.id.titleInput)
        contentInput = findViewById(R.id.contentInput)
        saveBtn = findViewById(R.id.saveBtn)

        // Check if we're editing an existing note
        noteId = intent.getIntExtra("note_id", -1).takeIf { it != -1 }

        if (noteId != null) {
            // Editing mode
            title = "Редактировать заметку"
            titleInput.setText(intent.getStringExtra("note_title") ?: "")
            contentInput.setText(intent.getStringExtra("note_content") ?: "")
        } else {
            // Creating new note
            title = "Добавить заметку"
        }

        saveBtn.setOnClickListener {
            saveNote()
        }
    }

    private fun saveNote() {
        val title = titleInput.text.toString().trim()
        val content = contentInput.text.toString().trim()

        if (title.isEmpty() || content.isEmpty()) {
            Toast.makeText(this, "Заполните все поля", Toast.LENGTH_SHORT).show()
            return
        }

        val noteRequest = NoteRequest(title, content)

        if (noteId != null) {
            updateNote(noteRequest)
        } else {
            createNote(noteRequest)
        }
    }

    private fun createNote(noteRequest: NoteRequest) {
        saveBtn.isEnabled = false

        RetrofitClient.api.createNote(noteRequest).enqueue(object : Callback<Note> {
            override fun onResponse(call: Call<Note>, response: Response<Note>) {
                saveBtn.isEnabled = true

                if (response.isSuccessful) {
                    Toast.makeText(
                        this@AddEditNoteActivity,
                        "Заметка добавлена",
                        Toast.LENGTH_SHORT
                    ).show()
                    finish()
                } else {
                    Toast.makeText(
                        this@AddEditNoteActivity,
                        "Ошибка при создании заметки",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }

            override fun onFailure(call: Call<Note>, t: Throwable) {
                saveBtn.isEnabled = true
                Toast.makeText(
                    this@AddEditNoteActivity,
                    "Ошибка подключения: ${t.message}",
                    Toast.LENGTH_SHORT
                ).show()
            }
        })
    }

    private fun updateNote(noteRequest: NoteRequest) {
        saveBtn.isEnabled = false

        RetrofitClient.api.updateNote(noteId!!, noteRequest)
            .enqueue(object : Callback<Note> {
                override fun onResponse(call: Call<Note>, response: Response<Note>) {
                    saveBtn.isEnabled = true

                    if (response.isSuccessful) {
                        Toast.makeText(
                            this@AddEditNoteActivity,
                            "Заметка обновлена",
                            Toast.LENGTH_SHORT
                        ).show()
                        finish()
                    } else {
                        Toast.makeText(
                            this@AddEditNoteActivity,
                            "Ошибка при обновлении заметки",
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                }

                override fun onFailure(call: Call<Note>, t: Throwable) {
                    saveBtn.isEnabled = true
                    Toast.makeText(
                        this@AddEditNoteActivity,
                        "Ошибка подключения: ${t.message}",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            })
    }
}
