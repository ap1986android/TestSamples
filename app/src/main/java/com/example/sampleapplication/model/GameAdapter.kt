package com.example.sampleapplication.model

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.TextView
import com.example.sampleapplication.R

class GameAdapter(context: Context, private val list: List<GameTask>)
    : ArrayAdapter<GameTask>(context, 0, list) {

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val view = convertView ?: LayoutInflater.from(context)
            .inflate(R.layout.game_item, parent, false)

        val gameName = view.findViewById<TextView>(R.id.gameName)
        val gameTime = view.findViewById<TextView>(R.id.gameTime)

        val item = list[position]

        gameName.text = item.homeTeam
        gameTime.text = item.utcTimeStamp

        return view
    }
}

