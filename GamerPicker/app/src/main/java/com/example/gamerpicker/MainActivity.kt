package com.example.gamerpicker

import android.annotation.SuppressLint
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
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
import androidx.compose.ui.unit.dp
import com.example.gamerpicker.ui.theme.GamerPickerTheme
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.ui.text.style.TextAlign

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            GamerPickerTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    GamerPickerContent(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GamerPickerApp() {
    GamerPickerContent()
}

@Composable
fun GamerPickerContent(modifier: Modifier = Modifier) {
     val initialGame = Game("?", R.drawable.question_mark)
    
    val games = remember {
        listOf(
            Game("Super Mario 64", R.drawable.super_mario_64),
            Game("Super Mario Galaxy 2", R.drawable.super_mario_galaxy_2),
            Game("The Legend of Zelda: Ocarina of Time", R.drawable.ocarina_of_time),
            Game("Crash Bandicoot", R.drawable.crash_bandicoot),
            Game("GTA San Andreas", R.drawable.gta_san_andreas),
            Game("Parappa The Rapper", R.drawable.parappa_the_rapper),
            Game("Bully", R.drawable.bully),
            Game("New Super Mario Bros, Wii", R.drawable.new_super_mario_bros_wii),
            Game("God of War 2", R.drawable.god_of_war_2),
            Game("Guitar Hero 3: Legends of Rock", R.drawable.guitar_hero_3),
            Game("Forza Horizon", R.drawable.forza_horizon),
            Game("Half-Life", R.drawable.half_life)
        )
    }

    var selectedGame by remember { mutableStateOf(initialGame) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Está indeciso sobre o que jogar?",
            modifier = Modifier.fillMaxWidth(),
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = "Clique no botão abaixo para escolher um jogo aleatório!",
            modifier = Modifier.fillMaxWidth(),
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(24.dp))

        Image(
            painter = painterResource(selectedGame.imageRes),
            contentDescription = null,
            modifier = Modifier.size(220.dp)
        )
        Spacer(Modifier.height(12.dp))
        Text(
            selectedGame.name,
            modifier = Modifier.fillMaxWidth(),
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(24.dp))
        Button(onClick = { selectedGame = games.random() }) {
            Text(stringResource(R.string.roll))
        }
    }
}

data class Game(
    val name: String,
    @DrawableRes val imageRes: Int
)


