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

class SuppliersFragment : Fragment() {
    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        val dao = AppDatabase.get(requireContext()).dao()
        return ComposeView(requireContext()).apply {
            setContent {
                var list by remember { mutableStateOf(emptyList<Supplier>()) }
                var name by remember { mutableStateOf("") }
                var email by remember { mutableStateOf("") }
                var phone by remember { mutableStateOf("") }
                var editId by remember { mutableIntStateOf(0) }
                LaunchedEffect(Unit) { dao.getSuppliers().collect { list = it } }
                MaterialTheme {
                    Column(Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text("Поставщики")
                        OutlinedTextField(name, { name = it }, label = { Text("Название") })
                        OutlinedTextField(email, { email = it }, label = { Text("Email") })
                        OutlinedTextField(phone, { phone = it }, label = { Text("Телефон") })
                        Button(onClick = {
                            if (name.isNotBlank() && email.isNotBlank()) {
                                if (editId == 0) dao.insertSupplier(Supplier(name = name, email = email, phone = phone))
                                else dao.updateSupplier(Supplier(editId, name, email, phone))
                                name = ""; email = ""; phone = ""; editId = 0
                            }
                        }) { Text(if (editId == 0) "Добавить" else "Сохранить") }
                        list.forEach { s ->
                            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                                Column { Text(s.name); Text(s.email); Text(s.phone) }
                                Row {
                                    TextButton(onClick = { editId = s.id; name = s.name; email = s.email; phone = s.phone }) { Text("Изм.") }
                                    TextButton(onClick = { dao.deleteSupplier(s.id) }) { Text("Удалить") }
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
