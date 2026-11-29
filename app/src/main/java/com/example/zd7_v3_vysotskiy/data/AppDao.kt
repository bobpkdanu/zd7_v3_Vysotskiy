package com.example.zd7_v3_vysotskiy.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface AppDao {
    @Query("SELECT * FROM FurnitureType ORDER BY name")
    fun getFurnitureTypes(): Flow<List<FurnitureType>>

    @Insert
    fun insertFurnitureType(item: FurnitureType)

    @Update
    fun updateFurnitureType(item: FurnitureType)

    @Query("DELETE FROM FurnitureType WHERE id = :id")
    fun deleteFurnitureType(id: Int)

    @Query("SELECT * FROM FurnitureItem ORDER BY name")
    fun getFurniture(): Flow<List<FurnitureItem>>

    @Insert
    fun insertFurniture(item: FurnitureItem)

    @Query("SELECT * FROM PartType ORDER BY name")
    fun getPartTypes(): Flow<List<PartType>>

    @Insert
    fun insertPartType(item: PartType)

    @Query("SELECT * FROM Part ORDER BY name")
    fun getParts(): Flow<List<Part>>

    @Insert
    fun insertPart(item: Part)

    @Query("DELETE FROM Part WHERE id = :id")
    fun deletePart(id: Int)

    @Query("SELECT * FROM Supplier ORDER BY name")
    fun getSuppliers(): Flow<List<Supplier>>

    @Insert
    fun insertSupplier(item: Supplier)

    @Update
    fun updateSupplier(item: Supplier)

    @Query("DELETE FROM Supplier WHERE id = :id")
    fun deleteSupplier(id: Int)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    fun linkSupplierPart(item: SupplierPart)

    @Query("SELECT * FROM SupplierPart")
    fun getSupplierParts(): Flow<List<SupplierPart>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    fun linkFurniturePart(item: FurniturePart)

    @Query("SELECT * FROM FurniturePart")
    fun getFurnitureParts(): Flow<List<FurniturePart>>

    @Query("SELECT * FROM Client ORDER BY name")
    fun getClients(): Flow<List<Client>>

    @Insert
    fun insertClient(item: Client)

    @Update
    fun updateClient(item: Client)

    @Query("DELETE FROM Client WHERE id = :id")
    fun deleteClient(id: Int)

    @Query("SELECT * FROM FurnitureOrder ORDER BY id DESC")
    fun getOrders(): Flow<List<FurnitureOrder>>

    @Insert
    fun insertOrder(item: FurnitureOrder): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    fun addFurnitureToOrder(item: OrderFurniture)
}
