package com.example.zd7_v3_vysotskiy

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.widget.FrameLayout
import android.widget.TextView
import androidx.constraintlayout.helper.widget.Carousel

class FurnitureCarouselView(
    context: Context,
    private val onCategorySelected: (String) -> Unit
) : FrameLayout(context) {

    private val categories = listOf(
        "диван",
        "стол",
        "шкаф",
        "стул",
        "кровать"
    )

    private val titles = listOf(
        "Диваны",
        "Столы",
        "Шкафы",
        "Стулья",
        "Кровати"
    )

    init {
        LayoutInflater.from(context)
            .inflate(R.layout.view_furniture_carousel, this, true)

        val carousel = findViewById<Carousel>(
            R.id.furnitureCarousel
        )

        carousel.setAdapter(object : Carousel.Adapter {

            override fun count(): Int {
                return categories.size
            }

            override fun populate(view: View, index: Int) {
                if (index in titles.indices) {
                    (view as TextView).text = titles[index]

                    view.setOnClickListener {
                        onCategorySelected(categories[index])
                    }
                }
            }

            override fun onNewItem(index: Int) {
            }
        })

    }
}