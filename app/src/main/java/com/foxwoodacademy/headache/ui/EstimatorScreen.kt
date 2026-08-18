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
import com.foxwoodacademy.headache.util.Estimator

@Composable
fun EstimatorScreen(
    initialHours: Double = 0.0,
    initialHourlyRate: Double = 0.0,
    initialMiles: Double = 0.0,
    initialMpg: Double = 10.0,
    initialGasPrice: Double = 3.5,
    onSave: (Double) -> Unit,
    onBack: () -> Unit
) {
    var hoursText by remember { mutableStateOf(initialHours.toString()) }
    var rateText by remember { mutableStateOf(initialHourlyRate.toString()) }
    var milesText by remember { mutableStateOf(initialMiles.toString()) }
    var mpgText by remember { mutableStateOf(initialMpg.toString()) }
    var gasText by remember { mutableStateOf(initialGasPrice.toString()) }
    var dumpText by remember { mutableStateOf("0") }
    var materialsText by remember { mutableStateOf("0") }
    var marginText by remember { mutableStateOf("0.15") }

    val hours = hoursText.toDoubleOrNull() ?: 0.0
    val rate = rateText.toDoubleOrNull() ?: 0.0
    val miles = milesText.toDoubleOrNull() ?: 0.0
    val mpg = mpgText.toDoubleOrNull() ?: 0.0
    val gas = gasText.toDoubleOrNull() ?: 0.0
    val dump = dumpText.toDoubleOrNull() ?: 0.0
    val materials = materialsText.toDoubleOrNull() ?: 0.0
    val margin = marginText.toDoubleOrNull() ?: 0.0

    val total = Estimator.estimate(hours, rate, miles, mpg, gas, dump, materials, margin)
    val labor = hours * rate
    val fuel = if (mpg > 0) (miles / mpg) * gas else 0.0

    Column(modifier = Modifier.padding(12.dp)) {
        OutlinedTextField(value = hoursText, onValueChange = { hoursText = it }, label = { Text("Labor hours") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(value = rateText, onValueChange = { rateText = it }, label = { Text("Hourly rate") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(value = milesText, onValueChange = { milesText = it }, label = { Text("Miles (round trip)") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(value = mpgText, onValueChange = { mpgText = it }, label = { Text("Truck MPG") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(value = gasText, onValueChange = { gasText = it }, label = { Text("Gas price per gallon") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(value = dumpText, onValueChange = { dumpText = it }, label = { Text("Dump fee") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(value = materialsText, onValueChange = { materialsText = it }, label = { Text("Materials cost") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(value = marginText, onValueChange = { marginText = it }, label = { Text("Margin (fraction)") }, modifier = Modifier.fillMaxWidth())

        Text(text = "Labor: $${"%.2f".format(labor)}")
        Text(text = "Fuel: $${"%.2f".format(fuel)}")
        Text(text = "Subtotal: $${"%.2f".format(labor + fuel + dump + materials)}")
        Text(text = "Total (with margin): $${"%.2f".format(total)}", modifier = Modifier.padding(top = 8.dp))

        Button(onClick = { onSave(total) }, modifier = Modifier.padding(top = 12.dp)) { Text("Save Estimate") }
        Button(onClick = onBack, modifier = Modifier.padding(top = 8.dp)) { Text("Back") }
    }
}
