package com.example.myapplicationchatbot.ui.theme

import android.os.Bundle
import android.view.Gravity
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import android.widget.ImageButton
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import androidx.core.content.ContextCompat
import com.example.myapplicationchatbot.R
import com.example.myapplicationchatbot.data.ChatDatabase.qaPairs
import com.google.android.material.bottomsheet.BottomSheetDialogFragment
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class ChatbotBottomSheet : BottomSheetDialogFragment() {

    private lateinit var chatContainer: LinearLayout
    private lateinit var etMessage: EditText
    private lateinit var btnSend: ImageButton
    private lateinit var scrollView: ScrollView

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.chatbot_bottomsheet, container, false)

        chatContainer = view.findViewById(R.id.chatContainer)
        etMessage = view.findViewById(R.id.etMessage)
        btnSend = view.findViewById(R.id.btnSend)
        scrollView = view.findViewById(R.id.chatScroll)

        btnSend.setOnClickListener {
            val message = etMessage.text.toString().trim()
            if (message.isNotEmpty()) {
                addMessageToChat(message, isUser = true)
                etMessage.text.clear()
                getBotReply(message)
            }
        }

        return view
    }

    private fun addMessageToChat(message: String, isUser: Boolean) {
        val context = requireContext()

        val textView = TextView(context).apply {
            text = message
            textSize = 14f
            maxWidth = 600
            setTextColor(
                ContextCompat.getColor(
                    context,
                    if (isUser) android.R.color.white else android.R.color.black
                )
            )
        }

        val timeStamp = TextView(context).apply {
            text = SimpleDateFormat("HH:mm", Locale.getDefault()).format(Date())
            textSize = 10f
            setPadding(4, 4, 0, 0)
            setTextColor(ContextCompat.getColor(context, android.R.color.darker_gray))
            gravity = Gravity.END
        }

        val bubbleLayout = LinearLayout(context).apply {
            orientation = LinearLayout.VERTICAL
            background = ContextCompat.getDrawable(
                context,
                if (isUser) R.drawable.bubble_user else R.drawable.bubble_bot
            )
            elevation = 6f
            setPadding(24, 16, 24, 12)
            layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.WRAP_CONTENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            ).apply {
                gravity = if (isUser) Gravity.END else Gravity.START
                setMargins(16, 8, 16, 8)
            }
            alpha = 0f
        }

        bubbleLayout.addView(textView)
        bubbleLayout.addView(timeStamp)
        chatContainer.addView(bubbleLayout)

        bubbleLayout.animate()
            .alpha(1f)
            .setDuration(300)
            .start()

        scrollView.post {
            scrollView.fullScroll(View.FOCUS_DOWN)
        }
    }

    private fun normalize(text: String): String {
        return text
            .lowercase()
            .replace(Regex("[^a-z0-9\\s]"), "") // Hapus simbol
            .replace(Regex("\\b(apa|kapan|dimana|bagaimana|saya|kuliah|jam|hari)\\b"), "") // Buang kata umum
            .replace(Regex("\\s+"), " ") // Hapus spasi berlebih
            .trim()
    }

    private fun getBotReply(userMessage: String) {
        addMessageToChat("Bot sedang mengetik...", isUser = false)

        scrollView.postDelayed({
            // Hapus indikator mengetik
            chatContainer.removeViewAt(chatContainer.childCount - 1)

            val normalizedUserMsg = normalize(userMessage)

            val matchedEntry = qaPairs.find { (question, _) ->
                val normalizedQuestion = normalize(question.joinToString(" "))
                normalizedUserMsg.contains(normalizedQuestion)
            }


            val reply = matchedEntry?.  second ?: "Maaf, saya belum bisa menjawab pertanyaan itu. Silakan hubungi admin."
            addMessageToChat(reply, isUser = false)
        }, 800)
    }


}
