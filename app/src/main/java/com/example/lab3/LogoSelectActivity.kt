package com.example.lab3

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity

class LogoSelectActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_logo_select)
    }

    fun setTeamLogo(view: View) {
        // Creating a Return intent to pass to the Main Activity
        val returnIntent = Intent()

        // Figuring out which image was clicked
        val selectedImage = view as ImageView

        // Adding stuff to the return intent
        returnIntent.putExtra("imageID", selectedImage.id)
        setResult(RESULT_OK, returnIntent)

        // Finishing Activity and return to main screen!
        finish()
    }
}
