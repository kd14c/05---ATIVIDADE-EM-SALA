package com.example.desafiodesenvolvimentomobile.view

import android.os.Bundle
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import com.example.desafiodesenvolvimentomobile.R

class WebViewActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_webview)

        val webView = findViewById<WebView>(R.id.webView)
        val btnVoltar = findViewById<Button>(R.id.btnVoltar)

        val url = intent.getStringExtra("url")

        webView.webViewClient = WebViewClient()

        webView.settings.javaScriptEnabled = true
        webView.settings.domStorageEnabled = true

        webView.loadUrl(url!!)

        btnVoltar.setOnClickListener {
            finish()
        }
    }
}