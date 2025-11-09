package com.fitlife.fitlifeapp.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.fitlife.fitlifeapp.data.local.dao.ProgressDao
import com.fitlife.fitlifeapp.data.local.entity.ProgressEntity
import com.fitlife.fitlifeapp.utils.Converters // Necesitas un conversor para LocalDateTime

@Database(entities = [ProgressEntity::class], version = 1, exportSchema = false)
@TypeConverters(Converters::class) // 👈 Usaremos esta clase
abstract class AppDatabase : RoomDatabase() {
    abstract fun progressDao(): ProgressDao
}
