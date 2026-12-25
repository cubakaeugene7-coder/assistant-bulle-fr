package com.eugene.bulle

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.provider.Settings
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.setPadding(60, 80, 60, 60)
        val titre = TextView(this)
        titre.text = "Assistant Bulle"
        titre.textSize = 28f
        val info = TextView(this)
        info.text = "Clique sur le bouton, autorise l'affichage par-dessus les autres applications, puis reviens ici et clique encore."
        info.textSize = 18f
        val bouton = Button(this)
        bouton.text = "Démarrer la bulle"
        bouton.setOnClickListener {
            if (!Settings.canDrawOverlays(this)) {
                startActivity(Intent(Settings.ACTION_MANAGE_OVERLAY_PERMISSION, Uri.parse("package:$packageName")))
            } else {
                startService(Intent(this, BubbleService::class.java))
                finish()
            }
        }
        layout.addView(titre)
        layout.addView(info)
        layout.addView(bouton)
        setContentView(layout)
    }
}
