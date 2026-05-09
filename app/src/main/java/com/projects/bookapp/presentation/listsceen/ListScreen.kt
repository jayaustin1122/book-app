package com.projects.bookapp.presentation.listsceen

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.projects.bookapp.common.Screen
import com.projects.bookapp.domain.model.Paper

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ListScreen(
    navController: NavController,
    viewModel: ListViewModel = hiltViewModel()
) {
    val state = viewModel.state.value

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Papers") }
            )
        }
    ) {
        LazyColumn (
            modifier = Modifier.padding(it).fillMaxSize()
        ) {
            items (state.papers) { papers ->
                ListItem(paper = papers) {
                    navController.navigate(Screen.DetailScreen.route + "/${papers.id}")
                }
            }
        }
    }
}

@Composable
fun ListItem(
    paper: Paper? = null,
    onItemClick: (Paper) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
            .clickable { onItemClick(paper?: return@clickable) }
    ) {
        Text(text = "Title: ${paper?.title}")
        AsyncImage(
            model = paper?.video?.nova?.thumbnail,
            contentDescription = "Thumbnail"
        )
    }
}