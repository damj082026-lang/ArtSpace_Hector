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
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.appartspace.ui.theme.*
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AppArtSpaceTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = PaletteOffWhite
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

    var currentIndex by remember { mutableStateOf(0) }
    val currentArtwork = artworkList[currentIndex]

    val pagerState = rememberPagerState(pageCount = { artworkList.size })
    val coroutineScope = rememberCoroutineScope()

    LaunchedEffect(currentIndex) {
        if (pagerState.currentPage != currentIndex) {
            pagerState.animateScrollToPage(currentIndex)
        }
    }

    LaunchedEffect(pagerState.currentPage) {
        currentIndex = pagerState.currentPage
    }

    // Diseño adaptativo y relativo con BoxWithConstraints
    BoxWithConstraints(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        contentAlignment = Alignment.Center
    ) {
        val isLargeScreen = maxWidth > 600.dp
        val contentModifier = if (isLargeScreen) {
            Modifier
                .widthIn(max = 520.dp)
                .fillMaxHeight()
        } else {
            Modifier.fillMaxSize()
        }

        Column(
            modifier = contentModifier,
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            // Sección A: Contenedor de la Imagen con dimensiones relativas y peso flexible
            Column(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Surface(
                    modifier = Modifier
                        .fillMaxWidth(0.9f)
                        .aspectRatio(0.8f),
                    color = PaletteSand,
                    shape = MaterialTheme.shapes.medium,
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
                                .padding(20.dp),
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

            // Sección B: Contenedor de Metadata con alineación explícita para el texto
            Surface(
                modifier = Modifier.fillMaxWidth(0.95f),
                color = PaletteOchre,
                shape = MaterialTheme.shapes.medium,
                shadowElevation = 4.dp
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
                        fontWeight = FontWeight.Bold,
                        color = PaletteNearBlack,
                        textAlign = TextAlign.Start,
                        modifier = Modifier.fillMaxWidth()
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
                        color = PaletteOffWhite,
                        textAlign = TextAlign.Start,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Sección C: Botones de navegación distribuidos proporcionalmente
            Row(
                modifier = Modifier
                    .fillMaxWidth(0.95f)
                    .padding(bottom = 8.dp),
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
                    colors = ButtonDefaults.buttonColors(
                        containerColor = PaletteRust,
                        contentColor = PaletteOffWhite
                    ),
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
                    colors = ButtonDefaults.buttonColors(
                        containerColor = PalettePrimary,
                        contentColor = PaletteOffWhite
                    ),
                    modifier = Modifier
                        .weight(1f)
                        .padding(start = 8.dp)
                ) {
                    Text("Next")
                }
            }
        }
    }
}

@Preview(showBackground = true, device = "spec:width=1280dp,height=800dp,dpi=240")
@Preview(showBackground = true, device = "spec:width=411dp,height=891dp")
@Composable
fun ArtSpacePreview() {
    AppArtSpaceTheme {
        ArtSpaceApp()
    }
}
