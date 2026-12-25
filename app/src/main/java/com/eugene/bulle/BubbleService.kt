package com.eugene.bulle

import android.app.Service
import android.content.Intent
import android.graphics.PixelFormat
import android.os.IBinder
import android.view.Gravity
import android.view.MotionEvent
import android.view.WindowManager
import android.widget.Button
import android.widget.Toast
import kotlin.math.abs

class BubbleService : Service() {
    private lateinit var wm: WindowManager
    private lateinit var bouton: Button
    override fun onBind(intent: Intent?): IBinder? = null
    override fun onCreate() {
        super.onCreate()
        wm = getSystemService(WINDOW_SERVICE) as WindowManager
        bouton = Button(this)
        bouton.text = "IA"
        val params = WindowManager.LayoutParams(
            180, 180,
            WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY,
            WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE,
            PixelFormat.TRANSLUCENT
        )
        params.gravity = Gravity.TOP or Gravity.START
        params.x = 50
        params.y = 300
        var startX = 0; var startY = 0; var touchX = 0f; var touchY = 0f
        bouton.setOnTouchListener { _, e ->
            when (e.action) {
                MotionEvent.ACTION_DOWN -> { startX = params.x; startY = params.y; touchX = e.rawX; touchY = e.rawY; true }
                MotionEvent.ACTION_MOVE -> { params.x = startX + (e.rawX - touchX).toInt(); params.y = startY + (e.rawY - touchY).toInt(); wm.updateViewLayout(bouton, params); true }
                MotionEvent.ACTION_UP -> {
                    if (abs(e.rawX - touchX) < 15 && abs(e.rawY - touchY) < 15) {
                        Toast.makeText(this, "Assistant Bulle : bientôt la discussion ici", Toast.LENGTH_LONG).show()
                    }
                    true
                }
                else -> false
            }
        }
        wm.addView(bouton, params)
    }
    override fun onDestroy() { super.onDestroy(); if (::bouton.isInitialized) wm.removeView(bouton) }
}
