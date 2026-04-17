package com.mark.noteapp

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class AddNoteActivity : AppCompatActivity(){
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_note)


        val etTitle = findViewById<EditText>(R.id.etTitle)
        val etContent = findViewById<EditText>(R.id.etContent)
        val btnSaveNote = findViewById<Button>(R.id.btnSaveNote)

        btnSaveNote.setOnClickListener {
            val title = etTitle.text.toString()
            val content = etContent.text.toString()

            val intent = Intent()
            intent.putExtra("title", title)
            intent.putExtra("content", content)
            setResult(RESULT_OK, intent)
            finish()
        }

    }
}