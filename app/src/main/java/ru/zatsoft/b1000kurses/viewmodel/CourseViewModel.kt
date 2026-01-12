package ru.zatsoft.b1000kurses.viewmodel

import android.app.Application
import android.util.Log
import androidx.lifecycle.*
import kotlinx.coroutines.launch
import ru.zatsoft.b1000kurses.db.Db
import ru.zatsoft.b1000kurses.dto.Course
import ru.zatsoft.b1000kurses.repository.CourseRepository
import ru.zatsoft.b1000kurses.repository.CourseRepositoryImpl


class CourseViewModel(application: Application) : AndroidViewModel(application) {
//    val empty: Course
//        get() = Course(
//                       id = 0L,
//                       title = "",
//                       text = "",
//                       price ="",
//                       rate = 0.0,
//                       startDate = "",
//                       hasLike = false,
//                       publishDate = ""
//                       )

    private var _courses: MutableLiveData<List<Course>> = MutableLiveData()
    val courses: LiveData<List<Course>>
        get() = _courses as LiveData<List<Course>>

    private val repository: CourseRepository =
        CourseRepositoryImpl(Db.getInstance(application).courseDao())

    init {
        loadCourses()
        println("CourseViewModel init ${courses.value?.size }")

    }

    fun loadCourses() {
        viewModelScope.launch {
            try {
                _courses.value = repository.getAll()
                println("CourseViewModel loadCourses  ${_courses.value?.size}")
            } catch (e: Exception) {
               Log.d("MyTag"," load courses ${myError(e)}")
            }
        }
    }

    private fun myError(e: Exception): String? {
        return e.message?.let { it ->
             when (it) {
                "500" -> "Ошибка сервера"
                "404", "HTTP 404 " -> "Страница/пост не найдены"
                else -> "Ошибка соединения $it"
            }
        }
    }

    fun likeById(id: Long) {
            try {
                repository.likeById(id)
              } catch (e: Exception) {
                Log.d("MyTag"," likeById ${myError(e)}")
            }
    }

    fun favorites(): List<Course> {

        var favorites: List<Course> = emptyList()

            try {
                favorites = repository.favorites()
            } catch (e: Exception) {
                Log.d("MyTag", " favorites ${myError(e)}")
            }
        return favorites
    }

    fun sortCourses() {
        _courses.value = _courses.value?.sortedByDescending { it.startDate }
    }
}


