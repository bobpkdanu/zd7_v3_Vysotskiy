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
import androidx.lifecycle.lifecycleScope
import com.example.zd7_v3_vysotskiy.data.*
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

class FurnitureFragment : Fragment() {
    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        val dao = AppDatabase.get(requireContext()).dao()
        return ComposeView(requireContext()).apply {
            setContent {
                var types by remember { mutableStateOf(emptyList<FurnitureType>()) }
                var name by remember { mutableStateOf("") }
                var image by remember { mutableStateOf("") }
                var selected by remember { mutableIntStateOf(0) }
                LaunchedEffect(Unit) { dao.getFurnitureTypes().collectLatest { types = it } }
                MaterialTheme {
                    Column(Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text("Типы мебели")
                        OutlinedTextField(name, { name = it }, label = { Text("Название типа") }, modifier = Modifier.fillMaxWidth())
                        OutlinedTextField(image, { image = it }, label = { Text("URL фотографии (необязательно)") }, modifier = Modifier.fillMaxWidth())
                        Button(onClick = {
                            if (name.isNotBlank()) {
                                dao.insertFurnitureType(FurnitureType(name = name, imageUrl = image))
                                name = ""; image = ""
                            }
                        }) { Text("Добавить тип") }
                        Text("Существующие типы")
                        types.forEach { type ->
                            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                                Text(type.name)
                                Row {
                                    TextButton(onClick = { selected = type.id; name = type.name; image = type.imageUrl }) { Text("Изменить") }
                                    TextButton(onClick = { dao.deleteFurnitureType(type.id) }) { Text("Удалить") }
                                }
                            }
                        }
                        if (selected != 0) Button(onClick = {
                            dao.updateFurnitureType(FurnitureType(selected, name, image))
                            selected = 0; name = ""; image = ""
                        }) { Text("Сохранить изменения") }
                        OutlinedButton(onClick = { (activity as? MainActivity)?.openHome() }) { Text("На главную") }
                    }
                }
            }
        }
    }
}
