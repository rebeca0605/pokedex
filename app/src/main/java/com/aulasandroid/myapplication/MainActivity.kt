package com.aulasandroid.myapplication

import android.R
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.AlertDialogDefaults.containerColor
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.layout.ModifierInfo
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.font.FontWeight.Companion.Bold
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.aulasandroid.myapplication.ui.theme.PokedexTheme
import kotlin.math.sign

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PokedexTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    // TelaInicialScreen
                     TelaPokemonScreen(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun TelaInicialScreen(modifier: Modifier = Modifier) {
    Column(modifier = modifier
        .fillMaxSize()
    ) {
        Row(modifier = Modifier
            .fillMaxWidth()
            .height(80.dp)
            .background(Color(210, 54, 54, 255)),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                painter = painterResource(com.aulasandroid.myapplication.R.drawable.pokebola),
                contentDescription = "Icon pokebola",
                modifier = Modifier
                    .size(70.dp)
                    .padding(start = 16.dp)
            )

            Spacer(modifier = Modifier.width(10.dp))

            Text(
                text = "Pokédex",
                color = Color.White,
                fontWeight = FontWeight.Bold,
                fontSize = 34.sp
            )
        }


        OutlinedTextField(
            value = "",
            onValueChange = {},
            placeholder = {
                Text(text = "Nome ou ID",
                    color = Color(189, 189, 189, 255)
                )
            },
            trailingIcon = {
                Icon(imageVector = Icons.Default.Search,
                    contentDescription = "",
                    tint = Color.Gray)
            },

            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = (Color(192, 192, 192, 255)),
                unfocusedBorderColor = (Color(192, 192, 192, 255))
            ),
            singleLine = true,
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)

        )

        Card(
            modifier = Modifier
                .width(150.dp)
                .height(180.dp)
                .padding(16.dp)
                .border(2.dp, Color(94, 190, 80, 255), RoundedCornerShape(12.dp)),
            colors = CardDefaults.cardColors(
                containerColor = Color.White
            )
        ) {
            Column(
                modifier = Modifier.fillMaxSize()
            ) {

                Column(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth()
                        .padding(6.dp),
                    horizontalAlignment = Alignment.End
                ) {
                    Text(
                        text = "#001",
                        color = Color(94, 190, 80, 255)
                    )
                }

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(30.dp)
                        .background(Color(94, 190, 80, 255)),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Text(
                        text = "Bulbasaur",
                        color = Color.White,
                        fontWeight = Bold
                    )
                }
            }
        }
    }
}


@Composable
fun TelaPokemonScreen(modifier: Modifier = Modifier) {
    Column(modifier = modifier
        .fillMaxSize()
        .background(Color(94, 190, 80, 255))
    ) {
        Box(modifier = Modifier
            .fillMaxWidth()
            .height(300.dp)
        ) {
            Row(modifier = Modifier
                .fillMaxWidth(),
                horizontalArrangement = Arrangement.End
            ) {
               Image(
                   painter = painterResource(com.aulasandroid.myapplication.R.drawable.pokebola_background),
                   contentDescription = "Icon pokebola",
                   modifier = Modifier
                       .size(340.dp),
                   contentScale = ContentScale.Crop,
                   alpha = 0.1f
               )
            }
            Row(modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
                horizontalArrangement = Arrangement.Absolute.SpaceBetween
            ) {
                Icon(
                    imageVector = Icons.Default.ArrowBack,
                    contentDescription = "",
                    tint = Color.White
                )

                Spacer(modifier = Modifier.width(12.dp))

                Row(modifier = Modifier
                    .fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "Bulbasaur",
                        color = Color.White,
                        fontWeight = Bold,
                        fontSize = 24.sp
                    )
                    Text(
                        text = "#001",
                        color = Color.White,
                        fontWeight = Bold,
                        fontSize = 20.sp,
                        modifier = Modifier
                            .padding(top = 4.dp)
                    )
                }
            }
            Box(modifier = Modifier
                .fillMaxWidth()
            ) {
                Row(modifier = Modifier
                    .fillMaxWidth(),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Image(
                        painter = painterResource(com.aulasandroid.myapplication.R.drawable.bulbasaur),
                        contentDescription = "Bulbasaur",
                        modifier = Modifier
                            .size(260.dp)
                    )
                }
            }
        }
    }
}