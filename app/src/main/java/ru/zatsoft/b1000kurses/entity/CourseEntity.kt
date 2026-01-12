package ru.zatsoft.b1000kurses.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import ru.zatsoft.b1000kurses.dto.Course


@Entity
data class CourseEntity (
    @PrimaryKey(autoGenerate = true)
    val id: Long,                     // идентификатор курса
    val title: String,                // заголовок курса
    val text: String,                 // описание курса
    val price: String,                   // цена курса
    val rate:Double,                     // рейтинг курса
    val startDate: String,            // дата начала курса
    val hasLike:Boolean = false,      // признак, добавлен ли курс в избранное
    val publishDate:String,
) {

    fun toDto() = Course(id, title, text, price, rate, startDate,hasLike, publishDate)
    companion object{
        fun fromDto(dto: Course) = CourseEntity(dto.id, dto.title, dto.text,
            dto.price, dto.rate, dto.startDate,
            dto.hasLike, dto.publishDate)
    }
}


fun List<CourseEntity>.toDto(): List<Course> = map(CourseEntity::toDto)
fun List<Course>.toEntity(): List<CourseEntity> = map(CourseEntity::fromDto)