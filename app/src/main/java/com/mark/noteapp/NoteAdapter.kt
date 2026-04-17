package com.mark.noteapp

import android.view.*
import android.widget.*
import androidx.recyclerview.widget.RecyclerView

class NoteAdapter(
    val notes: MutableList<Note>,
    val onDelete: (Int) -> Unit
) : RecyclerView.Adapter<NoteAdapter.NoteViewHolder>() {
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): NoteViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.note_design, parent, false)
        return NoteViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: NoteViewHolder,
        position: Int
    ) {
        holder.itemView.apply {
            holder.noteTitle.text = notes[position].title
            holder.deleteNoteBtn.setOnClickListener {
                onDelete(position)
            }
        }
    }

    override fun getItemCount(): Int {
        return notes.size
    }

    inner class NoteViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val noteTitle: TextView = itemView.findViewById(R.id.noteTitle)
        val deleteNoteBtn: ImageView = itemView.findViewById(R.id.deleteNoteBtn)
    }


}