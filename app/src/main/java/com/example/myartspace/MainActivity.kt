package com.example.myartspace

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myartspace.ui.theme.MyArtSpaceTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyArtSpaceTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    showInfo()
                }
                }
            }
        }
    }

@Preview(showBackground = true)
@Composable
fun showInfo(){
    Column(
        modifier = Modifier
            .fillMaxSize()
    ) {
        Row(
            verticalAlignment = Alignment.Bottom,
            horizontalArrangement = Arrangement.Center,
            modifier = Modifier
                .heightIn(100.dp)
                .fillMaxWidth()
                .background(Color(0xFF1F4B99))
        ) {
            Text(
                fontSize = 40.sp,
                fontWeight = FontWeight.Bold,
                text = "History of Football",
            )
        }
        showArtSpace()

    }
}


@Composable
fun showArtSpace(
    modifier: Modifier = Modifier
){

    var result by remember { mutableStateOf(1) }

    val imageResource = when(result){
        1 -> R.drawable.pele
        2 -> R.drawable.maradona
        3 -> R.drawable.msn
        4 -> R.drawable.messi
        else -> R.drawable.end
    }
    val textDescription = when(result){
        1 -> R.string.pele_descripcion
        2 -> R.string.maradona_description
        3 -> R.string.msn_description
        4 -> R.string.messi_description
        else -> R.drawable.messi
    }
    val textAño = when(result){
        1 -> R.string.pele_año
        2 -> R.string.maradona_año
        3 -> R.string.msn_año
        4 -> R.string.messi_año
        else -> R.drawable.messi
    }
    val textProtagonista = when(result){
        1 -> R.string.pele_protagonista
        2 -> R.string.maradona_protagonista
        3 -> R.string.msn_protagonista
        4 -> R.string.messi_protagonista
        else -> R.drawable.maradona
    }

    Row(
        modifier = modifier
            .fillMaxSize()
    ) {
        Column(
            verticalArrangement = Arrangement.Bottom,
            modifier = Modifier
                .weight(1F)
                .fillMaxHeight()
        ) {
            Button(
                modifier = Modifier
                    .padding(bottom = 10.dp)
                    .widthIn(min = 120.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF3A7BD5)),
                onClick = {
                    if(result > 1){
                        result--
                    }else{
                        result = 1
                    }
                }
            ) {
                Text("Atrás")
            }
        }
        Column(
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .weight(2.4F)
                .fillMaxHeight()
                .padding(bottom = 100.dp)
        ) {
            Image(
                modifier = Modifier
                    .fillMaxWidth(0.7F)
                    .fillMaxHeight(0.35F),
                painter = painterResource(imageResource),
                contentScale = ContentScale.Fit,
                contentDescription = "",
            )
            Text(
                text = stringResource(textDescription),
                textAlign = TextAlign.Center,
                fontSize = 30.sp,
                fontWeight = FontWeight.ExtraBold
            )
            Text(
                text = stringResource(textAño),
                fontSize = 25.sp,
                fontWeight = FontWeight.SemiBold
            )
            Text(
                text = stringResource(textProtagonista),
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )

        }
        Column(
            verticalArrangement = Arrangement.Bottom,
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .weight(1.3F)
                .fillMaxHeight()
        ) {
            Button(
                modifier = Modifier
                    .padding(bottom = 10.dp)
                    .widthIn(120.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF3A7BD5)),
                onClick = {
                        if(result in 1..<4){
                            result++
                    }
                }
            )
            {
                Text(
                    modifier = Modifier,
                    text = "Siguiente"
                )
            }
        }
    }
}