package com.example.zd7_v3_vysotskiy

import android.os.Bundle
import android.view.*
import androidx.compose.foundation.layout.*
import androidx.compose.material.*
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.unit.dp
import androidx.fragment.app.Fragment
import com.example.zd7_v3_vysotskiy.data.*

class PartsFragment : Fragment() {
    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        val dao = AppDatabase.get(requireContext()).dao()
        return ComposeView(requireContext()).apply {
            setContent {
                var parts by remember { mutableStateOf(emptyList<Part>()) }
                var name by remember { mutableStateOf("") }
                var metal by remember { mutableStateOf("Сталь") }
                var weight by remember { mutableStateOf("0.01") }
                var diameter by remember { mutableStateOf("8") }
                LaunchedEffect(Unit) { dao.getParts().collect { parts = it } }
                MaterialTheme {
                    Column(Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text("Детали производства")
                        OutlinedTextField(name, { name = it }, label = { Text("Название детали") })
                        OutlinedTextField(weight, { weight = it }, label = { Text("Вес") })
                        OutlinedTextField(metal, { metal = it }, label = { Text("Металл") })
                        OutlinedTextField(diameter, { diameter = it }, label = { Text("Диаметр") })
                        Button(onClick = {
                            if (name.isNotBlank()) {
                                dao.insertPart(Part(typeId = 1, name = name, weight = weight.toDoubleOrNull() ?: 0.0, metal = metal, diameter = diameter.toDoubleOrNull() ?: 0.0))
                                name = ""
                            }
                        }) { Text("Добавить деталь") }
                        parts.forEach { part ->
                            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                                Text("${part.name}: ${part.weight} кг, ${part.metal}, Ø${part.diameter}")
                                TextButton(onClick = { dao.deletePart(part.id) }) { Text("Удалить") }
                            }
                        }
                        OutlinedButton(onClick = { (activity as? MainActivity)?.openHome() }) { Text("На главную") }
                    }
                }
            }
        }
    }
}
