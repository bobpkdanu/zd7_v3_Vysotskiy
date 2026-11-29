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

class ClientsFragment : Fragment() {
    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        val dao = AppDatabase.get(requireContext()).dao()
        return ComposeView(requireContext()).apply {
            setContent {
                var list by remember { mutableStateOf(emptyList<Client>()) }
                var name by remember { mutableStateOf("") }
                var email by remember { mutableStateOf("") }
                var discount by remember { mutableStateOf("5") }
                var editId by remember { mutableIntStateOf(0) }
                LaunchedEffect(Unit) { dao.getClients().collect { list = it } }
                MaterialTheme {
                    Column(Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text("Клиенты и скидки")
                        OutlinedTextField(name, { name = it }, label = { Text("ФИО") })
                        OutlinedTextField(email, { email = it }, label = { Text("Email") })
                        OutlinedTextField(discount, { discount = it }, label = { Text("Скидка (%)") })
                        Button(onClick = {
                            val d = (discount.toIntOrNull() ?: 0).coerceIn(0, 100)
                            if (name.isNotBlank() && email.isNotBlank()) {
                                if (editId == 0) dao.insertClient(Client(name = name, email = email, discount = d))
                                else dao.updateClient(Client(editId, name, email, d))
                                name = ""; email = ""; discount = "5"; editId = 0
                            }
                        }) { Text(if (editId == 0) "Добавить клиента" else "Сохранить") }
                        list.forEach { c ->
                            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                                Column { Text(c.name); Text(c.email); Text("Скидка: ${c.discount}%") }
                                Row {
                                    TextButton(onClick = { editId = c.id; name = c.name; email = c.email; discount = c.discount.toString() }) { Text("Изм.") }
                                    TextButton(onClick = { dao.deleteClient(c.id) }) { Text("Удалить") }
                                }
                            }
                        }
                        OutlinedButton(onClick = { (activity as? MainActivity)?.openHome() }) { Text("На главную") }
                    }
                }
            }
        }
    }
}
