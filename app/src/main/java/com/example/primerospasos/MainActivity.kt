package com.example.primerospasos

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.primerospasos.ui.theme.PrimerosPasosTheme
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.layout.ModifierLocalBeyondBoundsLayout
import androidx.compose.ui.unit.dp


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PrimerosPasosTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    AppDavid(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun AppDavid(modifier: Modifier = Modifier) {
    val listaMencionar = remember { mutableStateListOf("David","Daniel","Carlos","Berlinches","Sebastian","Ivan") }
    val listaMencionados = remember { mutableStateListOf<String>() }
    var alumnoMencionado by remember { mutableStateOf("") }

    Column(modifier = modifier, horizontalAlignment = Alignment.CenterHorizontally) {

        Row {
            Text("Alumno escogido: $alumnoMencionado")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Row {
            Text("Alumnos por mencionar: ${listaMencionar.joinToString(", ")}")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Row {
            Text("Alumnos mencionados: ${listaMencionados.joinToString (", ")}")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Row {
            Button(onClick = {
                    alumnoMencionado = listaMencionar.random()
                    listaMencionar.remove(alumnoMencionado)
                    listaMencionados.add(alumnoMencionado)
            }) {
                Text("Mostrar alumno")
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Row {
            Button(onClick = {
                    listaMencionar.addAll(listaMencionados)
                    listaMencionados.clear()
                    alumnoMencionado = ""
            }) {
                Text("Reiniciar")
            }
        }
    }
}

@Preview
@Composable
fun AppDavidPreview() {
    AppDavid(modifier = Modifier
            .fillMaxSize()
            .wrapContentSize(Alignment.Center))
}
