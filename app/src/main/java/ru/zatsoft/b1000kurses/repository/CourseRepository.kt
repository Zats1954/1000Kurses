package ru.zatsoft.b1000kurses.repository
import ru.zatsoft.b1000kurses.dto.Course

interface CourseRepository {
//    val data: Flow<List<Course>>
    suspend fun getAll(): List<Course>
    fun likeById(id: Long)
    fun favorites(): List<Course>

}
