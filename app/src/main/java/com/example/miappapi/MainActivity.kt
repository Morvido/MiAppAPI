package com.example.miappapi

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.miappapi.model.Post
import com.example.miappapi.RetrofitClient
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class MainActivity : AppCompatActivity() {
    private lateinit var tvResult: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main) // Línea 14 donde falla

        val btnFetch: Button = findViewById(R.id.btnFetch)
        tvResult = findViewById(R.id.tvResult)

        btnFetch.setOnClickListener {
            fetchPosts()
        }
    }

    private fun fetchPosts() {
        RetrofitClient.apiService.getPosts().enqueue(object : Callback<List<Post>> {
            override fun onResponse(call: Call<List<Post>>, response: Response<List<Post>>) {
                if (response.isSuccessful) {
                    val posts = response.body()
                    val result = posts?.joinToString("\n\n") { "ID: ${it.id}\nTítulo: ${it.title}\nCuerpo: ${it.body}" } ?: "No data"
                    tvResult.text = result
                } else {
                    tvResult.text = "Error: ${response.code()}"
                }
            }

            override fun onFailure(call: Call<List<Post>>, t: Throwable) {
                tvResult.text = "Fallo: ${t.message}"
            }
        })
    }
}