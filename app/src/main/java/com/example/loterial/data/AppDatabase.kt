package com.example.loterial.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters

@TypeConverters(Converters::class)
@Database(entities = [Bet::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun betDao(): BetDao

    companion object {
        private var instance: AppDatabase? = null

        fun getInstance(context: Context) : AppDatabase {
            // retornar SEMPRE o mesmo objeto!
            return  instance ?: synchronized(this) {
                buildDatabase(context).also {
                    instance = it
                }
            }
//            if (instance != null) {
//                return instance!!
//            } else {
//                instance = buildDatabase(context)
//            }
//            return instance!!
        }

        private fun buildDatabase(context: Context) : AppDatabase {
            return Room.databaseBuilder(
                context,
                AppDatabase::class.java,
                "loteria_app"
            ).build()
        }
    }
}