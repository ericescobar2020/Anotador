package com.example.anotador

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable

import androidx.navigation.compose.rememberNavController
import com.example.anotador.ui.theme.AnotadorTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AnotadorTheme {

                val navController= rememberNavController()
                val listaDeTareas = rememberSaveable { mutableStateListOf<Tarea>() }
                NavHost(navController, startDestination =  "lista") {
                    composable ("lista"){
                        Listapage(navController, listaDeTareas )
                    }
                    composable ("detalle/{idTarea}"){BackstackEntry ->
                        val  idTarea= BackstackEntry.arguments?.getString("idTarea")?: ""
                        val texto = listaDeTareas.find { it.id == idTarea } ?: Tarea(titulo = "", descripcion = "")
                        Detallepage(texto)
                    }
                }
            }
        }
    }
}

