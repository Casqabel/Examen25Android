package com.example.examen

import android.content.Intent
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.compose.ui.Modifier
import androidx.compose.ui.autofill.AutofillType
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import com.example.examen.MainActivity.Companion.MEDIA_NAME
import com.example.examen.model.AlumnoModel
import com.example.examen.model.DataManager
import com.example.examen.ui.theme.ExamenTheme
import kotlin.text.insert

class ListActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ExamenTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->

                    val context = LocalContext.current
                    val db= DataManager(context)
                   val alumnos: SnapshotStateList<AlumnoModel>
                    alumnos=db.getAlumnos()
                    var nombre by remember{ mutableStateOf("") }
                    var nota by remember{ mutableStateOf("")}

                    Column()
                    { OutlinedTextField(
                        modifier=Modifier.fillMaxWidth()
                            .padding(innerPadding),
                        value=nombre,
                        onValueChange = {nombre=it},
                        label={
                            Text(text= stringResource(id=R.string.nombre))
                        }

                    )
                        OutlinedTextField(
                            modifier=Modifier.fillMaxWidth(),
                            keyboardOptions = KeyboardOptions(keyboardType= KeyboardType.Number),
                            value=nota,
                            onValueChange = {nota=it},
                            label={
                                Text(text= stringResource(id=R.string.nota))
                            }

                        )

                        Button(
                            modifier=Modifier.fillMaxWidth(),
                            onClick={
                                db.insert(nota, nota.toFloat())
                              alumnos.add(AlumnoModel(alumnos.size+1, nombre,nota.toFloat()))



                            }
                        ){
                            Text("Añadir Alumno")
                        }

                        Button(
                            modifier = Modifier.fillMaxWidth(),
                            onClick = {
                                Log.d("media",""+db.getMedia())
                                intent.putExtra(MEDIA_NAME, 4f)
                                setResult(RESULT_OK, intent)
                                finish()


                    }
                        ){
                            Text("Devolver media")
                        }
                        Alumnos(
                      alumnos=alumnos,
                      modifier=Modifier.padding(innerPadding),
                        onAlumnoClick = {itemIndex->

                            db.delete(alumnos[itemIndex].id)

                            alumnos.removeAt(itemIndex)
                        }
                  )}
                }
            }
        }
    }
}

@Composable
fun Alumnos(
    alumnos: List<AlumnoModel>,
    modifier: Modifier = Modifier,
    onAlumnoClick:(Int) -> Unit = {}


) {
    val columnState = rememberLazyListState()

    LazyColumn(state = columnState, modifier = modifier) {
        items(alumnos.size,
            key={index -> alumnos[index].id}
        )
        { index ->
            Alumno(
                alumno = alumnos[index],
                onLongClick = {onAlumnoClick(index)}

            )
        }
    }
}