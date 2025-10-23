package com.example.savestateapp

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.widget.Button
import android.widget.EditText
import android.widget.TextView

class MainActivity : AppCompatActivity() {

    private lateinit var editTextName: EditText
    private lateinit var buttonShow: Button
    private lateinit var textViewWelcome: TextView

    // Clés pour le Bundle de sauvegarde
    private val KEY_NAME = "key_name"
    private val KEY_MESSAGE = "key_message"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        editTextName = findViewById(R.id.editTextName)
        buttonShow = findViewById(R.id.buttonShow)
        textViewWelcome = findViewById(R.id.textViewWelcome)

        buttonShow.setOnClickListener {
            val name = editTextName.text.toString()
            val message = if (name.isNotBlank()) "Bienvenue, $name !" else ""
            textViewWelcome.text = message
        }

        // Restaurer l'état si disponible
        if (savedInstanceState != null) {
            editTextName.setText(savedInstanceState.getString(KEY_NAME, ""))
            textViewWelcome.text = savedInstanceState.getString(KEY_MESSAGE, "")
        }
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        // Sauvegarder le nom et le message dans le Bundle
        outState.putString(KEY_NAME, editTextName.text.toString())
        outState.putString(KEY_MESSAGE, textViewWelcome.text.toString())
    }
}