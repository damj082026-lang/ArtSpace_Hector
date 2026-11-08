package com.example.appartspace

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.appartspace.ui.theme.AppArtSpaceTheme
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AppArtSpaceTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    ArtSpaceApp()
                }
            }
        }
    }
}

// Data class para representar cada obra de arte
data class Artwork(
    val imageRes: Int,
    val title: String,
    val artist: String,
    val year: String
)

@Composable
fun ArtSpaceApp(modifier: Modifier = Modifier) {
    // Lista de obras de arte utilizando los recursos reales en R.drawable
    val artworkList = listOf(
        Artwork(
            imageRes = R.drawable.pexels_filirovska_8249248,
            title = "Serene Composition",
            artist = "Filirovska",
            year = "2023"
        ),
        Artwork(
            imageRes = R.drawable.pexels_iriser_33434295,
            title = "Floral Elegance",
            artist = "Iriser",
            year = "2022"
        ),
        Artwork(
            imageRes = R.drawable.pexels_zachtheshoota_14877194,
            title = "Urban Perspective",
            artist = "Zach The Shoota",
            year = "2024"
        )
    )

    // Estado para controlar el índice de la obra de arte actual
    var currentIndex by remember { mutableStateOf(0) }
    val currentArtwork = artworkList[currentIndex]

    // Pager state para la navegación mediante scroll horizontal (swipe)
    val pagerState = rememberPagerState(pageCount = { artworkList.size })
    val coroutineScope = rememberCoroutineScope()

    // Sincronizar el pager cuando cambia el currentIndex (por ejemplo, al pulsar los botones)
    LaunchedEffect(currentIndex) {
        if (pagerState.currentPage != currentIndex) {
            pagerState.animateScrollToPage(currentIndex)
        }
    }

    // Sincronizar el currentIndex cuando el usuario hace swipe horizontal en la imagen
    LaunchedEffect(pagerState.currentPage) {
        currentIndex = pagerState.currentPage
    }

    // Columna principal que organiza las secciones A, B y C verticalmente
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        // Sección A: Imagen / Contenedor visual con soporte para HorizontalPager (Swipe)
        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(0.8f),
                shadowElevation = 8.dp
            ) {
                HorizontalPager(
                    state = pagerState,
                    modifier = Modifier.fillMaxSize()
                ) { page ->
                    val artwork = artworkList[page]
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(24.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Image(
                            painter = painterResource(id = artwork.imageRes),
                            contentDescription = artwork.title,
                            modifier = Modifier.fillMaxSize()
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Sección B: Contenedor con título y metadatos de la obra actual
        Surface(
            modifier = Modifier.fillMaxWidth(),
            color = MaterialTheme.colorScheme.surfaceVariant,
            shape = MaterialTheme.shapes.medium
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                horizontalAlignment = Alignment.Start,
                verticalArrangement = Arrangement.Center
            ) {
                Text(
                    text = currentArtwork.title,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Normal
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = buildAnnotatedString {
                        withStyle(style = SpanStyle(fontWeight = FontWeight.Bold)) {
                            append(currentArtwork.artist)
                        }
                        append(" (${currentArtwork.year})")
                    },
                    fontSize = 14.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Sección C: Fila (Row) con los botones Previous y Next
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Button(
                onClick = {
                    coroutineScope.launch {
                        if (currentIndex > 0) {
                            currentIndex--
                        } else {
                            currentIndex = artworkList.size - 1
                        }
                    }
                },
                modifier = Modifier
                    .weight(1f)
                    .padding(end = 8.dp)
            ) {
                Text("Previous")
            }

            Button(
                onClick = {
                    coroutineScope.launch {
                        if (currentIndex < artworkList.size - 1) {
                            currentIndex++
                        } else {
                            currentIndex = 0
                        }
                    }
                },
                modifier = Modifier
                    .weight(1f)
                    .padding(start = 8.dp)
            ) {
                Text("Next")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ArtSpacePreview() {
    AppArtSpaceTheme {
        ArtSpaceApp()
    }
}
