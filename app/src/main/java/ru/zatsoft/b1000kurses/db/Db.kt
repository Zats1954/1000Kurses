package ru.zatsoft.b1000kurses.db

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import ru.zatsoft.b1000kurses.dao.CourseDao
import ru.zatsoft.b1000kurses.entity.CourseEntity


@Database(entities = [CourseEntity::class], version = 1, exportSchema = false)
abstract class Db : RoomDatabase() {
    abstract fun courseDao(): CourseDao
    companion object {
        @Volatile
        private var instance: Db? = null

        fun getInstance(context: Context): Db {
            return instance ?: synchronized(this) {
                instance ?: buildDatabase(context).also {
                    it.clearAllTables()
                    instance = it }
            }
        }

        private fun buildDatabase(context: Context) =
            Room.databaseBuilder(context, Db::class.java,
                "course.db")
                .allowMainThreadQueries()
                .build()
    }
}