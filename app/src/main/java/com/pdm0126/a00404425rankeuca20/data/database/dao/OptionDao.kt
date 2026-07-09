package com.pdm0126.a00404425rankeuca20.data.database.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Query
import androidx.room.Upsert
import com.pdm0126.a00404425rankeuca20.data.database.entities.OptionEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface OptionDao {

    @Query("SELECT * FROM options WHERE questionId = :questionId")
    fun getOptionsForQuestion(questionId: Int): Flow<List<OptionEntity>>

    @Upsert
    suspend fun upsertOption(option: OptionEntity)

    @Upsert
    suspend fun upsertAllOptions(options: List<OptionEntity>)

    @Delete
    suspend fun deleteOption(option: OptionEntity)
}