package com.kral101okey

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import io.socket.client.IO
import io.socket.client.Socket

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            KralOkeyApp()
        }
    }
}

@Composable
fun KralOkeyApp() {

    var connection by remember { mutableStateOf("Bağlanıyor...") }
    var socket: Socket? by remember { mutableStateOf(null) }

    DisposableEffect(Unit) {
        try {
            val options = IO.Options()
            options.transports = arrayOf("websocket")
            options.reconnection = true

            val client = IO.socket(
                "https://kral-101-okey-server.onrender.com",
                options
            )

            socket = client

            client.on(Socket.EVENT_CONNECT) {
                connection = "SUNUCUYA BAĞLANDI"
            }

            client.on(Socket.EVENT_DISCONNECT) {
                connection = "BAĞLANTI KESİLDİ"
            }

            client.on(Socket.EVENT_CONNECT_ERROR) {
                connection = "BAĞLANTI HATASI"
            }

            client.connect()

        } catch (e: Exception) {
            connection = "BAĞLANTI HATASI"
        }

        onDispose {
            socket?.disconnect()
            socket?.close()
            socket = null
        }
    }

    MaterialTheme {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFF101B19)),
            contentAlignment = Alignment.Center
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                Text(
                    text = "♛",
                    fontSize = 65.sp,
                    color = Color(0xFFFFD700)
                )

                Text(
                    text = "KRAL 101 OKEY",
                    fontSize = 30.sp,
                    fontWeight = FontWeight.Black,
                    color = Color(0xFFFFD700)
                )

                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    text = "ONLINE OKEY DENEYİMİ",
                    color = Color.White,
                    fontSize = 13.sp
                )

                Spacer(modifier = Modifier.height(35.dp))

                Card(
                    colors = CardDefaults.cardColors(
                        containerColor = Color(0xFF203B32)
                    ),
                    shape = RoundedCornerShape(18.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(22.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = connection,
                            color = Color(0xFFFFD700),
                            fontWeight = FontWeight.Bold
                        )

                        Spacer(modifier = Modifier.height(18.dp))

                        Button(
                            onClick = {},
                            modifier = Modifier.fillMaxWidth(),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Color(0xFFFFD700)
                            )
                        ) {
                            Text(
                                "OYUNA BAŞLA",
                                color = Color.Black,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(25.dp))

                Text(
                    text = "4 KİŞİLİK ONLINE 101 OKEY",
                    color = Color.LightGray,
                    fontSize = 12.sp
                )
            }
        }
    }
}
