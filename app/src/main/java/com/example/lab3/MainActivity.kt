package com.example.lab3

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.View
import android.widget.EditText
import android.widget.ImageView
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import com.uottawa.eecs.teammanager.Team

class MainActivity : AppCompatActivity() {

    private lateinit var logoImage: ImageView
    private var drawableName: String = "ic_logo_00"
    private lateinit var logoLauncher: ActivityResultLauncher<Intent>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        logoImage = findViewById(R.id.logoImage)

        logoLauncher = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
            if (result.resultCode == RESULT_OK) {
                val data = result.data
                if (data != null) {
                    val imageID = data.getIntExtra("imageID", R.id.teamid00)

                    drawableName = when (imageID) {
                        R.id.teamid00 -> "ic_logo_00"
                        R.id.teamid01 -> "ic_logo_01"
                        R.id.teamid02 -> "ic_logo_02"
                        R.id.teamid03 -> "ic_logo_03"
                        R.id.teamid04 -> "ic_logo_04"
                        R.id.teamid05 -> "ic_logo_05"
                        else -> "ic_logo_00"
                    }

                    val resID = resources.getIdentifier(drawableName, "drawable", packageName)
                    logoImage.setImageResource(resID)
                }
            }
        }
    }

    fun setLogo(view: View) {
        val intent = Intent(this, LogoSelectActivity::class.java)
        logoLauncher.launch(intent)
    }

    fun openInGoogleMaps(view: View) {
        val teamPostalCode = findViewById<EditText>(R.id.postalCode)
        val gmmIntentUri = Uri.parse("http://maps.google.co.in/maps?q=" + teamPostalCode.text)
        val mapIntent = Intent(Intent.ACTION_VIEW, gmmIntentUri)
        mapIntent.setPackage("com.google.android.apps.maps")
        startActivity(mapIntent)
    }

    fun submit(view: View) {
        val teamNameView = findViewById<EditText>(R.id.teamName)
        val postalCodeView = findViewById<EditText>(R.id.postalCode)

        val teamName = teamNameView.text.toString()
        val postalCode = postalCodeView.text.toString()

        val team = Team(teamName, postalCode, drawableName)
        val intent = Intent(this, ConfirmationActivity::class.java)
        intent.putExtra("teamInfo", team)
        startActivity(intent)
    }
}
