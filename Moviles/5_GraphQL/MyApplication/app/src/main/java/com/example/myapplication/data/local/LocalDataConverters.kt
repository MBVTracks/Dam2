package com.example.myapplication.data.local

import androidx.room.TypeConverter
import com.example.myapplication.utils.Constants
import java.time.LocalDate
import java.time.format.DateTimeFormatter

class LocalDataConverters {
    @TypeConverter
    fun localDateToString(value : LocalDate) : String =
        value.format(DateTimeFormatter.ofPattern(Constants.DATE_FORMAT))

    @TypeConverter
    fun stringToLocalDate(value : String) : LocalDate = LocalDate.parse(value, DateTimeFormatter.ofPattern(
        Constants.DATE_FORMAT
    ))
}