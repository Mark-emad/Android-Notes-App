package com.mark.noteapp

import android.content.Intent
import android.os.Bundle
import android.util.Log
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.floatingactionbutton.FloatingActionButton

class MainActivity : AppCompatActivity() {

   private lateinit var adapter: NoteAdapter
    private val notes = mutableListOf<Note>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        Log.d("TEST", "Notes at start: $notes")

        val rvNote = findViewById<RecyclerView>(R.id.rvNote)
        val addNoteFloatButton = findViewById<FloatingActionButton>(R.id.addNoteFloatButton)

         adapter = NoteAdapter(notes,  { position ->
                 notes.removeAt(position)
                 adapter.notifyDataSetChanged()
             })

        rvNote.layoutManager = LinearLayoutManager(this)
        rvNote.adapter = adapter

        addNoteFloatButton.setOnClickListener {
            val intent = Intent(this, AddNoteActivity::class.java)
            startActivityForResult(intent,1)
        }
    }
    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        Log.d("TEST", "onActivityResult called")
        Log.d("TEST", "Notes : $notes")

        if (requestCode == 1 && resultCode == RESULT_OK) {
            val title = data?.getStringExtra("title") ?: ""
            val content = data?.getStringExtra("content") ?: ""

            notes.add(Note(title, content))
            adapter.notifyDataSetChanged()
        }
    }
}