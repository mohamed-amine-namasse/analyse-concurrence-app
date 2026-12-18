package com.app.concurrence.dev

import android.graphics.Color
import android.os.Bundle
import android.view.View
import android.webkit.WebView
import androidx.activity.SystemBarStyle
import androidx.activity.enableEdgeToEdge
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : TauriActivity() {
  override fun onCreate(savedInstanceState: Bundle?) {
    val barColor = Color.parseColor("#142030")
    enableEdgeToEdge(
      statusBarStyle = SystemBarStyle.dark(barColor),
      navigationBarStyle = SystemBarStyle.dark(barColor)
    )
    super.onCreate(savedInstanceState)

    window.decorView.setBackgroundColor(barColor)

    val content = findViewById<View>(android.R.id.content)
    content.setBackgroundColor(barColor)
    ViewCompat.setOnApplyWindowInsetsListener(content) { view, windowInsets ->
      val insets = windowInsets.getInsets(
        WindowInsetsCompat.Type.systemBars() or
          WindowInsetsCompat.Type.displayCutout() or
          WindowInsetsCompat.Type.ime()
      )
      view.setPadding(insets.left, insets.top, insets.right, insets.bottom)
      WindowInsetsCompat.CONSUMED
    }
    ViewCompat.requestApplyInsets(content)
  }

  override fun onWebViewCreate(webView: WebView) {
    super.onWebViewCreate(webView)
    findViewById<View>(android.R.id.content)?.let { ViewCompat.requestApplyInsets(it) }
  }
}
