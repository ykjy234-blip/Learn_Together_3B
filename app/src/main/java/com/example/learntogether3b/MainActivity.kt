package com.example.learntogether3b

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.content.MediaType.Companion.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role.Companion.Image
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.learntogether3b.ui.theme.LearnTogether3BTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LearnTogether3BTheme {
                Surface(modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background) {
                    ComposeTutorialScreen()
                    }
                }
            }
        }
    }
@Composable
fun ComposeTutorialScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
    ) {
        HeaderImage()
        TutorialTitle(text = stringResource(R.string.tutorial_title))
        TutorialParagraph(text = stringResource(R.string.tutorial_intro))
        TutorialParagraph(text = stringResource(R.string.tutorial_body))
    }
}

@Composable
fun HeaderImage() {
    Image(
        painter = painterResource(id = R.drawable.bg_compose_background),
        contentDescription = null,
        contentScale = ContentScale.FillWidth,
        modifier = Modifier.run {
            fillMaxWidth()

        }
    )
}

@Composable
fun TutorialTitle(text: String) {
    Text(
        text = text,
        fontSize = 24.sp,
        modifier = Modifier
            .fillMaxWidth()
            .padding(start = 16.dp, end = 16.dp, top = 16.dp, bottom = 16.dp)
    )
}

@Composable
fun TutorialParagraph(text: String) {
    Text(
        text = text,
        textAlign = TextAlign.Justify,
        modifier = Modifier
            .fillMaxWidth()
            .padding(start = 16.dp, end = 16.dp, top = 16.dp, bottom = 16.dp)
    )
}

@Preview(showBackground = true)
@Composable
fun ComposeTutorialScreenPreview() {
    LearnTogether3BTheme {
        ComposeTutorialScreen()
    }
}