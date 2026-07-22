package edu.saihs.skills08.a54th_compose

import android.app.Application
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.application
import org.xmlpull.v1.XmlPullParser
import org.xmlpull.v1.XmlPullParserFactory
data class WeatherData(
    val city: String = "",
    val latitude: String = "",
    val longitude: String = "",
    val hourlyForecast: List<HourForecast> = emptyList(),
    val tenDayForecast: List<DayForecast> = emptyList(),
    val aqi: Int = 0
)

data class HourForecast(
    val time: String,
    val weatherCondition: String,
    val temperature: String
)

data class DayForecast(
    val date: String,
    val weatherCondition: String,
    val highTemperature: String,
    val lowTemperature: String
)
class Weatherviewmodel(application: Application): AndroidViewModel(application){
    var page by mutableStateOf("home")

    fun getcurrent(): WeatherData {
        val input = application.assets.open("current.xml")
        val parser = XmlPullParserFactory.newInstance().newPullParser()
        parser.setInput(input, null)

        var currentTag = ""
        var parentTag = ""

        var city = ""
        var latitude = ""
        var longitude = ""

        val hourlyList = mutableListOf<HourForecast>()
        var hourTime = ""
        var hourCondition = ""
        var hourTemp = ""

        val tenDayList = mutableListOf<DayForecast>()
        var dayDate = ""
        var dayCondition = ""
        var dayHighTemp = ""
        var dayLowTemp = ""

        var aqi = 0

        var type = parser.eventType
        while (type != XmlPullParser.END_DOCUMENT) {
            when (type) {
                XmlPullParser.START_TAG -> {
                    currentTag = parser.name
                    when (currentTag) {
                        "current_weather", "hour", "day", "air_quality_index" -> {
                            parentTag = currentTag
                        }
                    }
                }

                XmlPullParser.TEXT -> {
                    val text = parser.text.trim()
                    if (text.isNotEmpty()) {
                        when (parentTag) {
                            "current_weather" -> when (currentTag) {
                                "city" -> city = text
                                "latitude" -> latitude = text
                                "longitude" -> longitude = text
                            }

                            "hour" -> when (currentTag) {
                                "time" -> hourTime = text
                                "weather_condition" -> hourCondition = text
                                "temperature" -> hourTemp = text
                            }

                            "day" -> when (currentTag) {
                                "date" -> dayDate = text
                                "weather_condition" -> dayCondition = text
                                "high_temperature" -> dayHighTemp = text
                                "low_temperature" -> dayLowTemp = text
                            }

                            "air_quality_index" -> when (currentTag) {
                                "current_aqi" -> aqi = text.toIntOrNull() ?: 0
                            }
                        }
                    }
                }

                XmlPullParser.END_TAG -> {
                    when (parser.name) {
                        "hour" -> {
                            hourlyList.add(HourForecast(hourTime, hourCondition, hourTemp))
                            hourTime = ""
                            hourCondition = ""
                            hourTemp = ""
                            parentTag = ""
                        }
                        "day" -> {
                            tenDayList.add(DayForecast(dayDate, dayCondition, dayHighTemp, dayLowTemp))
                            dayDate = ""
                            dayCondition = ""
                            dayHighTemp = ""
                            dayLowTemp = ""
                            parentTag = ""
                        }
                        "current_weather", "air_quality_index" -> {
                            parentTag = ""
                        }
                    }
                    currentTag = ""
                }
            }
            type = parser.next()
        }
        return WeatherData(
            city = city,
            latitude = latitude,
            longitude = longitude,
            hourlyForecast = hourlyList,
            tenDayForecast = tenDayList,
            aqi = aqi
        )
    }
}