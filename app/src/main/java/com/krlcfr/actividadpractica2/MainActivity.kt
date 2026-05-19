package com.krlcfr.actividadpractica2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.krlcfr.actividadpractica2.ui.Screens.HomeScreen
import com.krlcfr.actividadpractica2.ui.Sections.Home.BotonSection
import com.krlcfr.actividadpractica2.ui.Sections.Home.FootSection
import com.krlcfr.actividadpractica2.ui.theme.ActividadPractica2Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ActividadPractica2Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Surface( modifier = Modifier.fillMaxSize()
                        .padding(paddingValues = innerPadding)) {
                        HomeScreen()


                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewHome() {
ActividadPractica2Theme() {
    HomeScreen()

}
}