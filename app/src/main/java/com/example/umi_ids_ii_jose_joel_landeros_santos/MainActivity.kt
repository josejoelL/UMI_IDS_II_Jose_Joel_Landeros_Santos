package com.example.umi_ids_ii_jose_joel_landeros_santos

import android.os.Bundle
import android.widget.ScrollView
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.umi_ids_ii_jose_joel_landeros_santos.ui.theme.UMI_IDS_II_Jose_Joel_Landeros_SantosTheme

/*
1.LocalContext.current:
Es una línea que le avisa a Android en qué pantalla estamos ejecutando el sonido.
2.MediaPlayer.create(context, R.raw.audio1).start():
Es el comando de Android para buscar el archivo audio1 en la carpeta raw
y reproducirlo inmediatamente.
*/

import android.media.MediaPlayer
import android.widget.Toast
import androidx.compose.ui.platform.LocalContext


/*
"Descargar" es copiar ese archivo de audio
a la carpeta pública de Descargas (Downloads) de tu teléfono.
 */
import android.content.ContentValues
import android.content.Context
import android.os.Build
import android.os.Environment
import android.provider.MediaStore
import androidx.annotation.RequiresApi


import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

/*
Importamos el content intent
 */
import android.content.Intent
import androidx.compose.material3.FilledIconButton
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedIconButton
import androidx.compose.ui.unit.sp


import androidx.compose.material3.Icon
import androidx.compose.ui.Alignment
import androidx.compose.ui.res.painterResource


/*
Para esta actividad vamos a ocupar estos imports
 */
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.TextButton
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue



class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            UMI_IDS_II_Jose_Joel_Landeros_SantosTheme {


                        Pantalla() //   --  parte 3

            }
        }
    }
}

@Composable
fun Header(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}


/*Se le llama "Lazy" (perezoso)
porque solo dibuja en pantalla los paneles
que estás viendo en ese momento,
haciendo que la aplicación sea muy rápida.
 */


@Composable
fun Pantalla() {
    // 1. Obtenemos el 'context' de la pantalla (Obligatorio para audios y mensajes Toast)
    val context = LocalContext.current


    // Variable para controlar que SOLO suene 1 audio a la vez
    var mediaPlayer: MediaPlayer? = null



    // 1. Variable para saber si debemos mostrar la ventana emergente (Pop-Up)
    var mostrarDialogo by remember { mutableStateOf(false) }

    // 2. Componente de la Ventana Emergente (Pop-Up / AlertDialog)
    if (mostrarDialogo) {
        AlertDialog(
            onDismissRequest = { mostrarDialogo = false },
            title = {
                Text(text = "¡FELICIDADES!")
            },
            text = {
                Text(text = "¡Has ganado un punto!")
            },
            confirmButton = {
                TextButton(onClick = { mostrarDialogo = false }) {
                    Text("ACEPTAR")
                }
            },
            dismissButton = {
                TextButton(onClick = { mostrarDialogo = false }) {
                    Text("CANCELAR")
                }
            }
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(10.dp) // Espacio entre cada panel
    ) {
        Text(
            text = "Ringtones",
            fontSize = 34.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(top = 16.dp, bottom = 12.dp)
        )
        // --- PANEL 1 ---
        Row(
            modifier = Modifier.padding(16.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // 1. Botón Play con componente Icon
            IconButton(onClick = {
                mediaPlayer?.stop()
                mediaPlayer?.release()
                mediaPlayer = MediaPlayer.create(context, R.raw.audio1)
                mediaPlayer?.start()
            }) {
                Icon(
                    painter = painterResource(id = R.drawable.play), // Tu icono en res/drawable
                    contentDescription = "Reproducir Audio 1"
                )
            }

            Text("Audio 1")

            // 2. Botón Descargar con componente Icon
            FilledIconButton(onClick = {
                guardarAudioEnTelefono(context, R.raw.audio1, "audio1.mp3")
            }) {
                Icon(
                    painter = painterResource(id = R.drawable.download),
                    contentDescription = "Descargar Audio 1"
                )
            }

            // 3. Botón Compartir con componente Icon
            OutlinedIconButton(onClick = {
                compartirAudio(context, "Audio 1")
                mostrarDialogo = true // <--- bandera activada
            }) {
                Icon(
                    painter = painterResource(id = R.drawable.share),
                    contentDescription = "Compartir Audio 1"
                )
            }
            // 4. Botón Bluetooth
            IconButton(onClick = {
                compartirViaBluetooth(context, "Audio 1")
            }) {
                Icon(
                    painter = painterResource(id = R.drawable.bluetooth),
                    contentDescription = "Enviar por Bluetooth"
                )
            }
        }


        // --- PANEL 2 ---
        Row(
            modifier = Modifier.padding(16.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // 1. Botón Play con componente Icon
            IconButton(onClick = {
                mediaPlayer?.stop()
                mediaPlayer?.release()
                mediaPlayer = MediaPlayer.create(context, R.raw.audio2)
                mediaPlayer?.start()
            }) {
                Icon(
                    painter = painterResource(id = R.drawable.play), // Tu icono en res/drawable
                    contentDescription = "Reproducir Audio 2"
                )
            }

            Text("Audio 2")

            // 2. Botón Descargar con componente Icon
            FilledIconButton(onClick = {
                guardarAudioEnTelefono(context, R.raw.audio2, "audio1.mp3")
            }) {
                Icon(
                    painter = painterResource(id = R.drawable.download),
                    contentDescription = "Descargar Audio 2"
                )
            }

            // 3. Botón Compartir con componente Icon
            OutlinedIconButton(onClick = {
                compartirAudio(context, "Audio 2")
            }) {
                Icon(
                    painter = painterResource(id = R.drawable.share),
                    contentDescription = "Compartir Audio 2"
                )
            }
            // 4. Botón Bluetooth
            IconButton(onClick = {
                compartirViaBluetooth(context, "Audio 2")
            }) {
                Icon(
                    painter = painterResource(id = R.drawable.bluetooth),
                    contentDescription = "Enviar por Bluetooth"
                )
            }
        }

        // --- PANEL 3 ---
        Row(
            modifier = Modifier.padding(16.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // 1. Botón Play con componente Icon
            IconButton(onClick = {
                mediaPlayer?.stop()
                mediaPlayer?.release()
                mediaPlayer = MediaPlayer.create(context, R.raw.audio3)
                mediaPlayer?.start()
            }) {
                Icon(
                    painter = painterResource(id = R.drawable.play), // Tu icono en res/drawable
                    contentDescription = "Reproducir Audio 3"
                )
            }

            Text("Audio 3")

            // 2. Botón Descargar con componente Icon
            FilledIconButton(onClick = {
                guardarAudioEnTelefono(context, R.raw.audio3, "audio1.mp3")
            }) {
                Icon(
                    painter = painterResource(id = R.drawable.download),
                    contentDescription = "Descargar Audio 3"
                )
            }

            // 3. Botón Compartir con componente Icon
            OutlinedIconButton(onClick = {
                compartirAudio(context, "Audio 3")
            }) {
                Icon(
                    painter = painterResource(id = R.drawable.share),
                    contentDescription = "Compartir Audio 3"
                )
            }
            // 4. Botón Bluetooth
            IconButton(onClick = {
                compartirViaBluetooth(context, "Audio 3")
            }) {
                Icon(
                    painter = painterResource(id = R.drawable.bluetooth),
                    contentDescription = "Enviar por Bluetooth"
                )
            }
        }

        // --- PANEL 4 ---
        Row(
            modifier = Modifier.padding(16.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // 1. Botón Play con componente Icon
            IconButton(onClick = {
                mediaPlayer?.stop()
                mediaPlayer?.release()
                mediaPlayer = MediaPlayer.create(context, R.raw.audio4)
                mediaPlayer?.start()
            }) {
                Icon(
                    painter = painterResource(id = R.drawable.play), // Tu icono en res/drawable
                    contentDescription = "Reproducir Audio 4"
                )
            }

            Text("Audio 4")

            // 2. Botón Descargar con componente Icon
            FilledIconButton(onClick = {
                guardarAudioEnTelefono(context, R.raw.audio4, "audio1.mp3")
            }) {
                Icon(
                    painter = painterResource(id = R.drawable.download),
                    contentDescription = "Descargar Audio 4"
                )
            }

            // 3. Botón Compartir con componente Icon
            OutlinedIconButton(onClick = {
                compartirAudio(context, "Audio 4")
            }) {
                Icon(
                    painter = painterResource(id = R.drawable.share),
                    contentDescription = "Compartir Audio 4"
                )
            }
            // 4. Botón Bluetooth
            IconButton(onClick = {
                compartirViaBluetooth(context, "Audio 4")
            }) {
                Icon(
                    painter = painterResource(id = R.drawable.bluetooth),
                    contentDescription = "Enviar por Bluetooth"
                )
            }
        }

        // --- PANEL 5 ---
        Row(
            modifier = Modifier.padding(16.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // 1. Botón Play con componente Icon
            IconButton(onClick = {
                mediaPlayer?.stop()
                mediaPlayer?.release()
                mediaPlayer = MediaPlayer.create(context, R.raw.audio5)
                mediaPlayer?.start()
            }) {
                Icon(
                    painter = painterResource(id = R.drawable.play), // Tu icono en res/drawable
                    contentDescription = "Reproducir Audio 5"
                )
            }

            Text("Audio 5")

            // 2. Botón Descargar con componente Icon
            FilledIconButton(onClick = {
                guardarAudioEnTelefono(context, R.raw.audio5, "audio1.mp3")
            }) {
                Icon(
                    painter = painterResource(id = R.drawable.download),
                    contentDescription = "Descargar Audio 5"
                )
            }

            // 3. Botón Compartir con componente Icon
            OutlinedIconButton(onClick = {
                compartirAudio(context, "Audio 5")
            }) {
                Icon(
                    painter = painterResource(id = R.drawable.share),
                    contentDescription = "Compartir Audio 5"
                )
            }
            // 4. Botón Bluetooth
            IconButton(onClick = {
                compartirViaBluetooth(context, "Audio 5")
            }) {
                Icon(
                    painter = painterResource(id = R.drawable.bluetooth),
                    contentDescription = "Enviar por Bluetooth"
                )
            }
        }

        // --- PANEL 6 ---
        Row(
            modifier = Modifier.padding(16.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // 1. Botón Play con componente Icon
            IconButton(onClick = {
                mediaPlayer?.stop()
                mediaPlayer?.release()
                mediaPlayer = MediaPlayer.create(context, R.raw.audio6)
                mediaPlayer?.start()
            }) {
                Icon(
                    painter = painterResource(id = R.drawable.play), // Tu icono en res/drawable
                    contentDescription = "Reproducir Audio 6"
                )
            }

            Text("Audio 6")

            // 2. Botón Descargar con componente Icon
            FilledIconButton(onClick = {
                guardarAudioEnTelefono(context, R.raw.audio6, "audio1.mp3")
            }) {
                Icon(
                    painter = painterResource(id = R.drawable.download),
                    contentDescription = "Descargar Audio 6"
                )
            }

            // 3. Botón Compartir con componente Icon
            OutlinedIconButton(onClick = {
                compartirAudio(context, "Audio 6")
            }) {
                Icon(
                    painter = painterResource(id = R.drawable.share),
                    contentDescription = "Compartir Audio 6"
                )
            }
            // 4. Botón Bluetooth
            IconButton(onClick = {
                compartirViaBluetooth(context, "Audio 6")
            }) {
                Icon(
                    painter = painterResource(id = R.drawable.bluetooth),
                    contentDescription = "Enviar por Bluetooth"
                )
            }
        }

        // --- PANEL 7 ---
        Row(
            modifier = Modifier.padding(16.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // 1. Botón Play con componente Icon
            IconButton(onClick = {
                mediaPlayer?.stop()
                mediaPlayer?.release()
                mediaPlayer = MediaPlayer.create(context, R.raw.audio7)
                mediaPlayer?.start()
            }) {
                Icon(
                    painter = painterResource(id = R.drawable.play), // Tu icono en res/drawable
                    contentDescription = "Reproducir Audio 7"
                )
            }

            Text("Audio 7")

            // 2. Botón Descargar con componente Icon
            FilledIconButton(onClick = {
                guardarAudioEnTelefono(context, R.raw.audio7, "audio1.mp3")
            }) {
                Icon(
                    painter = painterResource(id = R.drawable.download),
                    contentDescription = "Descargar Audio 7"
                )
            }

            // 3. Botón Compartir con componente Icon
            OutlinedIconButton(onClick = {
                compartirAudio(context, "Audio 7")
            }) {
                Icon(
                    painter = painterResource(id = R.drawable.share),
                    contentDescription = "Compartir Audio 7"
                )
            }
            // 4. Botón Bluetooth
            IconButton(onClick = {
                compartirViaBluetooth(context, "Audio 7")
            }) {
                Icon(
                    painter = painterResource(id = R.drawable.bluetooth),
                    contentDescription = "Enviar por Bluetooth"
                )
            }
        }

        // --- PANEL 8 ---
        Row(
            modifier = Modifier.padding(16.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // 1. Botón Play con componente Icon
            IconButton(onClick = {
                mediaPlayer?.stop()
                mediaPlayer?.release()
                mediaPlayer = MediaPlayer.create(context, R.raw.audio8)
                mediaPlayer?.start()
            }) {
                Icon(
                    painter = painterResource(id = R.drawable.play), // Tu icono en res/drawable
                    contentDescription = "Reproducir Audio 8"
                )
            }

            Text("Audio 8")

            // 2. Botón Descargar con componente Icon
            FilledIconButton(onClick = {
                guardarAudioEnTelefono(context, R.raw.audio8, "audio1.mp3")
            }) {
                Icon(
                    painter = painterResource(id = R.drawable.download),
                    contentDescription = "Descargar Audio 8"
                )
            }

            // 3. Botón Compartir con componente Icon
            OutlinedIconButton(onClick = {
                compartirAudio(context, "Audio 8")
            }) {
                Icon(
                    painter = painterResource(id = R.drawable.share),
                    contentDescription = "Compartir Audio 8"
                )
            }
            // 4. Botón Bluetooth
            IconButton(onClick = {
                compartirViaBluetooth(context, "Audio 8")
            }) {
                Icon(
                    painter = painterResource(id = R.drawable.bluetooth),
                    contentDescription = "Enviar por Bluetooth"
                )
            }
        }

        // --- PANEL 9 ---
        Row(
            modifier = Modifier.padding(16.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // 1. Botón Play con componente Icon
            IconButton(onClick = {
                mediaPlayer?.stop()
                mediaPlayer?.release()
                mediaPlayer = MediaPlayer.create(context, R.raw.audio9)
                mediaPlayer?.start()
            }) {
                Icon(
                    painter = painterResource(id = R.drawable.play), // Tu icono en res/drawable
                    contentDescription = "Reproducir Audio 9"
                )
            }

            Text("Audio 9")

            // 2. Botón Descargar con componente Icon
            FilledIconButton(onClick = {
                guardarAudioEnTelefono(context, R.raw.audio9, "audio9.mp3")
            }) {
                Icon(
                    painter = painterResource(id = R.drawable.download),
                    contentDescription = "Descargar Audio 9"
                )
            }

            // 3. Botón Compartir con componente Icon
            OutlinedIconButton(onClick = {
                compartirAudio(context, "Audio 9")
            }) {
                Icon(
                    painter = painterResource(id = R.drawable.share),
                    contentDescription = "Compartir Audio 9"
                )
            }
            // 4. Botón Bluetooth
            IconButton(onClick = {
                compartirViaBluetooth(context, "Audio 9")
            }) {
                Icon(
                    painter = painterResource(id = R.drawable.bluetooth),
                    contentDescription = "Enviar por Bluetooth"
                )
            }
        }

        // --- PANEL 10 ---
        Row(
            modifier = Modifier.padding(16.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // 1. Botón Play con componente Icon
            IconButton(onClick = {
                mediaPlayer?.stop()
                mediaPlayer?.release()
                mediaPlayer = MediaPlayer.create(context, R.raw.audio10)
                mediaPlayer?.start()
            }) {
                Icon(
                    painter = painterResource(id = R.drawable.play), // Tu icono en res/drawable
                    contentDescription = "Reproducir Audio 10"
                )
            }

            Text("Audio 10")

            // 2. Botón Descargar con componente Icon
            FilledIconButton(onClick = {
                guardarAudioEnTelefono(context, R.raw.audio10, "audio10.mp3")
            }) {
                Icon(
                    painter = painterResource(id = R.drawable.download),
                    contentDescription = "Descargar Audio 10"
                )
            }

            // 3. Botón Compartir con componente Icon
            OutlinedIconButton(onClick = {
                compartirAudio(context, "Audio 10")
            }) {
                Icon(
                    painter = painterResource(id = R.drawable.share),
                    contentDescription = "Compartir Audio 10"
                )
            }
            // 4. Botón Bluetooth
            IconButton(onClick = {
                compartirViaBluetooth(context, "Audio 10")
            }) {
                Icon(
                    painter = painterResource(id = R.drawable.bluetooth),
                    contentDescription = "Enviar por Bluetooth"
                )
            }
        }

    }
}


fun guardarAudioEnTelefono(context: Context, idAudioRaw: Int, nombreSalida: String) {
    val resolver = context.contentResolver

    // Si el teléfono tiene Android 10 (API 29) o superior:
    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
        val contentValues = ContentValues().apply {
            put(MediaStore.MediaColumns.DISPLAY_NAME, nombreSalida)
            put(MediaStore.MediaColumns.MIME_TYPE, "audio/mpeg")
            put(MediaStore.MediaColumns.RELATIVE_PATH, Environment.DIRECTORY_DOWNLOADS)
        }

        val uri = resolver.insert(MediaStore.Downloads.EXTERNAL_CONTENT_URI, contentValues)
        if (uri != null) {
            val inputStream = context.resources.openRawResource(idAudioRaw)
            val outputStream = resolver.openOutputStream(uri)
            outputStream?.use { output ->
                inputStream.copyTo(output)
            }
            inputStream.close()
            Toast.makeText(context, "Guardado en Descargas: $nombreSalida", Toast.LENGTH_SHORT).show()
        }
    } else {
        // Para versiones más antiguas de Android (Android 9 o inferior)
        val targetFile = java.io.File(
            Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS),
            nombreSalida
        )
        val inputStream = context.resources.openRawResource(idAudioRaw)
        val outputStream = java.io.FileOutputStream(targetFile)
        inputStream.copyTo(outputStream)
        outputStream.close()
        inputStream.close()
        Toast.makeText(context, "Guardado en Descargas: $nombreSalida", Toast.LENGTH_SHORT).show()
    }
}

fun compartirAudio(context: Context, nombreAudio: String) {
    val intent = Intent(Intent.ACTION_SEND).apply {
        type = "text/plain"
        putExtra(Intent.EXTRA_TEXT, "¡Escucha este audio: $nombreAudio!")
    }
    // Abre el menú nativo de Android "Compartir usando..."
    context.startActivity(Intent.createChooser(intent, "Compartir audio mediante:"))
}


fun compartirViaBluetooth(context: Context, nombreAudio: String) {
    val intent = Intent(Intent.ACTION_SEND).apply {
        type = "audio/*" // Le indica a Android que queremos transferir un archivo de audio
        setPackage("com.android.bluetooth") // Abre directamente el servicio de Bluetooth de Android
    }
    try {
        context.startActivity(Intent.createChooser(intent, "Enviar por Bluetooth:"))
    } catch (e: Exception) {
        Toast.makeText(context, "No se pudo abrir la transferencia por Bluetooth", Toast.LENGTH_SHORT).show()
    }
}