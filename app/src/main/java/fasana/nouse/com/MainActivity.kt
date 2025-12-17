package fasana.nouse.com

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.core.*
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowLeft
import androidx.compose.material.icons.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.scale
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import fasana.nouse.com.R
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import java.net.HttpURLConnection
import java.net.URL
import kotlin.random.Random

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    ControlButtons()
                }
            }
        }
    }
}

@Composable
fun ControlButtons(modifier: Modifier = Modifier) {
    // Animated background gradient
    val infiniteTransition = rememberInfiniteTransition(label = "background")
    val offsetX by infiniteTransition.animateFloat(
        initialValue = -500f,
        targetValue = 1500f,
        animationSpec = infiniteRepeatable(
            animation = tween(20000, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "offsetX"
    )

    var showLogo by remember { mutableStateOf(false) }
    var showTitle by remember { mutableStateOf(false) }
    var showControls by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        showLogo = true
        delay(300)
        showTitle = true
        delay(300)
        showControls = true
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(
                Brush.linearGradient(
                    colors = listOf(
                        Color(0xFFFFF59D),
                        Color(0xFFFFD54F),
                        Color(0xFFFFB300)
                    ),
                    start = androidx.compose.ui.geometry.Offset(offsetX, 0f),
                    end = androidx.compose.ui.geometry.Offset(offsetX + 1000f, 1000f)
                )
            )
    ) {
        // Logo and Title Section
        Column(
            modifier = Modifier
                .align(Alignment.TopCenter)
                .padding(top = 100.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            AnimatedLogo(isVisible = showLogo)
            Spacer(modifier = Modifier.height(16.dp))
            AnimatedTitle(isVisible = showTitle)
        }

        // Control Buttons Section
        Box(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 48.dp)
        ) {
            ControlPad(isVisible = showControls)
        }
    }
}

@Composable
fun AnimatedLogo(isVisible: Boolean) {
    val scale by animateFloatAsState(
        targetValue = if (isVisible) 1f else 0f,
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioMediumBouncy,
            stiffness = Spring.StiffnessVeryLow
        ),
        label = "logoScale"
    )

    val infinitePulse = rememberInfiniteTransition(label = "pulse")
    val pulse by infinitePulse.animateFloat(
        initialValue = 1f,
        targetValue = 1.05f,
        animationSpec = infiniteRepeatable(
            animation = tween(1500, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "pulse"
    )
    val rotation by infinitePulse.animateFloat(
        initialValue = -10f,
        targetValue = 10f,
        animationSpec = infiniteRepeatable(
            animation = tween(5000, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "rotation"
    )

    Surface(
        modifier = Modifier
            .size(255.dp)
            .scale(scale * pulse)
            .graphicsLayer {
                rotationZ = rotation
            }
            .shadow(24.dp, CircleShape),
        shape = CircleShape,
        color = Color.Transparent
    ) {
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier.padding(20.dp)
        ) {
            Image(
                painter = painterResource(id = R.drawable.logo),
                contentDescription = "Logo",
                modifier = Modifier.fillMaxSize()
            )
        }
    }
}

@Composable
fun AnimatedTitle(isVisible: Boolean) {
    val titleOffsetY by animateDpAsState(
        targetValue = if (isVisible) 0.dp else (-50).dp,
        animationSpec = spring(dampingRatio = 0.6f, stiffness = 100f),
        label = "titleOffsetY"
    )
    val titleAlpha by animateFloatAsState(
        targetValue = if (isVisible) 1f else 0f,
        animationSpec = tween(durationMillis = 500),
        label = "titleAlpha"
    )

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .offset(y = titleOffsetY)
            .alpha(titleAlpha)
    ) {
        Text(
            text = "Welcome To",
            fontSize = 45.sp,
            fontWeight = FontWeight.Bold,
            fontFamily = FontFamily.Serif,
            color = Color(0xFF4E342E),
            textAlign = TextAlign.Center,
            modifier = Modifier
                .padding(horizontal = 24.dp)
                .shadow(4.dp)
        )
        Text(
            text = "FASANA",
            fontSize = 78.sp,
            fontWeight = FontWeight.ExtraBold,
            fontFamily = FontFamily.Serif,
            color = Color(0xFF4E342E),
            textAlign = TextAlign.Center,
            modifier = Modifier
                .padding(horizontal = 24.dp)
                .shadow(8.dp)
        )
    }
}

@Composable
fun ControlPad(isVisible: Boolean) {
    val scale by animateFloatAsState(
        targetValue = if (isVisible) 1f else 0f,
        animationSpec = spring(dampingRatio = 0.5f, stiffness = 50f),
        label = "controlPadScale"
    )

    Box(modifier = Modifier.size(220.dp).scale(scale)) {
        Surface(
            modifier = Modifier
                .size(80.dp)
                .align(Alignment.Center),
            shape = CircleShape,
            color = Color.White.copy(alpha = 0.1f)
        ) {}

        DirectionButton(
            icon = Icons.Default.KeyboardArrowUp,
            description = "Forward",
            modifier = Modifier.align(Alignment.TopCenter)
        )

        DirectionButton(
            icon = Icons.Default.KeyboardArrowLeft,
            description = "Left",
            modifier = Modifier.align(Alignment.CenterStart)
        )

        DirectionButton(
            icon = Icons.Default.KeyboardArrowRight,
            description = "Right",
            modifier = Modifier.align(Alignment.CenterEnd)
        )

        DirectionButton(
            icon = Icons.Default.KeyboardArrowDown,
            description = "Back",
            modifier = Modifier.align(Alignment.BottomCenter)
        )
    }
}

@Composable
fun DirectionButton(
    icon: ImageVector,
    description: String,
    modifier: Modifier = Modifier
) {
    var isPressed by remember { mutableStateOf(false) }

    val scale by animateFloatAsState(
        targetValue = if (isPressed) 0.85f else 1f,
        animationSpec = spring(dampingRatio = 0.4f, stiffness = 500f),
        label = "buttonScale"
    )

    val elevation by animateDpAsState(
        targetValue = if (isPressed) 4.dp else 12.dp,
        animationSpec = tween(100),
        label = "buttonElevation"
    )

    val infiniteFloat = rememberInfiniteTransition(label = "float")
    val floatOffset by infiniteFloat.animateFloat(
        initialValue = -6f,
        targetValue = 6f,
        animationSpec = infiniteRepeatable(
            animation = tween(
                durationMillis = Random.nextInt(2000, 4000),
                easing = FastOutSlowInEasing
            ),
            repeatMode = RepeatMode.Reverse
        ),
        label = "float"
    )

    val ESP_IP = "192.168.137.6" // Replace with your ESP32 IP

    FloatingActionButton(
        onClick = {
            isPressed = true
        },
        modifier = modifier
            .size(70.dp)
            .scale(scale)
            .graphicsLayer { translationY = floatOffset }
            .shadow(elevation, CircleShape),
        containerColor = Color.White,
        contentColor = Color(0xFF0d47a1)
    ) {
        Icon(
            imageVector = icon,
            contentDescription = description,
            modifier = Modifier.size(32.dp)
        )
    }

    LaunchedEffect(isPressed) {
        if (isPressed) {
            CoroutineScope(Dispatchers.IO).launch {
                sendEspCommand(ESP_IP, description)
            }
            delay(150)
            isPressed = false
        }
    }
}

suspend fun sendEspCommand(espIp: String, description: String) {
    val cmd = when (description.lowercase()) {
        "forward" -> "up"
        "back" -> "down"
        "left" -> "left"
        "right" -> "right"
        else -> ""
    }
    if (cmd.isEmpty()) return

    try {
        val url = URL("http://$espIp/$cmd")
        with(url.openConnection() as HttpURLConnection) {
            requestMethod = "GET"
            connectTimeout = 3000
            readTimeout = 3000
            inputStream
            disconnect()
        }
    } catch (e: Exception) {
        e.printStackTrace()
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    MaterialTheme {
        ControlButtons()
    }
}
