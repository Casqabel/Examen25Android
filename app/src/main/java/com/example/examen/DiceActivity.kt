package com.example.examen




import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import com.example.examen.ui.theme.ExamenTheme
import kotlin.random.Random

class DiceActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ExamenTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Face(

                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }


}



@Composable
fun Face( modifier: Modifier = Modifier) {
    Column(modifier=modifier.fillMaxHeight().fillMaxWidth(),

        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally)
    {
        var paint by remember  {mutableStateOf(R.drawable.five)}



        Image(
            painter =painterResource(paint),

            contentDescription ="un dado"
        )

        Button(modifier=modifier,
            onClick = { val face=Random.nextInt(0,8)
                when (face){
                    0-> paint =R.drawable.uni3
                    1 -> paint=R.drawable.tres
                    2 -> paint=R.drawable.dos
                    3 -> paint=R.drawable.uno
                    4 -> paint = R.drawable.cuatro
                    5->paint=R.drawable.dos
                    6->paint=R.drawable.uni
                    7->paint=R.drawable.seis

                }

            }
        ) {
            Text(text= stringResource( R.string.boton1))
        }
    }



}
