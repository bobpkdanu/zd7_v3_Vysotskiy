package com.example.zd7_v3_vysotskiy.data

import android.content.Context

object DatabaseSeeder {
    fun seed(context: Context) {
        val dao = AppDatabase.get(context).dao()
        if (context.getSharedPreferences("seed", Context.MODE_PRIVATE)
                .getBoolean("done", false)) return

        dao.insertFurnitureType(FurnitureType(name = "Диваны"))
        dao.insertFurnitureType(FurnitureType(name = "Столы"))
        dao.insertFurnitureType(FurnitureType(name = "Шкафы"))
        dao.insertFurnitureType(FurnitureType(name = "Стулья"))

        dao.insertPartType(PartType(name = "Болты"))
        dao.insertPartType(PartType(name = "Гайки"))
        dao.insertPartType(PartType(name = "Шайбы"))
        dao.insertPartType(PartType(name = "Винты"))

        dao.insertSupplier(Supplier(name = "МебельКомплект", email = "parts@example.com", phone = "+7 900 000-00-01"))
        dao.insertSupplier(Supplier(name = "МеталлСнаб", email = "metal@example.com", phone = "+7 900 000-00-02"))

        dao.insertClient(Client(name = "Иван Иванов", email = "ivan@example.com", discount = 5))
        dao.insertClient(Client(name = "Анна Смирнова", email = "anna@example.com", discount = 10))

        dao.insertPart(Part(typeId = 1, name = "Болт М8", weight = 0.02, metal = "Сталь", diameter = 8.0))
        dao.insertPart(Part(typeId = 2, name = "Гайка М8", weight = 0.01, metal = "Сталь", diameter = 8.0))

        context.getSharedPreferences("seed", Context.MODE_PRIVATE)
            .edit().putBoolean("done", true).apply()
    }
}
