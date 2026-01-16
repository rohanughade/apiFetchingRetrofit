package com.rohan.api

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.rohan.api.ui.theme.APITheme

class MainActivity : ComponentActivity() {
    val viewmodel: PostViewmodel by viewModels()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            APITheme {
                Screen(viewmodel)

            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Screen(viewmodel: PostViewmodel) {
    Scaffold(topBar = {
        TopAppBar(title = {
            Text("Post")
        })
    }) {padding->
        val posts by viewmodel.post.collectAsState()
        LazyColumn(modifier = Modifier
            .fillMaxSize()
            .padding(padding)) {
            items(posts){post->
                Item(post)
            }
        }
    }
}

@Composable
fun Item(post: Post) {
    Column(modifier = Modifier.fillMaxWidth().padding(9.dp).background(MaterialTheme.colorScheme.background)) {
        Text(text = post.title, style = MaterialTheme.typography.bodyMedium)
        Text(text = post.body, style = MaterialTheme.typography.bodySmall)
    }

}

