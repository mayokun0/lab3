package com.example.lab3

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.uottawa.eecs.teammanager.Team

class ConfirmationActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_confirmation)

        val team = if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.TIRAMISU) {
            intent.getSerializableExtra("teamInfo", Team::class.java)
        } else {
            @Suppress("DEPRECATION")
            intent.getSerializableExtra("teamInfo") as? Team
        }

        if (team != null) {
            val teamName = findViewById<TextView>(R.id.teamNameTextViewId)
            teamName.text = team.name

            val teamPostalCode = findViewById<TextView>(R.id.postalCodeTextViewId)
            teamPostalCode.text = team.postalCode

            val logoImage = findViewById<ImageView>(R.id.teamLogoId)
            val resID = resources.getIdentifier(team.drawableName, "drawable", packageName)
            logoImage.setImageResource(resID)
        }
    }
}
