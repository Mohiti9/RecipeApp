
package com.recipe.data.local.dao
import androidx.room.*
import com.recipe.data.entity.EquipmentEntity
import com.recipe.data.model.Equipment

@Dao
interface EquipmentDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertEquipment(equipment: EquipmentEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAllEquipment(equipmentList: List<EquipmentEntity>)

    @Query("SELECT * FROM equipment")
    suspend fun getAllEquipment(): List<EquipmentEntity>

    @Query("SELECT * FROM equipment WHERE id = :id")
    suspend fun getEquipmentById(id: Int): EquipmentEntity?

    @Delete
    suspend fun deleteEquipment(equipment: EquipmentEntity)

    @Query("DELETE FROM equipment")
    suspend fun clearAll()
}
