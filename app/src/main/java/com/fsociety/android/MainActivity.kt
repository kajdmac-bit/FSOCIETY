package com.fsociety.android

import android.app.Activity
import android.content.ActivityNotFoundException
import android.content.Intent
import android.graphics.Color
import android.net.Uri
import android.os.Bundle
import android.view.Gravity
import android.view.ViewGroup
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast

class MainActivity : Activity() {

    private val destination =
        "https://www.youtube.com/watch?v=ZPItqZPiSp4"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        showHome()

        // Abre o link uma vez quando a pessoa inicia o aplicativo.
        // O Android apresenta o navegador compatível escolhido pelo usuário.
        if (savedInstanceState == null) {
            openDestination()
        }
    }

    private fun showHome() {
        val background = Color.rgb(10, 14, 12)
        val green = Color.rgb(0, 230, 118)
        val white = Color.WHITE
        val muted = Color.rgb(160, 180, 168)

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(28, 32, 28, 32)
            setBackgroundColor(background)
        }

        val title = TextView(this).apply {
            text = "FSOCIETY"
            textSize = 32f
            setTextColor(green)
            gravity = Gravity.CENTER
        }
        val subtitle = TextView(this).apply {
            text = "ANDROID LAUNCHER"
            textSize = 13f
            setTextColor(muted)
            gravity = Gravity.CENTER
            setPadding(0, 8, 0, 28)
        }
        val status = TextView(this).apply {
            text = "AUTOMAÇÃO PRONTA"
            textSize = 15f
            setTextColor(white)
            gravity = Gravity.CENTER
            setPadding(0, 0, 0, 24)
        }
        val button = Button(this).apply {
            text = "ABRIR LINK NOVAMENTE"
            setTextColor(Color.BLACK)
            setBackgroundColor(green)
            textSize = 14f
            setOnClickListener { openDestination() }
        }
        val note = TextView(this).apply {
            text = "O FSOCIETY abre o vídeo no navegador padrão.\nVocê pode voltar aqui e abrir novamente quando quiser."
            textSize = 12f
            setTextColor(muted)
            gravity = Gravity.CENTER
            setPadding(0, 24, 0, 0)
        }

        root.addView(title, matchWrap())
        root.addView(subtitle, matchWrap())
        root.addView(status, matchWrap())
        root.addView(button, LinearLayout.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT,
            ViewGroup.LayoutParams.WRAP_CONTENT
        ))
        root.addView(note, matchWrap())
        setContentView(root)
    }

    private fun matchWrap() = LinearLayout.LayoutParams(
        ViewGroup.LayoutParams.MATCH_PARENT,
        ViewGroup.LayoutParams.WRAP_CONTENT
    )

    private fun openDestination() {
        val intent = Intent(Intent.ACTION_VIEW, Uri.parse(destination)).apply {
            addCategory(Intent.CATEGORY_BROWSABLE)
        }
        try {
            startActivity(intent)
        } catch (_: ActivityNotFoundException) {
            Toast.makeText(
                this,
                "Nenhum navegador compatível foi encontrado.",
                Toast.LENGTH_LONG
            ).show()
        }
    }
}
