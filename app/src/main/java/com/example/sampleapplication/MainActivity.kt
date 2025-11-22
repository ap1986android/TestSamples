package com.example.sampleapplication

import android.os.Bundle
import android.widget.ListView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.example.sampleapplication.model.GameAdapter
import com.example.sampleapplication.model.GameViewModel

class MainActivity : AppCompatActivity() {

    private lateinit var viewModel: GameViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val listView = findViewById<ListView>(R.id.listViewGames)

        viewModel = ViewModelProvider(this).get(GameViewModel::class.java)

        viewModel.games.observe(this) { games ->
            listView.adapter = games?.let { GameAdapter(this, it) }
        }

        viewModel.error.observe(this) { msg ->
            msg?.let {
                Toast.makeText(this, it, Toast.LENGTH_LONG).show()
            }
        }

        viewModel.loadGames()
    }
}

