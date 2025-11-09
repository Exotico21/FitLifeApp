package com.fitlife.fitlifeapp.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.time.LocalDateTime

@Entity(tableName = "progress_records")
data class ProgressEntity(
    @PrimaryKey(autoGenerate = true)
    val localId: Int = 0, // ID local
    val remoteId: Int, // ID del backend
    val weight: Double,
    val measurements: String,