package com.example.zd7_v3_vysotskiy

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.*
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.fragment.app.Fragment
import com.example.zd7_v3_vysotskiy.api.ApiFurniture
import com.example.zd7_v3_vysotskiy.api.FurnitureApi
import com.example.zd7_v3_vysotskiy.data.DatabaseSeeder
import com.example.zd7_v3_vysotskiy.ui.FurniturePhoto

class HomeFragment : Fragment() {
    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        DatabaseSeeder.seed(requireContext())
        return ComposeView(requireContext()).apply {
            setContent {
                var query by remember { mutableStateOf("") }
                var products by remember { mutableStateOf<List<ApiFurniture>>(emptyList()) }
                var error by remember { mutableStateOf("") }
                val role = requireContext().getSharedPreferences("user_settings", 0).getString("role", "Работник") ?: "Работник"

                LaunchedEffect(Unit) {
                    FurnitureApi.load(requireContext(), { products = it }, { error = it })
                }

                MaterialTheme {
                    Column(Modifier.fillMaxSize().padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text("Мебельная фабрика")
                        Text("Режим: $role")
                        OutlinedTextField(query, { query = it }, label = { Text("Поиск по типу мебели") }, modifier = Modifier.fillMaxWidth())
                        Text("Категории мебели")

                        AndroidView(
                            factory = { context ->
                                FurnitureCarouselView(context) { selectedCategory ->
                                    query = selectedCategory
                                }
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(160.dp)
                        )
                        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            Button(onClick = { (activity as? MainActivity)?.open(FurnitureFragment()) }) { Text("Мебель") }
                            Button(onClick = { (activity as? MainActivity)?.open(PartsFragment()) }) { Text("Детали") }
                            Button(onClick = { (activity as? MainActivity)?.open(SuppliersFragment()) }) { Text("Поставщики") }
                        }
                        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            Button(onClick = { (activity as? MainActivity)?.open(ClientsFragment()) }) { Text("Клиенты") }
                            Button(onClick = { (activity as? MainActivity)?.open(OrdersFragment()) }) { Text("Заказы") }
                            OutlinedButton(onClick = { (activity as? MainActivity)?.logout() }) { Text("Выход") }
                        }
                        if (error.isNotBlank()) Text("API: $error")
                        Text("Каталог из API")
                        LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            items(products.filter { it.title.contains(query, true) || query.isBlank() }) { item ->
                                Card(modifier = Modifier.fillMaxWidth()) {
                                    Row(Modifier.padding(8.dp)) {
                                        FurniturePhoto(item.image, Modifier.size(92.dp))
                                        Column(Modifier.padding(start = 10.dp)) {
                                            Text(item.title)
                                            Text(item.description, maxLines = 2)
                                            Text("${item.price} $")
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

}

