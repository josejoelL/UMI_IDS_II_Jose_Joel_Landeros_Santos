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


    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(10.dp) // Espacio entre cada panel
    ) {

        // --- PANEL 1 ---
        Row(modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            ,
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
            Button(onClick = {
                // 1. Detiene el audio anterior si ya estaba sonando
                mediaPlayer?.stop()
                mediaPlayer?.release()

                // 2. Crea y arranca el nuevo audio
                mediaPlayer = MediaPlayer.create(context, R.raw.audio1)
                mediaPlayer?.start()


            }) { Text("Play") }
            Text("Audio 1")
            Button(onClick = {
                guardarAudioEnTelefono(context, R.raw.audio1, "audio1.mp3")

                }) { Text("Descargar") }
        }
        // --- PANEL 2 ---
        Row(modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            ,
            horizontalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            Button(onClick = {  // 1. Detiene el audio anterior si ya estaba sonando
                mediaPlayer?.stop()
                mediaPlayer?.release()

                // 2. Crea y arranca el nuevo audio
                mediaPlayer = MediaPlayer.create(context, R.raw.audio2)
                mediaPlayer?.start()
            }) { Text("Play") }
            Text("Audio 2")
            Button(onClick = {
                guardarAudioEnTelefono(context, R.raw.audio2, "audio1.mp3")


            }) { Text("Descargar") }
        }

        // --- PANEL 3 ---
        Row(modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            ,
            horizontalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            Button(onClick = {
                // 1. Detiene el audio anterior si ya estaba sonando
                mediaPlayer?.stop()
                mediaPlayer?.release()

                // 2. Crea y arranca el nuevo audio
                mediaPlayer = MediaPlayer.create(context, R.raw.audio3)
                mediaPlayer?.start()

            }) { Text("Play") }
            Text("Audio 3")
            Button(onClick = {
                guardarAudioEnTelefono(context, R.raw.audio3, "audio1.mp3")


            }) { Text("Descargar") }
        }

        // --- PANEL 4 ---
        Row(modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            ,
            horizontalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            Button(onClick = {

                // 1. Detiene el audio anterior si ya estaba sonando
                mediaPlayer?.stop()
                mediaPlayer?.release()

                // 2. Crea y arranca el nuevo audio
                mediaPlayer = MediaPlayer.create(context, R.raw.audio4)
                mediaPlayer?.start()


            }) { Text("Play") }
            Text("Audio 4")
            Button(onClick = {
                guardarAudioEnTelefono(context, R.raw.audio4, "audio1.mp3")


            }) { Text("Descargar") }
        }

        // --- PANEL 5 ---
        Row(modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            ,
            horizontalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            Button(onClick = {
                // 1. Detiene el audio anterior si ya estaba sonando
                mediaPlayer?.stop()
                mediaPlayer?.release()

                // 2. Crea y arranca el nuevo audio
                mediaPlayer = MediaPlayer.create(context, R.raw.audio5)
                mediaPlayer?.start()

            }) { Text("Play") }
            Text("Audio 5")
            Button(onClick = {
                guardarAudioEnTelefono(context, R.raw.audio5, "audio1.mp3")


            }) { Text("Descargar") }
        }

        // --- PANEL 6 ---
        Row(modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            ,
            horizontalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            Button(onClick = {
                // 1. Detiene el audio anterior si ya estaba sonando
                mediaPlayer?.stop()
                mediaPlayer?.release()

                // 2. Crea y arranca el nuevo audio
                mediaPlayer = MediaPlayer.create(context, R.raw.audio7)
                mediaPlayer?.start()


            }) { Text("Play") }
            Text("Audio 6")
            Button(onClick = {
                guardarAudioEnTelefono(context, R.raw.audio7, "audio1.mp3")


            }) { Text("Descargar") }
        }

        // --- PANEL 7 ---
        Row(modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            ,
            horizontalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            Button(onClick = {
                // 1. Detiene el audio anterior si ya estaba sonando
                mediaPlayer?.stop()
                mediaPlayer?.release()

                // 2. Crea y arranca el nuevo audio
                mediaPlayer = MediaPlayer.create(context, R.raw.audio8)
                mediaPlayer?.start()

            }) { Text("Play") }
            Text("Audio 7")
            Button(onClick = {

                guardarAudioEnTelefono(context, R.raw.audio8, "audio1.mp3")

            }) { Text("Descargar") }
        }

        // --- PANEL 8 ---
        Row(modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            ,
            horizontalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            Button(onClick = {
                // 1. Detiene el audio anterior si ya estaba sonando
                mediaPlayer?.stop()
                mediaPlayer?.release()

                // 2. Crea y arranca el nuevo audio
                mediaPlayer = MediaPlayer.create(context, R.raw.audio9)
                mediaPlayer?.start()


            }) { Text("Play") }
            Text("Audio 8")
            Button(onClick = {

                guardarAudioEnTelefono(context, R.raw.audio9, "audio1.mp3")

            }) { Text("Descargar") }
        }

        // --- PANEL 9 ---
        Row(modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            ,
            horizontalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            Button(onClick = {
                // 1. Detiene el audio anterior si ya estaba sonando
                mediaPlayer?.stop()
                mediaPlayer?.release()

                // 2. Crea y arranca el nuevo audio
                mediaPlayer = MediaPlayer.create(context, R.raw.audio9)
                mediaPlayer?.start()

            }) { Text("Play") }
            Text("Audio 9")
            Button(onClick = {

                guardarAudioEnTelefono(context, R.raw.audio9, "audio1.mp3")

            }) { Text("Descargar") }
        }

        // --- PANEL 10 ---
        Row(modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            ,
            horizontalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            Button(onClick = { /* Acción para Play 10 */ }) { Text("Play") }
            Text("Audio 10")
            Button(onClick = { /* Acción para Descargar 10 */ }) { Text("Descargar") }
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

