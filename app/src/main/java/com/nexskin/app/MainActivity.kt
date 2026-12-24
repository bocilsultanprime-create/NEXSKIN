package com.nexskin.app

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {

override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)

    window.statusBarColor = Color.rgb(15, 15, 25)
    window.navigationBarColor = Color.rgb(15, 15, 25)

    val layout = LinearLayout(this).apply {
        orientation = LinearLayout.VERTICAL
        gravity = Gravity.CENTER
        setPadding(24, 24, 24, 24)
        setBackgroundColor(Color.rgb(15, 15, 25))
    }

    val title = TextView(this).apply {
        text = "NEXSKIN"
        textSize = 34f
        setTextColor(Color.WHITE)
        gravity = Gravity.CENTER
    }

    val subtitle = TextView(this).apply {
        text = "MOBILE SKIN LIBRARY"
        textSize = 13f
        setTextColor(Color.LTGRAY)
        gravity = Gravity.CENTER
    }

    layout.addView(title)
    layout.addView(subtitle)

    setContentView(layout)
}

}
