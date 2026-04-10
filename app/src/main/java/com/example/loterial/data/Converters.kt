package com.example.loterial.data

import androidx.room.TypeConverter
import java.util.Date

class Converters {
    // DATE => NUMERO(long)
    @TypeConverter
    fun dateTotimestamp(date: Date): Long {
        return date.time
    }

    // NUMERO(long) => DATE
    @TypeConverter
    fun timestampToDate(time: Long): Date {
        return Date(time)
    }
}