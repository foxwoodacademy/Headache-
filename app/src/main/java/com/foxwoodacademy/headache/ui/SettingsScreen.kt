package com.foxwoodacademy.headache.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.Button
import androidx.compose.material.OutlinedTextField
import androidx.compose.material.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.foxwoodacademy.headache.data.Settings
import com.foxwoodacademy.headache.repo.JobRepository
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@Composable
fun SettingsScreen(repository: JobRepository, onBack: () -> Unit) {
    val settingsFlow = repository.settings()
    val settingsState = settingsFlow.collectAsState(initial = null)
    var local by remember { mutableStateOf(settingsState.value ?: Settings()) }

    // Keep UI values in sync
    LaunchedEffect(settingsState.value) { if (settingsState.value != null) local = settingsState.value!! }

    Column(modifier = Modifier.padding(12.dp)) {
        OutlinedTextField(value = local.defaultHourlyRate.toString(), onValueChange = { local = local.copy(defaultHourlyRate = it.toDoubleOrNull() ?: 0.0) }, label = { Text("Default hourly rate") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(value = local.truckMpg.toString(), onValueChange = { local = local.copy(truckMpg = it.toDoubleOrNull() ?: 10.0) }, label = { Text("Truck MPG") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(value = local.gasPricePerGallon.toString(), onValueChange = { local = local.copy(gasPricePerGallon = it.toDoubleOrNull() ?: 0.0) }, label = { Text("Gas price per gallon") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(value = local.defaultDumpFee.toString(), onValueChange = { local = local.copy(defaultDumpFee = it.toDoubleOrNull() ?: 0.0) }, label = { Text("Default dump fee") }, modifier = Modifier.fillMaxWidth())

        Button(onClick = {
            CoroutineScope(Dispatchers.IO).launch { repository.upsertSettings(local) }
        }, modifier = Modifier.padding(top = 12.dp)) { Text("Save Settings") }

        Button(onClick = onBack, modifier = Modifier.padding(top = 8.dp)) { Text("Back") }
    }
}
