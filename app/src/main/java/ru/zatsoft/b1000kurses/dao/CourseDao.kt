package ru.zatsoft.b1000kurses.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import ru.zatsoft.b1000kurses.entity.CourseEntity

@Dao
interface CourseDao {
    @Query("SELECT * FROM CourseEntity ORDER BY id DESC")
    fun getAll(): List<CourseEntity>

    @Query(" UPDATE CourseEntity SET hasLike =  CASE WHEN hasLike THEN 0  ELSE 1 END WHERE id = :id")
    fun likeById(id: Long)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(course: CourseEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(courses: List<CourseEntity>)

    @Query("DELETE FROM CourseEntity WHERE id = :id")
    suspend fun removeById(id: Long)

    @Query("DELETE FROM CourseEntity ")
    suspend fun removeAll()

    @Query("SELECT * FROM CourseEntity WHERE hasLike = 1")
    fun favorites(): List<CourseEntity>

}