package com.example.notesapp.data

import com.example.notesapp.models.Note
import retrofit2.Call
import retrofit2.http.*

interface NotesApi {
    /**
     * Get all notes
     */
    @GET("/notes")
    fun getNotes(): Call<List<Note>>

    /**
     * Get a single note by ID
     */
    @GET("/notes/{id}")
    fun getNote(@Path("id") id: Int): Call<Note>

    /**
     * Create a new note
     */
    @POST("/notes")
    fun createNote(@Body note: NoteRequest): Call<Note>

    /**
     * Update an existing note
     */
    @PUT("/notes/{id}")
    fun updateNote(@Path("id") id: Int, @Body note: NoteRequest): Call<Note>

    /**
     * Delete a note
     */
    @DELETE("/notes/{id}")
    fun deleteNote(@Path("id") id: Int): Call<Void>
}

data class NoteRequest(
    val title: String,
    val content: String
)
