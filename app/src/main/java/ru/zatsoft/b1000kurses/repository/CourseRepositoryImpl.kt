package ru.zatsoft.b1000kurses.repository

import ru.zatsoft.b1000kurses.api.CoursesApi
import ru.zatsoft.b1000kurses.dao.CourseDao
import ru.zatsoft.b1000kurses.dto.Course
import ru.zatsoft.b1000kurses.entity.CourseEntity
import ru.zatsoft.b1000kurses.entity.toDto


class CourseRepositoryImpl(private val dao: CourseDao):CourseRepository {

//    override val data = dao.getAll().map { it.map(CourseEntity::toDto) }
//lateinit var courses: List<Flow<Course>>

    override suspend fun getAll(): List<Course>{
        val courses = CoursesApi.service.getAll().body()

        courses?.courses?.map ( CourseEntity.Companion::fromDto)
                  ?.let{ crs -> dao.removeAll()
                                dao.insert(crs)}
        return courses?.courses ?: emptyList()
    }

    override  fun likeById(id: Long) {
        dao.likeById(id)
    }

    override fun favorites(): List<Course> {
        return dao.favorites().toDto()
    }
}
