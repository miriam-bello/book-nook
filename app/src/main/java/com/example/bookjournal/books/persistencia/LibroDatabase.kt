package com.example.bookjournal.books.persistencia

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.example.bookjournal.books.model.Converters
import com.example.bookjournal.books.model.Libro

@Database(entities = [Libro::class], version = 2)
@TypeConverters(Converters::class)
abstract class LibroDatabase : RoomDatabase() {
    abstract fun libroDao(): LibroDao

    companion object {
        @Volatile
        private var INSTANCE: LibroDatabase? = null

        fun getDatabase(context: Context): LibroDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    LibroDatabase::class.java,
                    "libro"
                ).build().also { INSTANCE = it }
                instance
            }
        }
    }
}
