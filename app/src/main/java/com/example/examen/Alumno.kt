

package com.example.examen



import androidx.compose.foundation.ExperimentalFoundationApi

import androidx.compose.foundation.combinedClickable

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth

import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable

import androidx.compose.ui.Modifier


import androidx.compose.ui.unit.dp
import com.example.examen.model.AlumnoModel

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun Alumno(alumno: AlumnoModel,
           onLongClick: () -> Unit = {}

) {


    Row(modifier = Modifier.combinedClickable(
        onClick={},
        onLongClick = onLongClick

    )
        .fillMaxWidth()



    ) {

            Spacer(modifier = Modifier.size(64.dp))

        Column {
            Text(text = "Profe Sor")
            Text(text = alumno.nota.toString())
        }
    }
}
