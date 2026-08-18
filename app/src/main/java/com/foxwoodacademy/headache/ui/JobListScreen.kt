package com.foxwoodacademy.headache.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.Button
import androidx.compose.material.Card
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.foxwoodacademy.headache.data.Job
import com.foxwoodacademy.headache.repo.JobRepository
import kotlinx.coroutines.flow.Flow

@Composable
fun JobListScreen(repository: JobRepository, onOpenJob: (String) -> Unit, onNewJob: () -> Unit) {
    val jobsFlow: Flow<List<Job>> = repository.allJobs()
    val jobs = jobsFlow.collectAsState(initial = emptyList()).value

    Column(modifier = Modifier.fillMaxSize().padding(12.dp)) {
        Button(onClick = onNewJob) { Text("New Job") }

        LazyColumn(modifier = Modifier.padding(top = 12.dp)) {
            items(jobs) { job ->
                JobCard(job = job, onClick = { onOpenJob(job.id) })
            }
        }
    }
}

@Composable
fun JobCard(job: Job, onClick: () -> Unit) {
    Card(modifier = Modifier.padding(6.dp).clickable(onClick = onClick)) {
        Column(modifier = Modifier.padding(12.dp)) {
            Text(text = job.customerName)
            Text(text = job.address)
            Text(text = "Est. hrs: ${job.estimatedHours ?: "-"}")
        }
    }
}
