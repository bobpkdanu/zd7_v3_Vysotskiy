package com.example.zd7_v3_vysotskiy

import android.os.Bundle
import android.util.Patterns
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.compose.foundation.layout.*
import androidx.compose.material.*
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.unit.dp
import androidx.fragment.app.Fragment

class AuthFragment : Fragment() {
    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        return ComposeView(requireContext()).apply {
            setContent {
                var email by remember { mutableStateOf("") }
                var login by remember { mutableStateOf("") }
                var password by remember { mutableStateOf("") }
                var role by remember { mutableStateOf("Работник") }
                var error by remember { mutableStateOf("") }

                MaterialTheme {
                    Column(Modifier.fillMaxSize().padding(22.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        Text("Мебельная фабрика")
                        Text("Вход в приложение")
                        OutlinedTextField(email, { email = it }, label = { Text("Email") }, modifier = Modifier.fillMaxWidth())
                        OutlinedTextField(login, { login = it }, label = { Text("Логин") }, modifier = Modifier.fillMaxWidth())
                        OutlinedTextField(password, { password = it }, label = { Text("Пароль") }, modifier = Modifier.fillMaxWidth())
                        Text("Режим работы")
                        listOf("Работник", "Клиент", "Поставщик").forEach {
                            Row {
                                RadioButton(selected = role == it, onClick = { role = it })
                                Text(it, modifier = Modifier.padding(top = 12.dp))
                            }
                        }
                        if (error.isNotBlank()) Text(error)
                        Button(onClick = {
                            error = when {
                                !Patterns.EMAIL_ADDRESS.matcher(email).matches() -> "Введите корректный email"
                                login.length < 3 -> "Логин должен содержать минимум 3 символа"
                                password.length < 6 -> "Пароль должен содержать минимум 6 символов"
                                else -> ""
                            }
                            if (error.isBlank()) {
                                requireContext().getSharedPreferences("user_settings", 0).edit()
                                    .putBoolean("logged_in", true)
                                    .putString("email", email)
                                    .putString("login", login)
                                    .putString("role", role)
                                    .apply()
                                (activity as? MainActivity)?.openHome()
                            }
                        }, modifier = Modifier.fillMaxWidth()) { Text("Войти") }
                        Text("Демонстрационная авторизация: проверяется формат данных, серверной проверки пароля нет.")
                    }
                }
            }
        }
    }
}
