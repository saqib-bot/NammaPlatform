package com.example.nammaplatform.screens

import android.speech.tts.TextToSpeech
import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.nammaplatform.data.TrainRepository
import kotlinx.coroutines.delay
import java.text.SimpleDateFormat
import java.util.*

@OptIn(ExperimentalMaterial3Api::class)

@Composable
fun HomeScreen() {

    val context = LocalContext.current

    val allTrains = remember {
        TrainRepository().getTrains(context)
    }

    val stations = listOf(
        "Bangalore City",
        "Mysore",
        "Hubli",
        "Belagavi"
    )

    var selectedStation by remember {
        mutableStateOf(stations[0])
    }

    var searchText by remember {
        mutableStateOf("")
    }

    var expanded by remember {
        mutableStateOf(false)
    }

    val filteredTrains = allTrains.filter {

        it.station == selectedStation &&

                (
                        it.trainName.contains(
                            searchText,
                            ignoreCase = true
                        )

                                ||

                                it.station.contains(
                                    searchText,
                                    ignoreCase = true
                                )

                                ||

                                it.platform.contains(
                                    searchText,
                                    ignoreCase = true
                                )
                        )
    }

    var tts by remember {
        mutableStateOf<TextToSpeech?>(null)
    }

    var currentTime by remember {
        mutableStateOf("")
    }

    var currentDate by remember {
        mutableStateOf("")
    }

    LaunchedEffect(Unit) {

        tts = TextToSpeech(context) {
            tts?.language = Locale("kn", "IN")
        }

        while (true) {

            val timeFormat =
                SimpleDateFormat("hh:mm:ss a", Locale.getDefault())

            val dateFormat =
                SimpleDateFormat("dd MMM yyyy", Locale.getDefault())

            currentTime = timeFormat.format(Date())
            currentDate = dateFormat.format(Date())

            delay(1000)
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF0D47A1))
            .padding(16.dp)
            .verticalScroll(rememberScrollState())
    ) {

        Card(
            colors = CardDefaults.cardColors(
                containerColor = Color(0xFF1565C0)
            ),

            shape = RoundedCornerShape(20.dp),

            modifier = Modifier.fillMaxWidth()
        ) {

            Column(
                modifier = Modifier.padding(16.dp)
            ) {

                Text(
                    text = "Namma Platform",
                    color = Color.Yellow,
                    fontSize = 30.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = "$selectedStation Railway Station",
                    color = Color.White,
                    fontSize = 16.sp
                )

                Spacer(modifier = Modifier.height(14.dp))

                Text(
                    text = currentTime,
                    color = Color.Green,
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold
                )

                Text(
                    text = currentDate,
                    color = Color.White,
                    fontSize = 16.sp
                )
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        OutlinedTextField(
            value = searchText,
            onValueChange = {
                searchText = it
            },

            label = {
                Text("Search Train")
            },

            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        ExposedDropdownMenuBox(
            expanded = expanded,
            onExpandedChange = {
                expanded = !expanded
            }
        ) {

            TextField(
                value = selectedStation,
                onValueChange = {},
                readOnly = true,

                label = {
                    Text("Select Station")
                },

                trailingIcon = {
                    ExposedDropdownMenuDefaults.TrailingIcon(
                        expanded = expanded
                    )
                },

                modifier = Modifier
                    .menuAnchor()
                    .fillMaxWidth()
            )

            ExposedDropdownMenu(
                expanded = expanded,
                onDismissRequest = {
                    expanded = false
                }
            ) {

                stations.forEach { station ->

                    DropdownMenuItem(
                        text = {
                            Text(station)
                        },

                        onClick = {
                            selectedStation = station
                            expanded = false
                        }
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "Next Trains",
            color = Color.Yellow,
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(16.dp))

        filteredTrains.forEach { train ->

            val statusColor = when (train.status) {
                "On Time" -> Color.Green
                "Delayed" -> Color.Red
                else -> Color.Yellow
            }

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 16.dp),

                colors = CardDefaults.cardColors(
                    containerColor = Color(0xFF1565C0)
                ),

                shape = RoundedCornerShape(20.dp)
            ) {

                Column {

                    AsyncImage(
                        model = "https://images.unsplash.com/photo-1474487548417-781cb71495f3",
                        contentDescription = "Train Image",

                        modifier = Modifier
                            .fillMaxWidth()
                            .height(180.dp)
                            .clip(
                                RoundedCornerShape(
                                    topStart = 20.dp,
                                    topEnd = 20.dp
                                )
                            ),

                        contentScale = ContentScale.Crop
                    )

                    Column(
                        modifier = Modifier.padding(16.dp)
                    ) {

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement =
                                Arrangement.SpaceBetween
                        ) {

                            Text(
                                text = "🚆 ${train.trainName}",
                                color = Color.White,
                                fontSize = 22.sp,
                                fontWeight = FontWeight.Bold
                            )

                            Box(
                                modifier = Modifier
                                    .background(
                                        statusColor,
                                        RoundedCornerShape(10.dp)
                                    )
                                    .padding(
                                        horizontal = 12.dp,
                                        vertical = 6.dp
                                    )
                            ) {

                                Text(
                                    text = train.status,
                                    color = Color.Black,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(10.dp))

                        Text(
                            text = "Platform ${train.platform}",
                            color = Color.Yellow,
                            fontSize = 20.sp,
                            fontWeight = FontWeight.SemiBold
                        )

                        Spacer(modifier = Modifier.height(4.dp))

                        Text(
                            text = "Arrival: ${train.arrivalTime}",
                            color = Color.White,
                            fontSize = 17.sp
                        )

                        Spacer(modifier = Modifier.height(14.dp))

                        Row(
                            modifier = Modifier
                                .horizontalScroll(
                                    rememberScrollState()
                                ),

                            verticalAlignment = Alignment.CenterVertically
                        ) {

                            train.coaches.forEachIndexed { index, coach ->

                                Row(
                                    verticalAlignment =
                                        Alignment.CenterVertically
                                ) {

                                    Box(
                                        modifier = Modifier
                                            .background(
                                                Color(0xFFFFC107),
                                                RoundedCornerShape(10.dp)
                                            )
                                            .padding(
                                                horizontal = 18.dp,
                                                vertical = 14.dp
                                            )
                                    ) {

                                        Text(
                                            text = coach,
                                            color = Color.Black,
                                            fontWeight = FontWeight.Bold
                                        )
                                    }

                                    if (index != train.coaches.lastIndex) {

                                        Text(
                                            text = "━━",
                                            color = Color.White,
                                            fontSize = 20.sp
                                        )
                                    }
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(18.dp))

                        Button(
                            onClick = {

                                val text =
                                    "${train.trainName} platform ${train.platform} ಗೆ ಬರುತ್ತದೆ"

                                tts?.speak(
                                    text,
                                    TextToSpeech.QUEUE_FLUSH,
                                    null,
                                    null
                                )
                            },

                            colors = ButtonDefaults.buttonColors(
                                containerColor = Color(0xFF7E57C2)
                            )
                        ) {

                            Text("Speak Kannada")
                        }
                    }
                }
            }
        }
    }
}