package edu.saihs.skills08.a54th_compose

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.Image
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.time.LocalTime

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun home(viewmodel: Weatherviewmodel) {
    val scrollState = rememberScrollState()
    val pagerstate = rememberPagerState(pageCount = { 5 })
    var currentweather by remember { mutableStateOf<WeatherData?>(null) }
    val current = LocalTime.now()
    val hour = current.hour

    currentweather = viewmodel.getcurrent()
    Scaffold(
        bottomBar = {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(5.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = {}) {
                    Icon(
                        painter = painterResource(R.drawable.outline_map_24), null
                    )
                }
                Row(verticalAlignment = Alignment.CenterVertically) {
                    for (i in 0..4) {
                        if (i == pagerstate.currentPage) {
                            Icon(
                                painter = painterResource(R.drawable.outline_my_location_24),
                                null,
                                Modifier
                                    .size(20.dp)
                                    .padding(2.dp)
                            )
                        } else {
                            Icon(
                                painterResource(R.drawable.circle),
                                null,
                                Modifier
                                    .size(15.dp)
                                    .padding(2.dp)

                            )
                        }
                    }
                }
                Icon(
                    painter = painterResource(R.drawable.outline_list_24), null
                )

            }
        },
    ) { innerpadding ->
        HorizontalPager(state = pagerstate, modifier = Modifier.fillMaxSize()) { page ->
            when (page) {
                0 -> {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerpadding)
                    ) {
                        when (currentweather!!.hourlyForecast[hour].weatherCondition) {
                            "sunny" -> Image(
                                painter = painterResource(R.drawable.sunny_background),
                                null,
                                contentScale = ContentScale.Crop,
                                modifier = Modifier.fillMaxSize()
                            )

                            "cloudy" -> Image(
                                painter = painterResource(R.drawable.cloudy_background),
                                null,
                                contentScale = ContentScale.Crop,
                                modifier = Modifier.fillMaxSize()
                            )

                            "thunder" -> Image(
                                painter = painterResource(R.drawable.thunder_background),
                                null,
                                contentScale = ContentScale.Crop,
                                modifier = Modifier.fillMaxSize()
                            )

                            "rain" -> Image(
                                painter = painterResource(R.drawable.rain_background),
                                null,
                                contentScale = ContentScale.Crop,
                                modifier = Modifier.fillMaxSize()
                            )

                            "overcast" -> Image(
                                painter = painterResource(R.drawable.overcast_background),
                                null,
                                contentScale = ContentScale.Crop,
                                modifier = Modifier.fillMaxSize()
                            )
                        }
                        Column(
                            modifier = Modifier.fillMaxSize(),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Spacer(Modifier.padding(top = 30.dp))
                            Text("當前位置", fontSize = 30.sp, color = Color.White)
                            Text(currentweather!!.city, fontSize = 15.sp, color = Color.White)
                            Text(
                                currentweather!!.hourlyForecast[hour].temperature,
                                fontSize = 50.sp,
                                color = Color.White
                            )
                            Card(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(150.dp)
                                    .padding(15.dp),
                                colors = CardDefaults.cardColors(
                                    containerColor = Color(0x50418BCA)
                                )
                            ) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxSize()
                                        .horizontalScroll(scrollState)
                                ) {
                                    for (i in hour..23) {
                                        Column(
                                            modifier = Modifier
                                                .fillMaxHeight()
                                                .padding(10.dp),
                                            verticalArrangement = Arrangement.SpaceAround,
                                            horizontalAlignment = Alignment.CenterHorizontally
                                        ) {
                                            if (i == hour) {
                                                Text("現在", color = Color.White)
                                            } else {
                                                Text(currentweather!!.hourlyForecast[i].time, color = Color.White)
                                            }
                                            Icon(painter = painterResource(R.drawable.cloudy), null, tint = Color.White)
                                            Text(currentweather!!.hourlyForecast[i].temperature, color = Color.White)
                                        }
                                    }
                                }
                            }

                        }
                    }

                }
            }
        }

    }
}