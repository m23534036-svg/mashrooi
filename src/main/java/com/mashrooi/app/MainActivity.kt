// تحديث ملف التطبيق
package com.mashrooi.app

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        window.statusBarColor = Color.rgb(20, 32, 55)
        window.navigationBarColor = Color.rgb(20, 32, 55)

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.TOP
            layoutDirection = LinearLayout.RTL
            setPadding(20, 30, 20, 20)
            setBackgroundColor(Color.rgb(245, 247, 251))
        }

        val title = TextView(this).apply {
            text = "مشروعي"
            textSize = 30f
            setTextColor(Color.rgb(25, 45, 80))
            gravity = Gravity.RIGHT
            setPadding(0, 15, 0, 8)
        }
        root.addView(title)

        val subtitle = TextView(this).apply {
            text = "إدارة أعمالك ومشاريعك بسهولة"
            textSize = 16f
            setTextColor(Color.DKGRAY)
            gravity = Gravity.RIGHT
        }
        root.addView(subtitle)

        val sections = listOf(
            "📁  إدارة المشاريع",
            "📋  إدارة المهام",
            "👥  إدارة الموظفين",
            "🕒  الحضور والانصراف",
            "💰  الإدارة المالية",
            "⚙️  الإعدادات"
        )

        sections.forEach { section ->
            val item = TextView(this).apply {
                text = section
                textSize = 19f
                setTextColor(Color.rgb(30, 50, 80))
                gravity = Gravity.RIGHT or Gravity.CENTER_VERTICAL
                setPadding(20, 25, 20, 25)
                setBackgroundColor(Color.WHITE)
                elevation = 3f
            }

            val params = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            )
            params.setMargins(0, 12, 0, 4)
            root.addView(item, params)
        }

        setContentView(root)
    }
}
