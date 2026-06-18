package com.example.pokemongo

import android.content.Context
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.material3.Switch
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.pokemongo.ui.theme.PokemongoTheme

// estructura de datos de los pokemones
data class Mascota(
    val nombre: String,
    val tipo: String,
    val imagen: Int,
    val color: Color
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            PokemongoTheme {
                App()
            }
        }
    }
}

@Composable
fun App() {
    // obtiene el contexto
    val context = LocalContext.current

    // se crean preferencias
    val preferences = context.getSharedPreferences("PokemonPrefs", Context.MODE_PRIVATE)

    // opciones a elegir
    val mascotas = listOf(
        Mascota(
            nombre = "Pikachu",
            tipo = "Eléctrico",
            imagen = R.drawable.pikachu,
            color = Color(0xFFFFD54F)
        ),
        Mascota(
            nombre = "Charmander",
            tipo = "Fuego",
            imagen = R.drawable.charmander,
            color = Color(0xFFFF8A65)
        ),
        Mascota(
            nombre = "Squirtle",
            tipo = "Agua",
            imagen = R.drawable.squirtle,
            color = Color(0xFF64B5F6)
        ),
        Mascota(
            nombre = "Bulbasaur",
            tipo = "Planta",
            imagen = R.drawable.bulbasaur,
            color = Color(0xFF81C784)
        )
    )

    var nombreEntrenador by remember {
        mutableStateOf(preferences.getString("entrenador", "") ?: "")
    }

    var apodo by remember {
        mutableStateOf(preferences.getString("apodo", "") ?: "")
    }

    var mascotaSeleccionada by remember {
        mutableStateOf(preferences.getString("mascota", "Pikachu") ?: "Pikachu")
    }

    var notificaciones by remember {
        mutableStateOf(preferences.getBoolean("notificaciones", false))
    }

    var datosGuardados by remember {
        mutableStateOf(preferences.getBoolean("datosGuardados", false))
    }

    // define si se muestra la lista de pokemones
    var modoModificar by remember {
        mutableStateOf(false)
    }

    // busca el pokemon seleccionado, si no hay, toma el primero por default
    val mascotaActual = mascotas.find { it.nombre == mascotaSeleccionada } ?: mascotas[0]

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(mascotaActual.color.copy(alpha = 0.35f))
            .verticalScroll(rememberScrollState())
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(35.dp))

        Text(
            text = "Mi Mascota Pokémon",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(10.dp))

        Text(
            text = "Selecciona tu compañero pokémon.",
            fontSize = 16.sp
        )

        Spacer(modifier = Modifier.height(25.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(25.dp),
            elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Image(
                    painter = painterResource(id = mascotaActual.imagen),
                    contentDescription = mascotaActual.nombre,
                    modifier = Modifier.size(150.dp)
                )

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = mascotaActual.nombre,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold
                )

                Text(
                    text = "Tipo: ${mascotaActual.tipo}",
                    fontSize = 16.sp
                )

                Spacer(modifier = Modifier.height(10.dp))

                if (datosGuardados) {
                    Text(
                        text = "Entrenador: $nombreEntrenador",
                        fontSize = 16.sp
                    )

                    Text(
                        text = "Apodo: $apodo",
                        fontSize = 16.sp
                    )

                    Text(
                        text = if (notificaciones) {
                            "Notificaciones: Activadas"
                        } else {
                            "Notificaciones: Desactivadas"
                        },
                        fontSize = 16.sp
                    )
                } else {
                    Text(
                        text = "Aún no has guardado preferencias",
                        fontSize = 16.sp
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(25.dp))

        OutlinedTextField(
            value = nombreEntrenador,
            onValueChange = { nombreEntrenador = it },
            label = { Text("Nombre del entrenador") },
            placeholder = { Text("Ejemplo: Karla") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = apodo,
            onValueChange = { apodo = it },
            label = { Text("Apodo de tu mascota") },
            placeholder = { Text("Ejemplo: Chispitas") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(18.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Activar notificaciones",
                fontSize = 16.sp,
                modifier = Modifier.weight(1f)
            )

            Switch(
                checked = notificaciones,
                onCheckedChange = { notificaciones = it }
            )
        }


        // Si NO hay datos guardados, se muestra la lista para crear
        // Si ya hay datos guardados, la lista se oculta
        // Solo vuelve a aparecer cuando modoModificar = true.
        if (!datosGuardados || modoModificar) {
            Spacer(modifier = Modifier.height(22.dp))

            Text(
                text = "Selecciona tu mascota",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.align(Alignment.Start)
            )

            Spacer(modifier = Modifier.height(10.dp))

            // tarjeta por cada pokemon
            mascotas.forEach { mascota ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 6.dp)
                        .clickable {
                            mascotaSeleccionada = mascota.nombre
                        },
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = if (mascotaSeleccionada == mascota.nombre) {
                            mascota.color
                        } else {
                            Color.White
                        }
                    ),
                    elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Image(
                            painter = painterResource(id = mascota.imagen),
                            contentDescription = mascota.nombre,
                            modifier = Modifier.size(60.dp)
                        )

                        Spacer(modifier = Modifier.width(15.dp))

                        Column {
                            Text(
                                text = mascota.nombre,
                                fontSize = 18.sp,
                                fontWeight = FontWeight.Bold
                            )

                            Text(
                                text = mascota.tipo,
                                fontSize = 14.sp
                            )
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(25.dp))

        Button(
            onClick = {
                if (nombreEntrenador.isBlank() || apodo.isBlank()) {
                    Toast.makeText(
                        context,
                        "Completa el nombre y el apodo",
                        Toast.LENGTH_SHORT
                    ).show()
                    return@Button
                }

                preferences.edit()
                    .putString("entrenador", nombreEntrenador)
                    .putString("apodo", apodo)
                    .putString("mascota", mascotaSeleccionada)
                    .putBoolean("notificaciones", notificaciones)
                    .putBoolean("datosGuardados", true)
                    .apply()

                datosGuardados = true
                modoModificar = false

                Toast.makeText(
                    context,
                    if (datosGuardados) {
                        "Preferencias guardadas"
                    } else {
                        "Preferencias creadas"
                    },
                    Toast.LENGTH_SHORT
                ).show()
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = if (datosGuardados) {
                    "Guardar cambios"
                } else {
                    "Crear preferencias"
                }
            )
        }

        if (datosGuardados && !modoModificar) {
            Spacer(modifier = Modifier.height(10.dp))

            Button(
                onClick = {
                    modoModificar = true
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Modificar preferencias")
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        Button(
            onClick = {
                preferences.edit().clear().apply()

                nombreEntrenador = ""
                apodo = ""
                mascotaSeleccionada = "Pikachu"
                notificaciones = false
                datosGuardados = false
                modoModificar = false

                Toast.makeText(
                    context,
                    "Preferencias eliminadas",
                    Toast.LENGTH_SHORT
                ).show()
            },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFFD32F2F)
            )
        ) {
            Text("Eliminar preferencias")
        }

        Spacer(modifier = Modifier.height(25.dp))
    }
}