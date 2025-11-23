package com.example.notesapp.ui

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.notesapp.R
import com.example.notesapp.models.Note

class NotesAdapter(
    private val notes: MutableList<Note>,
    private val onEditClick: (Note) -> Unit,
    private val onDeleteClick: (Note) -> Unit
) : RecyclerView.Adapter<NotesAdapter.NoteViewHolder>() {

    inner class NoteViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val titleView: TextView = itemView.findViewById(R.id.noteTitle)
        private val contentView: TextView = itemView.findViewById(R.id.noteContent)
        private val dateView: TextView = itemView.findViewById(R.id.noteDate)
        private val editBtn: Button = itemView.findViewById(R.id.editBtn)
        private val deleteBtn: Button = itemView.findViewById(R.id.deleteBtn)

        fun bind(note: Note) {
            titleView.text = note.title
            contentView.text = note.content
            dateView.text = note.createdAt

            editBtn.setOnClickListener {
                onEditClick(note)
            }

            deleteBtn.setOnClickListener {
                onDeleteClick(note)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): NoteViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_note, parent, false)
        return NoteViewHolder(view)
    }

    override fun onBindViewHolder(holder: NoteViewHolder, position: Int) {
        holder.bind(notes[position])
    }

    override fun getItemCount(): Int = notes.size

    fun updateNotes(newNotes: List<Note>) {
        notes.clear()
        notes.addAll(newNotes)
        notifyDataSetChanged()
    }

    fun removeNote(note: Note) {
        val index = notes.indexOf(note)
        if (index != -1) {
            notes.removeAt(index)
            notifyItemRemoved(index)
        }
    }
}
