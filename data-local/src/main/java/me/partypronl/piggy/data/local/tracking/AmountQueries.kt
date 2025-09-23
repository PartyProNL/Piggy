package me.partypronl.piggy.data.local.tracking

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface AmountQueries {

    @Query("SELECT * FROM amounts")
    fun observeAll(): Flow<List<AmountWithCategory>>

    @Insert
    suspend fun insert(entity: AmountEntity)

    @Delete
    suspend fun delete(entity: AmountEntity)
}
