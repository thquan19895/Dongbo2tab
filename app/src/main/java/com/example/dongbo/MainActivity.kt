package com.example.dongbo

import android.app.Activity
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.LinearLayout
import android.widget.Switch
import android.widget.TextView

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val master = findViewById<MirrorLayout>(R.id.master)
        val follower = findViewById<View>(R.id.follower)
        master.target = follower

        findViewById<Switch>(R.id.syncSwitch).setOnCheckedChangeListener { _, checked ->
            master.syncEnabled = checked
        }

        setupPanel(master, "Bản 1 (chính)")
        setupPanel(follower, "Bản 2 (phụ)")
    }

    /** Mỗi ô có dữ liệu riêng, giống 2 bản sao độc lập. */
    private fun setupPanel(root: View, name: String) {
        root.findViewById<TextView>(R.id.title).text = name

        var count = 0
        val tapButton = root.findViewById<Button>(R.id.tapButton)
        tapButton.setOnClickListener {
            count++
            tapButton.text = "Đã chạm: $count"
        }

        val pad = root.findViewById<DrawPadView>(R.id.drawPad)
        root.findViewById<Button>(R.id.clearButton).setOnClickListener { pad.clear() }

        val list = root.findViewById<LinearLayout>(R.id.list)
        for (i in 1..20) {
            list.addView(TextView(this).apply {
                text = "Dòng $i"
                textSize = 16f
                setPadding(24, 12, 24, 12)
            })
        }
    }
}
