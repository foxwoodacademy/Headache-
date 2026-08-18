package com.foxwoodacademy.headache.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.Button
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.foxwoodacademy.headache.data.Job

@Composable
fun JobDetailsScreen(job: Job, onBack: () -> Unit, onEditEstimate: () -> Unit) {
    Column(modifier = Modifier.padding(12.dp)) {
        Text("Customer: ${job.customerName}")
        Text("Address: ${job.address}", modifier = Modifier.padding(top = 8.dp))
        Text("Notes: ${job.notes ?: ""}", modifier = Modifier.padding(top = 8.dp))
        Text("Estimated Hours: ${job.estimatedHours ?: "-"}", modifier = Modifier.padding(top = 8.dp))

        Button(onClick = onEditEstimate, modifier = Modifier.padding(top = 12.dp)) { Text("Open Estimator") }
        Button(onClick = onBack, modifier = Modifier.padding(top = 8.dp)) { Text("Back") }
    }
}
