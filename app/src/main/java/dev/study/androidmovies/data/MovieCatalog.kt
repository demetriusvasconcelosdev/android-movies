package dev.study.androidmovies.data

import java.net.URI
import java.net.URLEncoder
import org.json.JSONObject
import dev.study.androidmovies.domain.Movie

class MovieCatalog(private val token: String) {
    fun search(input: String): List<Movie> {
        val term = URLEncoder.encode(input, "UTF-8")
        val path = if (term.isEmpty()) "movie/popular?language=pt-BR" else "search/movie?language=pt-BR&query=$term"
        val connection = URI("https://api.themoviedb.org/3/$path").toURL().openConnection()
        connection.setRequestProperty("Authorization", "Bearer $token")
        connection.connectTimeout = 8000
        connection.readTimeout = 8000
        val data = JSONObject(connection.getInputStream().bufferedReader().use { it.readText() }).getJSONArray("results")
        return List(data.length()) { i ->
            val item = data.getJSONObject(i)
            Movie(item.getString("title"), item.optString("overview"), item.optDouble("vote_average"))
        }
    }
}
