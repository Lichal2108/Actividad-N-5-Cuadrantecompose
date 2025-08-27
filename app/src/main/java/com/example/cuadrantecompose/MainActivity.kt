package com.example.cuadrantecompose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.cuadrantecompose.ui.theme.CuadrantecomposeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CuadrantecomposeTheme {
                Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
                    Cuadrantecompose()

                }
            }
        }
    }
}
@Composable
fun Cuadrantecompose(){
    Column (Modifier.fillMaxWidth()){
        Row(Modifier.weight(1f)){
            Infocard(
                title = stringResource(R.string.Primer_titulo),
                description = stringResource(R.string.Primera_Descripcion),
                backgroundColor = Color(0xFF8B9EFF),
                modifier = Modifier.weight(1f)
            )
            Infocard(
                title = stringResource(R.string.Segundo_titulo),
                description = stringResource(R.string.Segunda_Descripcion),
                backgroundColor = Color(0xFFFF9F50),
                modifier = Modifier.weight(1f)
            )
        }
        Row(Modifier.weight(1f)){
            Infocard(
                title = stringResource(R.string.Tercer_titulo),
                description = stringResource(R.string.Tercera_descripcion),
                backgroundColor = Color(0xFFFF9F50),
                modifier = Modifier.weight(1f)
            )
            Infocard(
                title = stringResource(R.string.Cuarto_titulo),
                description = stringResource(R.string.Cuarta_Descripcion),
                backgroundColor = Color(0xFF8B9EFF),
                modifier = Modifier.weight(1f)
            )
        }

    }
}
@Composable
private fun Infocard(title: String,description: String,backgroundColor: Color,modifier: Modifier= Modifier) {
    Column(modifier=modifier.fillMaxSize().background(backgroundColor).padding(16.dp), verticalArrangement = Arrangement.Center, horizontalAlignment = Alignment.CenterHorizontally){
        Text(text = title,modifier= Modifier.padding(bottom=16.dp),
            fontWeight = FontWeight.Bold)
        Text(text = description, textAlign= TextAlign.Justify)
    }
}
@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    CuadrantecomposeTheme {
        Cuadrantecompose()
    }
}