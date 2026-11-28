package com.potatotube.kids

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.focusable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.VideoLibrary
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Red = Color(0xFFFF0033)
private val Ink = Color(0xFF0F0F0F)
private val Grey = Color(0xFF606060)
private val Soft = Color(0xFFF2F2F2)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { PotatoTubeTvApp() }
    }
}

private data class Video(val title: String, val category: String, val emoji: String, val a: Color, val b: Color, val duration: String)

private val demoVideos = listOf(
    Video("Amazing Animals", "Animals & Nature", "🦁", Color(0xFFFFD28A), Color(0xFFEF9D64), "12:40"),
    Video("Learn Colours", "Learning", "🎨", Color(0xFFB8E4FF), Color(0xFF6CB8E8), "08:15"),
    Video("Sing Along", "Songs & Rhymes", "🎵", Color(0xFFFFC5D8), Color(0xFFE98BA9), "15:02"),
    Video("Little Storytime", "Stories", "📚", Color(0xFFD9D0FF), Color(0xFF9D8CE8), "09:30"),
    Video("Move Your Body", "Movement & Exercise", "🚲", Color(0xFFC9E9B8), Color(0xFF75BD76), "06:50"),
    Video("Outdoor Explorers", "Outdoor Adventures", "🌳", Color(0xFFFFE69B), Color(0xFFE8B74F), "11:22")
)

@Composable
private fun PotatoTubeTvApp() {
    var nav by remember { mutableStateOf("Home") }
    var playing by remember { mutableStateOf<Video?>(null) }
    MaterialTheme {
        if (playing != null) {
            PlayerPlaceholder(playing!!) { playing = null }
        } else {
            Row(Modifier.fillMaxSize().background(Color.White).padding(start = 28.dp, top = 22.dp, end = 32.dp, bottom = 18.dp)) {
                Column(Modifier.width(112.dp).fillMaxHeight(), horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("🥔", fontSize = 34.sp)
                    Text("POTATO", color = Red, fontSize = 11.sp, fontWeight = FontWeight.Black, letterSpacing = 1.5.sp)
                    Spacer(Modifier.height(22.dp))
                    TvNavItem("Home", nav == "Home", { nav = it })
                    TvNavItem("Search", nav == "Search", { nav = it })
                    TvNavItem("Library", nav == "Library", { nav = it })
                    TvNavItem("Favourites", nav == "Favourites", { nav = it })
                    Spacer(Modifier.weight(1f))
                    Text("KIDS", color = Grey, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                }
                Spacer(Modifier.width(30.dp))
                if (nav == "Search") {
                    Column(Modifier.fillMaxSize(), verticalArrangement = Arrangement.Center, horizontalAlignment = Alignment.CenterHorizontally) {
                        Icon(Icons.Default.Search, null, tint = Red, modifier = Modifier.size(56.dp))
                        Text("Search your videos", color = Ink, fontSize = 28.sp, fontWeight = FontWeight.Bold)
                        Text("Only your approved Kids library will be searched.", color = Grey)
                    }
                } else {
                    TvHome { playing = it }
                }
            }
        }
    }
}

@Composable
private fun TvNavItem(label: String, active: Boolean, onSelect: (String) -> Unit) {
    var focused by remember { mutableStateOf(false) }
    val icon = when (label) {
        "Home" -> Icons.Default.Home
        "Search" -> Icons.Default.Search
        "Library" -> Icons.Default.VideoLibrary
        else -> Icons.Default.Favorite
    }
    Column(
        Modifier.fillMaxWidth().padding(vertical = 5.dp).clip(RoundedCornerShape(16.dp))
            .background(if (active) Color(0xFFFFE8EC) else Color.Transparent)
            .border(if (focused) 2.dp else 0.dp, if (focused) Red else Color.Transparent, RoundedCornerShape(16.dp))
            .onFocusChanged { focused = it.isFocused }.clickable { onSelect(label) }.focusable()
            .padding(vertical = 12.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(icon, contentDescription = label, tint = if (active) Red else Ink, modifier = Modifier.size(25.dp))
        Text(label, color = if (active) Red else Ink, fontSize = 12.sp, fontWeight = FontWeight.Medium)
    }
}

@Composable
private fun TvHome(onPlay: (Video) -> Unit) {
    LazyColumn(Modifier.fillMaxSize(), verticalArrangement = Arrangement.spacedBy(22.dp), contentPadding = PaddingValues(bottom = 26.dp)) {
        item {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("Home", color = Ink, fontSize = 28.sp, fontWeight = FontWeight.ExtraBold)
                Spacer(Modifier.weight(1f))
                Surface(color = Soft, shape = RoundedCornerShape(30.dp)) {
                    Text("Your Kids Library", color = Ink, fontSize = 13.sp, modifier = Modifier.padding(horizontal = 16.dp, vertical = 9.dp))
                }
            }
        }
        item { Featured(demoVideos.first(), onPlay = { onPlay(demoVideos.first()) }) }
        item { Shelf("Continue Watching", demoVideos.take(3), onPlay) }
        item { Shelf("Recently Added", demoVideos.drop(2).reversed(), onPlay) }
        item { Shelf("Favourite Shows", demoVideos.takeLast(3), onPlay) }
    }
}

@Composable
private fun Featured(video: Video, onPlay: () -> Unit) {
    var focused by remember { mutableStateOf(false) }
    Row(
        Modifier.fillMaxWidth().height(214.dp).clip(RoundedCornerShape(22.dp))
            .background(Brush.horizontalGradient(listOf(video.a, video.b, Color(0xFFFFF1E5))))
            .border(if (focused) 3.dp else 1.dp, if (focused) Red else Color(0xFFE5E5E5), RoundedCornerShape(22.dp))
            .onFocusChanged { focused = it.isFocused }.clickable { onPlay() }.focusable().padding(25.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(Modifier.weight(1f)) {
            Text("FEATURED FOR YOU", color = Color(0xFF633D2A), fontSize = 11.sp, fontWeight = FontWeight.ExtraBold, letterSpacing = 1.2.sp)
            Spacer(Modifier.height(8.dp))
            Text(video.title, color = Ink, fontSize = 29.sp, fontWeight = FontWeight.ExtraBold)
            Text(video.category, color = Color(0xFF4D4D4D), fontSize = 14.sp)
            Spacer(Modifier.height(14.dp))
            Surface(color = Red, shape = RoundedCornerShape(8.dp)) {
                Text("▶  Play", color = Color.White, fontWeight = FontWeight.Bold, modifier = Modifier.padding(horizontal = 18.dp, vertical = 9.dp))
            }
        }
        Text(video.emoji, fontSize = 90.sp, modifier = Modifier.padding(horizontal = 26.dp))
    }
}

@Composable
private fun Shelf(title: String, videos: List<Video>, onPlay: (Video) -> Unit) {
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Text(title, color = Ink, fontSize = 19.sp, fontWeight = FontWeight.Bold)
        LazyRow(horizontalArrangement = Arrangement.spacedBy(15.dp)) {
            items(videos) { video ->
                var focused by remember { mutableStateOf(false) }
                Column(Modifier.width(218.dp).clip(RoundedCornerShape(14.dp))
                    .border(if (focused) 3.dp else 1.dp, if (focused) Red else Color.Transparent, RoundedCornerShape(14.dp))
                    .onFocusChanged { focused = it.isFocused }.clickable { onPlay(video) }.focusable().padding(4.dp)) {
                    Box(Modifier.fillMaxWidth().height(122.dp).clip(RoundedCornerShape(11.dp))
                        .background(Brush.linearGradient(listOf(video.a, video.b))), contentAlignment = Alignment.Center) {
                        Text(video.emoji, fontSize = 52.sp)
                        Surface(color = Color(0xCC111111), shape = RoundedCornerShape(5.dp), modifier = Modifier.align(Alignment.BottomEnd).padding(7.dp)) {
                            Text(video.duration, color = Color.White, fontSize = 10.sp, modifier = Modifier.padding(horizontal = 5.dp, vertical = 3.dp))
                        }
                    }
                    Text(video.title, color = Ink, fontSize = 14.sp, fontWeight = FontWeight.Bold, maxLines = 1, modifier = Modifier.padding(start = 5.dp, top = 7.dp))
                    Text(video.category, color = Grey, fontSize = 11.sp, maxLines = 1, modifier = Modifier.padding(start = 5.dp, bottom = 5.dp, top = 2.dp))
                }
            }
        }
    }
}

@Composable
private fun PlayerPlaceholder(video: Video, onBack: () -> Unit) {
    Column(Modifier.fillMaxSize().background(Color(0xFF0F0F0F)).padding(30.dp),
        verticalArrangement = Arrangement.Center, horizontalAlignment = Alignment.CenterHorizontally) {
        Text(video.emoji, fontSize = 76.sp)
        Spacer(Modifier.height(14.dp))
        Text(video.title, color = Color.White, fontSize = 27.sp, fontWeight = FontWeight.Bold)
        Text("Jellyfin playback is the next integration milestone.", color = Color.LightGray, fontSize = 14.sp)
        Spacer(Modifier.height(24.dp))
        Text("‹  Back to Home", color = Color.White, modifier = Modifier.clickable { onBack() }.padding(12.dp))
    }
}
