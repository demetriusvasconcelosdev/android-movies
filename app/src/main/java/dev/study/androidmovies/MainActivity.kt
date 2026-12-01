package dev.study.androidmovies

import android.app.Activity
import android.os.Bundle
import android.widget.*
import android.graphics.BitmapFactory
import org.json.JSONArray
import org.json.JSONObject
import java.net.URL
import java.net.URLEncoder

class MainActivity : Activity() {
    private lateinit var page: LinearLayout
    private fun label(title: String) = TextView(this).apply {
        text = title
        textSize = 22f
        setTextColor(0xff163949.toInt())
        setPadding(0, 24, 0, 24)
        page.addView(this)
    }
    private fun field(name: String) = EditText(this).apply { hint = name; page.addView(this) }
    private fun action(title: String, task: () -> Unit) {
        page.addView(Button(this).apply { text = title; setOnClickListener { task() } })
    }

    override fun onCreate(state: Bundle?) {
        super.onCreate(state)
        page = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(48, 96, 48, 96)
        }
        setContentView(ScrollView(this).apply { addView(page) })
        label("Cine busca")

        val key = field("Token de leitura TMDB")
        key.inputType = 129
        val query = field("Título")
        val results = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL }
        action("Pesquisar") {
            val term = URLEncoder.encode(query.text.toString(), "UTF-8")
            val token = key.text.toString()
            val path = if (term.isEmpty()) "movie/popular?language=pt-BR" else "search/movie?language=pt-BR&query=$term"
            results.removeAllViews()
            Thread {
                try {
                    val conn = URL("https://api.themoviedb.org/3/$path").openConnection()
                    conn.setRequestProperty("Authorization", "Bearer $token")
                    conn.connectTimeout = 8000
                    conn.readTimeout = 8000
                    val data = JSONObject(conn.getInputStream().bufferedReader().use { it.readText() }).getJSONArray("results")
                    runOnUiThread {
                        for (i in 0 until data.length()) {
                            val item = data.getJSONObject(i)
                            results.addView(Button(this).apply {
                                text = item.getString("title")
                                setOnClickListener {
                                    android.app.AlertDialog.Builder(this@MainActivity)
                                        .setTitle(item.getString("title"))
                                        .setMessage(item.optString("overview")+" • "+item.optDouble("vote_average"))
                                        .setPositiveButton("Fechar", null).show()
                                }
                            })
                        }
                    }
                } catch (e: Exception) {
                    runOnUiThread { query.error = "Confira a conexão e o token" }
                }
            }.start()
        }
        page.addView(results)
        label("Dados de TMDB. Aplicativo independente.")
    }
}
