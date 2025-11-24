package com.example.examen

import android.content.Context
import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.result.registerForActivityResult
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.core.content.ContextCompat.getString
import androidx.core.content.ContextCompat.startActivity
import com.example.examen.MainActivity.Companion.UNICORN_OPTION
import com.example.examen.MainActivity.Companion.UNICORN_TEXT
import com.example.examen.ui.theme.ExamenTheme

class MainActivity : ComponentActivity() {
    private var media by mutableStateOf(0f)
    private val startForResult=registerForActivityResult(ActivityResultContracts.StartActivityForResult()){
        activityResult -> val data=activityResult.data
        media= data?.getFloatExtra("MEDIA", 0f)?:5f
    }

    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ExamenTheme {
                Scaffold(modifier = Modifier.fillMaxSize(),
                        topBar={
                    TopAppBar(
                        title={Text(getString(R.string.app_name))},
                        modifier = Modifier.statusBarsPadding(),
                        colors= TopAppBarDefaults.centerAlignedTopAppBarColors(containerColor = MaterialTheme.colorScheme.surfaceContainer),

                    )
                }
                ) { innerPadding ->
                    Botones(
                        modifier = Modifier.padding(innerPadding),
                        context= LocalContext.current,
                        startForResult,
                       media
                    )
                }
            }
        }
    }
companion object{
    const val MEDIA_NAME="media"
    const val UNICORN_OPTION="opcion"
    const val UNICORN_TEXT="texto"
}

}


@Composable
fun Botones(modifier: Modifier = Modifier, context: Context, startForResult: ActivityResultLauncher<Intent>, media: Float) {
    Column(modifier=modifier.fillMaxHeight(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally){
        Unicornios(modifier.wrapContentHeight().fillMaxWidth(), context)
        Button(
            onClick = {
                val intent= Intent(context, ListActivity::class.java)
                startForResult.launch(intent)
            },
            modifier=modifier.fillMaxWidth()
        ){
            Text(
                text = stringResource(R.string.boton1)
            )
        }
        Text(
            text="La media es "+ media
        )
        Button(
            onClick = { val intent= Intent(context, DiceActivity::class.java)
                context.startActivity(intent) },
            modifier=modifier.fillMaxWidth()
        ){
            Text(
                text = stringResource(R.string.boton1)
            )
        }

    }
}

@Composable
fun Unicornios(modifier: Modifier = Modifier, context: Context,){
    Column( modifier=Modifier.wrapContentHeight(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally){
        var opcion=0
        var texto="unicornio"
        val unicorIntent=Intent(context, UnicornActivity::class.java)
        Row{
            Image(
                modifier = Modifier.clickable(onClick = {
                    opcion=1
                    texto=getString(context, R.string.unicorn_text_1)
                    unicorIntent.putExtra(UNICORN_OPTION, opcion)
                    unicorIntent.putExtra(UNICORN_TEXT, texto)
                    context.startActivity(unicorIntent)
                }).wrapContentHeight(),
                painter = painterResource(R.drawable.uni),
                contentDescription = stringResource(R.string.unicorn_text_1),

            )
            Image(
                modifier = Modifier.clickable(onClick = {
                    opcion=1
                    texto=getString(context, R.string.unicorn_text_2)
                    unicorIntent.putExtra(UNICORN_OPTION, opcion)
                    unicorIntent.putExtra(UNICORN_TEXT, texto)
                    context.startActivity(unicorIntent)
                }).wrapContentHeight(),
                painter = painterResource(R.drawable.uni2),
                contentDescription = stringResource(R.string.unicorn_text_2),

                )
        }
        Row{ Image(
            modifier = Modifier.clickable(onClick = {
                opcion=3
                texto=getString(context, R.string.unicorn_text_3)
                unicorIntent.putExtra(UNICORN_OPTION, opcion)
                unicorIntent.putExtra(UNICORN_TEXT, texto)
                context.startActivity(unicorIntent)
            }).wrapContentHeight(),
            painter = painterResource(R.drawable.uni3),
            contentDescription = stringResource(R.string.unicorn_text_3),

            )
            Image(
                modifier = Modifier.wrapContentHeight(),
                painter = painterResource(R.drawable.uni4),
                contentDescription = stringResource(R.string.unicorn_text_4),

                )}
    }



}
