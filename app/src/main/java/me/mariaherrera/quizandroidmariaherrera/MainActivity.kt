package me.mariaherrera.quizandroidmariaherrera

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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import me.mariaherrera.quizandroidmariaherrera.ui.theme.QuizAndroidMariaHerreraTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PantallaUno()


        }
    }
}

@Preview(showSystemUi = true)
@Composable

fun PantallaUno(){
    Column (modifier = Modifier
        .fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceEvenly

        ) {
        Text(
            text = "Encabezado",
            modifier = Modifier
                .background(Color.Cyan)
                .padding(20.dp)
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight(),
            horizontalArrangement = Arrangement.SpaceBetween

        ) {
            Text(
                text = "Item 1",
                modifier = Modifier
                    .background(Color.LightGray)
                    .padding(20.dp)
            )
            Text(
                text = "Item 2",
                modifier = Modifier
                    .background(Color.LightGray)
                    .padding(20.dp)
            )
            Text(
                text = "Item 3",
                modifier = Modifier
                    .background(Color.LightGray)
                    .padding(20.dp)
            )

        }

        Row(

        )
        {

            Text(
                text = "Pie de Pagina",
                modifier = Modifier
                    .background(Color.LightGray)
                    .padding(20.dp)
            )


        }

    }  }

@Preview(showSystemUi = true)
@Composable
fun Pantallados() {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Image(
            painter = painterResource(id = R.drawable.ic_launcher_background),
            contentDescription = null,
            modifier = Modifier
                .size(110.dp)
                .padding(top = 18.dp)
        )

        Text(
            text = "Julian Perez",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(top = 8.dp)
        )

        Text(
            text = "Desarrollador Android apasionado por la tecnología y el diseño.",
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(vertical = 8.dp)
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            Text("150 Posts", textAlign = TextAlign.Center)
            Text("2.3K Seguidores", textAlign = TextAlign.Center)
            Text("980 Likes", textAlign = TextAlign.Center)
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 16.dp),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {

            Button(onClick = { }) {
                Text("Seguir")
            }

            OutlinedButton(onClick = { }) {
                Text("Mensaje")
            }
        }

        Text(
            text = "Intereses",
            fontWeight = FontWeight.Bold,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 16.dp)
        )


        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            Text(
                text = "Ciclismo",
                modifier = Modifier
                    .background(Color.LightGray)
                    .padding(8.dp)
            )

            Text(
                text = "Programación",
                modifier = Modifier
                    .background(Color.LightGray)
                    .padding(8.dp)
            )

            Text(
                text = "UI/UX",
                modifier = Modifier
                    .background(Color.LightGray)
                    .padding(8.dp)
            )
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 8.dp),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            Text(
                text = "Música",
                modifier = Modifier
                    .background(Color.LightGray)
                    .padding(8.dp)
            )

            Text(
                text = "Viajes",
                modifier = Modifier
                    .background(Color.LightGray)
                    .padding(8.dp)
            )

            Text(
                text = "Gaming",
                modifier = Modifier
                    .background(Color.LightGray)
                    .padding(8.dp)
            )
        }

        Text(
            text = "Proyectos Recientes",
            fontWeight = FontWeight.Bold,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 24.dp)
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 8.dp)
        ) {

            Image(
                painter = painterResource(id = R.drawable.ic_launcher_background),
                contentDescription = null,
                modifier = Modifier.size(100.dp)
            )

            Column(
                modifier = Modifier
                    .padding(start = 8.dp)
                    .background(Color.Gray)

            ) {
                Text(
                    text = "App de Ciclismo",
                    fontWeight = FontWeight.Bold
                )
                Text("Aplicación.")
                Button(
                    onClick = {},
                    modifier = Modifier.padding(top = 9.dp)
                ) {
                    Text("Ver más")
                }
            }
        }
    }
}