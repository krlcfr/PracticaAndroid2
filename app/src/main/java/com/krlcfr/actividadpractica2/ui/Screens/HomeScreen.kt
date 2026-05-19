package com.krlcfr.actividadpractica2.ui.Screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.krlcfr.actividadpractica2.ui.Sections.Home.BotonSection
import com.krlcfr.actividadpractica2.ui.Sections.Home.EstadisticasSection
import com.krlcfr.actividadpractica2.ui.Sections.Home.FootSection
import com.krlcfr.actividadpractica2.ui.Sections.Home.InfoSection
import com.krlcfr.actividadpractica2.ui.Sections.Home.NavbarSection
import com.krlcfr.actividadpractica2.ui.Sections.Home.SaludoSection

@Composable
fun HomeScreen() {
    Column(
        modifier = Modifier.fillMaxWidth()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally

    ) {
        NavbarSection()
        Spacer(modifier = Modifier.height(32.dp))
        SaludoSection()
        Spacer(modifier = Modifier.height(32.dp))
        EstadisticasSection()
        Spacer(modifier = Modifier.height(32.dp))
        InfoSection()
        Spacer(modifier = Modifier.height(32.dp))
        BotonSection()
        Spacer(modifier = Modifier.height(32.dp))
        FootSection()
    }

}