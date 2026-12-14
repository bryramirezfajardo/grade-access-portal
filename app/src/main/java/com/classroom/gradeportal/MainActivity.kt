package com.classroom.gradeportal

import android.annotation.SuppressLint
import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.webkit.WebResourceRequest
import android.webkit.WebView
import android.webkit.WebViewClient

// Dito nilo-load ang website ng Grade Portal (GitHub Pages).
const val START_URL = "https://bryramirezfajardo.github.io/grade-access-portal/"

class MainActivity : Activity() {
    private lateinit var web: WebView

    @SuppressLint("SetJavaScriptEnabled")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        web = WebView(this)
        setContentView(web)
        web.settings.javaScriptEnabled = true
        web.settings.domStorageEnabled = true
        web.settings.allowFileAccess = false
        web.settings.allowContentAccess = false
        web.webViewClient = object : WebViewClient() {
            override fun shouldOverrideUrlLoading(view: WebView, request: WebResourceRequest): Boolean {
                val u = request.url
                if (u.host == "bryramirezfajardo.github.io" || u.host == "script.google.com" || u.host == "script.googleusercontent.com") return false
                try { startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(u.toString()))) } catch (_: Exception) {}
                return true
            }
        }
        // Palaging kunin ang pinakabagong bersyon ng website tuwing bubuksan ang app
        if (savedInstanceState == null) {
            web.clearCache(true)
            web.loadUrl(START_URL)
        } else {
            web.restoreState(savedInstanceState)
        }
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        web.saveState(outState)
    }

    @Suppress("DEPRECATION")
    override fun onBackPressed() {
        if (web.canGoBack()) web.goBack() else super.onBackPressed()
    }
}
