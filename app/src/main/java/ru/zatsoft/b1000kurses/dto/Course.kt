package ru.zatsoft.b1000kurses.dto

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Course(
    val id: Long,                     // идентификатор курса
    val title: String,                // заголовок курса
    val text: String,                 // описание курса
    val price: String,                   // цена курса
    val rate:Double,                  // рейтинг курса
    val startDate: String,            // дата начала курса
    val hasLike:Boolean = false,      // признак, добавлен ли курс в избранное
    val publishDate:String,           // дата публикации курса
): Parcelable