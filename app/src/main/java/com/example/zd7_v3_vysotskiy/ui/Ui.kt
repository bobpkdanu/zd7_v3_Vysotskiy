package com.example.zd7_v3_vysotskiy.ui

import android.widget.ImageView
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.*
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import com.squareup.picasso.Picasso

@Composable
fun Page(title: String, content: @Composable ColumnScope.() -> Unit) {
    MaterialTheme {
        Column(
            modifier = Modifier.fillMaxSize().padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Text(title)
            content()
        }
    }
}

@Composable
fun TextFieldSimple(label: String, value: String, onChange: (String) -> Unit) {
    OutlinedTextField(value = value, onValueChange = onChange, label = { Text(label) }, modifier = Modifier.fillMaxWidth())
}

@Composable
fun FurniturePhoto(url: String, modifier: Modifier = Modifier) {
    AndroidView(
        factory = { context -> ImageView(context).apply { scaleType = ImageView.ScaleType.CENTER_CROP } },
        update = { view ->
            if (url.isNotBlank()) Picasso.get().load(url).fit().centerCrop().into(view)
        },
        modifier = modifier
    )
}

@Composable
fun <T> SimpleList(items: List<T>, line: @Composable (T) -> Unit) {
    LazyColumn(verticalArrangement = Arrangement.spacedBy(6.dp)) {
        items(items) { item -> Card(modifier = Modifier.fillMaxWidth()) {
            Box(Modifier.padding(10.dp)) { line(item) }
        } }
    }
}
