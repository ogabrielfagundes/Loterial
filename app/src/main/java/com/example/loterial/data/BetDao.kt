package com.example.loterial.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface BetDao {
    //@Delete
    //@Update
    @Query("SELECT * FROM bets WHERE type = :betType")
    suspend fun getNumbersByType(betType: String): List<Bet>

    @Insert
    suspend fun insert(bet: Bet)
}