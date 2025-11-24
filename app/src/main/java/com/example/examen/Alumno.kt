

package com.example.examen


import androidx.compose.animation.core.tween
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.clickable
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.gestures.AnchoredDraggableState
import androidx.compose.foundation.gestures.DraggableAnchors
import androidx.compose.foundation.gestures.anchoredDraggable
import androidx.compose.foundation.gestures.Orientation
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.IntOffset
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
