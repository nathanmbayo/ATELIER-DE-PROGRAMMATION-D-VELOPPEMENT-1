package com.example.atelierdeprogrammationdveloppement1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.atelierdeprogrammationdveloppement1.ui.theme.ATELIERDEPROGRAMMATIONDÉVELOPPEMENT1Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ATELIERDEPROGRAMMATIONDÉVELOPPEMENT1Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    DevinetteApp(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun DevinetteApp(modifier: Modifier = Modifier) {
    val context = LocalContext.current
    val lettres = context.resources.getStringArray(R.array.liste_lettres)
    
    var lettreCourante by remember { mutableStateOf("B") }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(Color(0xFFF2F2F2)), // Fond très clair comme sur l'image
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Affichage de la lettre (Style Serif, très grand et noir)
            Text(
                text = lettreCourante,
                fontSize = 280.sp,
                fontFamily = FontFamily.Serif,
                fontWeight = FontWeight.Normal,
                color = Color.Black,
                modifier = Modifier.padding(bottom = 40.dp)
            )

            // Bouton "Dévine" (Style Noir, Arrondi)
            Button(
                onClick = {
                    if (lettres.isNotEmpty()) {
                        lettreCourante = lettres.random()
                    }
                },
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF212121), // Noir/Gris très foncé
                    contentColor = Color.White
                ),
                shape = RoundedCornerShape(50.dp),
                modifier = Modifier
                    .widthIn(min = 200.dp)
                    .padding(top = 20.dp)
            ) {
                Text(
                    text = stringResource(R.string.btn_devine),
                    fontSize = 40.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun DevinetteAppPreview() {
    ATELIERDEPROGRAMMATIONDÉVELOPPEMENT1Theme {
        DevinetteApp()
    }
}
