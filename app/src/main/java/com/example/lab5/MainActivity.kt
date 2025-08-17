package com.example.lab5

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lab5.ui.theme.Lab5Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Lab5Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    RestauranteScreen(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun RestauranteScreen(modifier: Modifier = Modifier) {
    val context = LocalContext.current

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        // Banner superior
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(MaterialTheme.colorScheme.primaryContainer, RoundedCornerShape(8.dp))
                .padding(12.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Actualización disponible",
                color = MaterialTheme.colorScheme.onPrimaryContainer
            )
            TextButton(onClick = {
                val intent = Intent(
                    Intent.ACTION_VIEW,
                    Uri.parse("https://play.google.com/store/apps/details?id=com.zhiliaoapp.musically")
                )
                context.startActivity(intent)
            }) {
                Text("Descargar")
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Día y fecha fija (cumpleaños)
        Text("Miercoles", fontSize = 26.sp, fontWeight = FontWeight.Bold)
        Text("8 de Octubre", fontSize = 18.sp)

        Spacer(modifier = Modifier.height(12.dp))

        // Botón Terminar jornada
        Button(
            onClick = { },
            colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent),
            modifier = Modifier.align(Alignment.End)
        ) {
            Text("Terminar jornada", color = MaterialTheme.colorScheme.primary)
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Card restaurante
        Card(
            modifier = Modifier.fillMaxWidth(),
            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("Antigua Boreal", fontWeight = FontWeight.Bold, fontSize = 20.sp)
                    IconButton(onClick = {
                        val intent = Intent(
                            Intent.ACTION_VIEW,
                            Uri.parse("geo:14.620472,-90.561639?q=Antigua+Boreal")
                        )
                        context.startActivity(intent)
                    }) {
                        Icon(Icons.Default.Info, contentDescription = "Ir")
                    }
                }

                Text("Zona 11 - Guatemala", maxLines = 1)
                Text("11:00 AM - 7:00 PM", fontSize = 12.sp, color = Color.Gray)

                Spacer(modifier = Modifier.height(8.dp))

                Row(
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Button(
                        onClick = {
                            Toast.makeText(context, "Juan Rivas", Toast.LENGTH_SHORT).show()
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFF7043))
                    ) {
                        Text("Iniciar")
                    }

                    TextButton(onClick = {
                        Toast.makeText(context, "Pizzeria\nQQ", Toast.LENGTH_SHORT).show()
                    }) {
                        Text("Detalles")
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewRestaurante() {
    Lab5Theme {
        RestauranteScreen()
    }
}
