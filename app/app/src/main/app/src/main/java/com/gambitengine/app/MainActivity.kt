
package com.gambitengine.app

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.*

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.setPadding(30, 40, 30, 30)
        layout.setBackgroundColor(Color.rgb(16, 23, 34))

        val title = TextView(this)
        title.text = "♟ GambitEngine"
        title.textSize = 30f
        title.setTextColor(Color.WHITE)
        title.gravity = Gravity.CENTER
        layout.addView(title)

        val subtitle = TextView(this)
        subtitle.text = "ADVANCED CHESS ENGINE"
        subtitle.textSize = 13f
        subtitle.setTextColor(Color.LTGRAY)
        subtitle.gravity = Gravity.CENTER
        layout.addView(subtitle)

        val eloText = TextView(this)
        eloText.text = "AI STRENGTH: 1800 ELO"
        eloText.textSize = 20f
        eloText.setTextColor(Color.WHITE)
        eloText.setPadding(0, 40, 0, 10)
        layout.addView(eloText)

        val slider = SeekBar(this)
        slider.max = 1500
        slider.progress = 800
        layout.addView(slider)

        slider.setOnSeekBarChangeListener(
            object : SeekBar.OnSeekBarChangeListener {
                override fun onProgressChanged(
                    seekBar: SeekBar?,
                    progress: Int,
                    fromUser: Boolean
                ) {
                    val elo = 1000 + (progress / 50) * 50
                    eloText.text = "AI STRENGTH: $elo ELO"
                }

                override fun onStartTrackingTouch(seekBar: SeekBar?) {}
                override fun onStopTrackingTouch(seekBar: SeekBar?) {}
            }
        )

        val info = TextView(this)
        info.text = """
            GAMBIT ENGINE

            • Adjustable Elo 1000-2500
            • Advanced chess engine
            • Stockfish integration: planned
            • Floating analysis: planned
            • Screen recognition: planned
        """.trimIndent()

        info.textSize = 16f
        info.setTextColor(Color.WHITE)
        info.setPadding(10, 40, 10, 10)
        layout.addView(info)

        setContentView(layout)
    }
}
