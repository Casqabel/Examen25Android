package com.example.examen

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.ui.Alignment

import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource

import com.example.examen.MainActivity.Companion.UNICORN_OPTION
import com.example.examen.MainActivity.Companion.UNICORN_TEXT
import com.example.examen.ui.theme.ExamenTheme

class UnicornActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val opcion=intent.getIntExtra(UNICORN_OPTION,2)
        val texto=intent.getStringExtra(UNICORN_OPTION)?:"unicornio"
        var paint=R.drawable.uni2
        when (opcion){
            1 -> paint=R.drawable.uno
            2 -> paint=R.drawable.uni2
            3 -> paint=R.drawable.uni3
            4 -> paint = R.drawable.uni4


        }
        setContent {
            ExamenTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Column(modifier=Modifier.fillMaxWidth(),
                        verticalArrangement = Arrangement.Center,
                        horizontalAlignment = Alignment.CenterHorizontally) {
                        Image(
                            modifier=Modifier.padding(innerPadding),
                            painter= painterResource(paint),
                            contentDescription = "unicornio"
                        )
                        Text(text=texto)
                        Button(onClick = {

                        }) {
                            Text(text="Atrás")
                        }
                    }
                }
            }
        }
    }
}

