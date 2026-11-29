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
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.unit.dp
import androidx.fragment.app.Fragment
import com.example.zd7_v3_vysotskiy.data.*
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class OrdersFragment : Fragment() {
    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        val dao = AppDatabase.get(requireContext()).dao()
        return ComposeView(requireContext()).apply {
            setContent {
                var orders by remember { mutableStateOf(emptyList<FurnitureOrder>()) }
                var clientId by remember { mutableStateOf("1") }
                var price by remember { mutableStateOf("10000") }
                LaunchedEffect(Unit) { dao.getOrders().collect { orders = it } }
                MaterialTheme {
                    Column(Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text("Заказы")
                        OutlinedTextField(clientId, { clientId = it }, label = { Text("ID клиента") })
                        OutlinedTextField(price, { price = it }, label = { Text("Стоимость до скидки") })
                        Button(onClick = {
                            val id = clientId.toIntOrNull() ?: 1
                            val base = price.toDoubleOrNull() ?: 0.0
                            val discount = 0
                            val finalPrice = base * (100 - discount) / 100.0
                            dao.insertOrder(FurnitureOrder(clientId = id, orderDate = SimpleDateFormat("dd.MM.yyyy", Locale.getDefault()).format(Date()), status = "Новый", totalPrice = finalPrice))
                        }) { Text("Создать заказ") }
                        orders.forEach { o ->
                            Text("Заказ №${o.id} | Клиент ${o.clientId} | ${o.orderDate} | ${o.status} | ${o.totalPrice} ₽")
                        }
                        OutlinedButton(onClick = { (activity as? MainActivity)?.openHome() }) { Text("На главную") }
                    }
                }
            }
        }
    }
}
