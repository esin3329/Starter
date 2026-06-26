package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.MyApplicationTheme
import kotlinx.coroutines.delay
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class MainActivity : ComponentActivity() {
  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    enableEdgeToEdge()
    setContent {
      MyApplicationTheme {
        Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
          Greeting(
            name = "World",
            modifier = Modifier
              .fillMaxSize()
              .padding(innerPadding)
          )
        }
      }
    }
  }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
  var userName by remember { mutableStateOf("") }
  val displayName = if (userName.trim().isEmpty()) name else userName

  // Animation states
  var visible by remember { mutableStateOf(false) }
  LaunchedEffect(Unit) {
    visible = true
  }

  // Live Clock state
  var currentTime by remember { mutableStateOf("") }
  LaunchedEffect(Unit) {
    val formatter = SimpleDateFormat("HH:mm:ss", Locale.getDefault())
    while (true) {
      currentTime = formatter.format(Date())
      delay(1000)
    }
  }

  // Premium cosmic background brush
  val bgGradient = Brush.verticalGradient(
    colors = listOf(
      Color(0xFF0F0C1B), // Dark Purple
      Color(0xFF0A0712), // Deep Indigo
      Color(0xFF040408)  // Near Black
    )
  )

  // Card accent brush
  val accentGradient = Brush.horizontalGradient(
    colors = listOf(
      Color(0xFFD0BCFF), // Light Purple
      Color(0xFFF0B3D2)  // Soft Pink
    )
  )

  Box(
    modifier = modifier
      .background(bgGradient)
      .fillMaxSize()
      .padding(24.dp),
    contentAlignment = Alignment.Center
  ) {
    AnimatedVisibility(
      visible = visible,
      enter = fadeIn(animationSpec = tween(1000)) + slideInVertically(
        initialOffsetY = { 60 },
        animationSpec = tween(1000)
      )
    ) {
      Column(
        modifier = Modifier
          .fillMaxWidth()
          .widthIn(max = 480.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(28.dp)
      ) {
        // Upper Decorative Accent (Badge)
        Box(
          modifier = Modifier
            .clip(RoundedCornerShape(100.dp))
            .background(Color(0xFF1C1A30))
            .padding(horizontal = 16.dp, vertical = 6.dp)
            .border(1.dp, Color(0xFFD0BCFF).copy(alpha = 0.2f), RoundedCornerShape(100.dp))
        ) {
          Text(
            text = "SYSTEM READY • EST. 2026",
            style = TextStyle(
              fontSize = 11.sp,
              fontWeight = FontWeight.SemiBold,
              fontFamily = FontFamily.Monospace,
              color = Color(0xFFD0BCFF).copy(alpha = 0.8f),
              letterSpacing = 1.5.sp
            )
          )
        }

        // Beautiful glass-like main card
        Card(
          modifier = Modifier
            .fillMaxWidth()
            .testTag("greeting_card"),
          shape = RoundedCornerShape(24.dp),
          colors = CardDefaults.cardColors(
            containerColor = Color(0xFF161524).copy(alpha = 0.65f)
          ),
          border = androidx.compose.foundation.BorderStroke(
            1.dp,
            Color.White.copy(alpha = 0.08f)
          )
        ) {
          Column(
            modifier = Modifier
              .fillMaxWidth()
              .padding(horizontal = 24.dp, vertical = 36.dp),
            horizontalAlignment = Alignment.CenterHorizontally
          ) {
            // Elegant tracking display header
            Text(
              text = "HELLO,",
              style = TextStyle(
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                fontFamily = FontFamily.SansSerif,
                color = Color.White.copy(alpha = 0.4f),
                letterSpacing = 6.sp
              )
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Large, premium typography for the recipient's name
            Text(
              text = displayName.uppercase(),
              style = TextStyle(
                fontSize = 42.sp,
                fontWeight = FontWeight.ExtraBold,
                fontFamily = FontFamily.SansSerif,
                color = Color.White,
                textAlign = TextAlign.Center,
                letterSpacing = 1.5.sp,
                lineHeight = 48.sp
              ),
              modifier = Modifier.testTag("display_name_text")
            )

            Spacer(modifier = Modifier.height(24.dp))

            // Divider
            Box(
              modifier = Modifier
                .fillMaxWidth(0.2f)
                .height(2.dp)
                .background(accentGradient)
            )

            Spacer(modifier = Modifier.height(24.dp))

            // Subtitle
            Text(
              text = "Welcome to your newly compiled Android application. Powered by Jetpack Compose and Material 3.",
              style = TextStyle(
                fontSize = 14.sp,
                fontWeight = FontWeight.Normal,
                fontFamily = FontFamily.SansSerif,
                color = Color.White.copy(alpha = 0.6f),
                textAlign = TextAlign.Center,
                lineHeight = 22.sp
              ),
              modifier = Modifier.padding(horizontal = 8.dp)
            )

            if (currentTime.isNotEmpty()) {
              Spacer(modifier = Modifier.height(28.dp))
              // Display Live clock with monospace styling
              Text(
                text = currentTime,
                style = TextStyle(
                  fontSize = 13.sp,
                  fontWeight = FontWeight.Medium,
                  fontFamily = FontFamily.Monospace,
                  color = Color(0xFFEFB8C8),
                  letterSpacing = 1.sp
                ),
                modifier = Modifier.testTag("live_clock")
              )
            }
          }
        }

        // Elegant interactive Input card to personalize the greeting
        Card(
          modifier = Modifier.fillMaxWidth(),
          shape = RoundedCornerShape(20.dp),
          colors = CardDefaults.cardColors(
            containerColor = Color(0xFF12101F).copy(alpha = 0.8f)
          ),
          border = androidx.compose.foundation.BorderStroke(
            1.dp,
            Color.White.copy(alpha = 0.05f)
          )
        ) {
          Column(
            modifier = Modifier
              .fillMaxWidth()
              .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(10.dp)
          ) {
            Text(
              text = "PERSONALIZATION ENGINE",
              style = TextStyle(
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White.copy(alpha = 0.5f),
                letterSpacing = 1.2.sp
              ),
              modifier = Modifier.fillMaxWidth(),
              textAlign = TextAlign.Start
            )

            OutlinedTextField(
              value = userName,
              onValueChange = { userName = it },
              placeholder = {
                Text(
                  text = "Type your name...",
                  color = Color.White.copy(alpha = 0.3f)
                )
              },
              leadingIcon = {
                Icon(
                  imageVector = Icons.Default.Person,
                  contentDescription = "User Icon",
                  tint = Color(0xFFD0BCFF)
                )
              },
              singleLine = true,
              shape = RoundedCornerShape(12.dp),
              colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = Color.White,
                unfocusedTextColor = Color.White,
                focusedBorderColor = Color(0xFFD0BCFF),
                unfocusedBorderColor = Color.White.copy(alpha = 0.15f),
                cursorColor = Color(0xFFD0BCFF)
              ),
              modifier = Modifier
                .fillMaxWidth()
                .testTag("name_input_field")
            )
          }
        }

        // Small footer
        Row(
          horizontalArrangement = Arrangement.Center,
          verticalAlignment = Alignment.CenterVertically,
          modifier = Modifier.alpha(0.5f)
        ) {
          Text(
            text = "Crafted with ",
            fontSize = 12.sp,
            color = Color.White
          )
          Icon(
            imageVector = Icons.Default.Favorite,
            contentDescription = "Love",
            tint = Color(0xFFEFB8C8),
            modifier = Modifier.size(14.dp)
          )
          Text(
            text = " on AI Studio",
            fontSize = 12.sp,
            color = Color.White
          )
        }
      }
    }
  }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
  MyApplicationTheme {
    Greeting("Android")
  }
}
