package com.example.spacesreservation.ui.screen.space

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.spacesreservation.data.Space
import com.example.spacesreservation.ui.viewmodel.SpacesViewModel

@Composable
fun SpaceListScreen(){
    val spaceViewModel: SpacesViewModel = viewModel()
    val uiState by spaceViewModel.uiState.collectAsStateWithLifecycle()

    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ){
        Button(onClick = {}) {
            Text("Les Meves Reserves")
        }
        OutlinedTextField(
            value = "",
            label = { Text("") },
            onValueChange = {}
        )
        LazyColumn {
            items(uiState.spaces){
                SpaceRow(it)
            }
        }
    }

}

@Composable
fun SpaceRow(space: Space){
        ElevatedCard(
            onClick = {},
            elevation = CardDefaults.cardElevation(
                defaultElevation = 6.dp
            ),
            modifier = Modifier
                .size(width = 340.dp, height = 120.dp)
                .padding(10.dp)
        ) {
            Text(
                text = space.name,
                modifier = Modifier
                    .padding(16.dp,0.5.dp)
            )
            Text(text = space.type.label,
                    modifier = Modifier
                        .padding(16.dp,0.5.dp)
            )
            Text(text = space.capacity.toString(),
                modifier = Modifier
                    .padding(16.dp,0.5.dp)
            )
            Text(text = space.pricePerHour.toString(),
                modifier = Modifier
                    .padding(16.dp,0.5.dp)
            )
        }
    }