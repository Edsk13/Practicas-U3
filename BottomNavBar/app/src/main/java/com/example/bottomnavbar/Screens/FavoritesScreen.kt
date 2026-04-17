package com.example.bottomnavbar.Screens

import android.content.res.Configuration
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.bottomnavbar.R

@Composable
fun FavoritesScreen(
    modifier: Modifier = Modifier
){
    var count by rememberSaveable() { mutableStateOf(0) } // Para mantener los números en pantalla
    var textValue by rememberSaveable() { mutableStateOf("") } // Para mantener el texto en pantalla

    val configuration = LocalConfiguration.current
    val isLandsscape = configuration.orientation == Configuration.ORIENTATION_LANDSCAPE

    val controls = @Composable {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFE57373)),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ){
        Image(
            painter = painterResource(id = R.drawable.f2),
            contentDescription = "Icono de Favoritos",
            modifier = Modifier.size(100.dp),
        )
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = "Favorites Screen",
            fontSize = 40.sp,
            fontWeight = FontWeight.Bold,
            color = Color.White
        )
    }
}
    val inputField = @Composable {
        OutlinedTextField(
            value = textValue,
            onValueChange = { textValue = it },
            label = { Text("Escribe algo aquí") },
            modifier = Modifier.padding(2.dp)
        )
    }

    Scaffold() { padding ->
        if (isLandsscape) {
            Row(
                modifier = Modifier.fillMaxSize().padding(padding),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(modifier = Modifier.weight(1f)) { controls() }
            }
        } else {
            Column(
                modifier = Modifier.fillMaxSize().padding(padding),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                controls()
                inputField()
            }
        }
    }

}