package com.fitlife.fitlifeapp.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.fitlife.fitlifeapp.data.local.entity.ProgressEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface ProgressDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(progress: ProgressEntity)

    // Obtener todos los registros, envuelto en Flow para observar cambios
    @Query("SELECT * FROM progress_records ORDER BY date DESC")
    fun getAllProgress(): Flow<List<ProgressEntity>>
}
