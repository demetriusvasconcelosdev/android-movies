package dev.study.androidmovies

import dev.study.androidmovies.data.*

import android.app.Activity
import android.os.Bundle
import android.widget.*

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
            val term = query.text.toString()
            val catalog = MovieCatalog(key.text.toString())
            results.removeAllViews()
            Thread {
                try {
                    val data = catalog.search(term)
                    runOnUiThread {
                        for (item in data) {
                            results.addView(Button(this).apply {
                                text = item.title
                                setOnClickListener {
                                    android.app.AlertDialog.Builder(this@MainActivity)
                                        .setTitle(item.title)
                                        .setMessage(item.overview+" • "+item.rating)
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
