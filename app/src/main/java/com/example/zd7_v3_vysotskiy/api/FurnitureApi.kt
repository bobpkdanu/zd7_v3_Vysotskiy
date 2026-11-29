package com.example.zd7_v3_vysotskiy.api

import android.content.Context
import com.android.volley.Request
import com.android.volley.toolbox.JsonObjectRequest
import com.android.volley.toolbox.Volley

data class ApiFurniture(
    val id: Int,
    val title: String,
    val description: String,
    val price: Double,
    val image: String
)

object FurnitureApi {
    fun load(context: Context, onResult: (List<ApiFurniture>) -> Unit, onError: (String) -> Unit) {
        val url = "https://dummyjson.com/products/category/furniture"
        val request = JsonObjectRequest(
            Request.Method.GET, url, null,
            { response ->
                val result = mutableListOf<ApiFurniture>()
                val array = response.optJSONArray("products")
                if (array != null) {
                    for (i in 0 until array.length()) {
                        val item = array.getJSONObject(i)
                        result.add(
                            ApiFurniture(
                                id = item.optInt("id"),
                                title = item.optString("title"),
                                description = item.optString("description"),
                                price = item.optDouble("price"),
                                image = item.optString("thumbnail")
                            )
                        )
                    }
                }
                onResult(result)
            },
            { error -> onError(error.message ?: "Не удалось загрузить данные") }
        )
        Volley.newRequestQueue(context.applicationContext).add(request)
    }
}
