package com.example.myapplicationchatbot

import android.content.Intent
import android.os.Bundle
import android.view.Gravity
import android.widget.GridLayout
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import com.example.myapplicationchatbot.ui.theme.ChatbotBottomSheet

data class MenuItem(
    val title: String,
    val iconRes: Int,
    val bgRes: Int
)

class MainActivity : AppCompatActivity() {

    private lateinit var btnChatbot: ImageButton

    private val menuItems = listOf(
        MenuItem("Jadwal", R.drawable.ic_jadwal, R.drawable.bg_menu_jadwal),
        MenuItem("Presensi", R.drawable.ic_presensi, R.drawable.bg_menu_presensi),
        MenuItem("Nilai", R.drawable.ic_nilai, R.drawable.bg_menu_nilai),
        MenuItem("Bahan & Tugas", R.drawable.ic_tugas, R.drawable.bg_menu_bahan),
        MenuItem("KRSS/KRS", R.drawable.ic_krss, R.drawable.bg_menu_krss),
        MenuItem("Wisuda", R.drawable.ic_wisuda, R.drawable.bg_menu_wisuda),
        MenuItem("Kegiatan", R.drawable.ic_kegiatan, R.drawable.bg_menu_kegiatan),
        MenuItem("Biaya Kuliah", R.drawable.ic_biaya, R.drawable.bg_menu_biaya),
        MenuItem("Kuesioner", R.drawable.ic_kuesioner, R.drawable.bg_menu_kuesioner)
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val menuGrid = findViewById<GridLayout>(R.id.menuGrid)

        for (item in menuItems) {
            val itemLayout = LinearLayout(this).apply {
                orientation = LinearLayout.VERTICAL
                layoutParams = GridLayout.LayoutParams().apply {
                    width = 0
                    columnSpec = GridLayout.spec(GridLayout.UNDEFINED, 1f)
                }
                setPadding(8, 8, 8, 8)
                gravity = Gravity.CENTER
            }

            val frame = LinearLayout(this).apply {
                background = ContextCompat.getDrawable(this@MainActivity, item.bgRes)
                layoutParams = LinearLayout.LayoutParams(160, 160)
                gravity = Gravity.CENTER
            }

            val icon = ImageView(this).apply {
                setImageResource(item.iconRes)
                layoutParams = LinearLayout.LayoutParams(120, 120)
            }

            frame.addView(icon)
            itemLayout.addView(frame)

            val label = TextView(this).apply {
                text = item.title
                textSize = 16f
                setPadding(0,12,0,0)
                setTextColor(ContextCompat.getColor(this@MainActivity, android.R.color.black))
                textAlignment = TextView.TEXT_ALIGNMENT_CENTER
            }

            itemLayout.addView(label)
            menuGrid.addView(itemLayout)
        }

        // Setup chatbot button
        btnChatbot = findViewById(R.id.btnChatbot)
        btnChatbot.setOnClickListener {
            val chatbotBottomSheet = ChatbotBottomSheet()
            chatbotBottomSheet.show(supportFragmentManager, chatbotBottomSheet.tag)
        }

        //Setup Profile
        val profileImageView = findViewById<ImageView>(R.id.profileImageView)
        profileImageView.setOnClickListener {
            val intent = Intent(this, ProfileActivity::class.java)
            startActivity(intent)
        }
    }
}
