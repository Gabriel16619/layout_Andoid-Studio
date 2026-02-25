package com.example.jogoandroidenemys



import android.os.Bundle

import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background

import androidx.compose.foundation.layout.Arrangement

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

import com.example.jogoandroidenemys.ui.theme.JogoAndroidEnemysTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            JogoAndroidEnemysTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->

                    PrimeiraTela(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun PrimeiraTela(modifier: Modifier = Modifier) {

    Row(
        modifier = modifier
            .fillMaxSize()
            .background(Color.Black),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.Top



    ) {
        Row(
            modifier = Modifier
                .size(170.dp)

        ) {
            Text (
                    modifier = Modifier
                        .background(Color.Black),
                textAlign = TextAlign.Start,
                text = "SCORE: 0050",
                color = Color.White,
                fontFamily = FontFamily.Monospace,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold
            )
        }


        Row(
            modifier = Modifier
                .fillMaxSize(),
                verticalAlignment = Alignment.Top
        ) {
            Text(
                modifier = Modifier
                    .background(Color.Black),

                textAlign = TextAlign.End,
                text = "LIVES:",
                fontFamily = FontFamily.Monospace,
                color = Color.White,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,

            )
            Row(
                modifier = Modifier
                .fillMaxSize()

            ){
                Image(
                    modifier = Modifier
                        .size(30.dp),
                    color = Color.Yellow
                )
                Image(
                    modifier = Modifier
                        .size(30.dp),
                    color = Color.Yellow
                )
                Image(
                    modifier = Modifier
                        .size(30.dp),
                    color = Color.Yellow
                )

            }

        }

    }
}

@Composable
fun Image(modifier: Modifier = Modifier,
          color: Color)  {
   Image(
       contentDescription = "Imagem",
       painter = painterResource(R.drawable.ic_launcher_foreground),
       modifier = Modifier,
       colorFilter = ColorFilter.tint(color)
   )
}
