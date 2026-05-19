package com.krlcfr.actividadpractica2.ui.Sections.Home

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.krlcfr.actividadpractica2.R
import org.w3c.dom.Text

@Composable

fun EstadisticasSection(){
    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly)
    {
        Column(
            modifier = Modifier.weight(1f),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Image(
                painter = painterResource(id = R.drawable.libro),
                contentDescription = "libro",
                modifier = Modifier.size(32.dp)
                )
            Text(text = "12", fontSize = 24.sp, fontWeight = FontWeight.Bold )
            Text(text = "Cursos")

        }
        Column(modifier = Modifier.weight(1f),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Image(
                painter = painterResource(id = R.drawable.lista),
                contentDescription = "libro",
                modifier = Modifier.size(32.dp)
            )
            Text(text = "12", fontSize = 24.sp, fontWeight = FontWeight.Bold )
            Text(text = "Cursos")

        }
        Column(modifier = Modifier.weight(1f),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Image(
                painter = painterResource(id = R.drawable.estrella),
                contentDescription = "libro",
                modifier = Modifier.size(32.dp)
            )
            Text(text = "12", fontSize = 24.sp, fontWeight = FontWeight.Bold )
            Text(text = "Cursos")

        }

    }

}