package com.example.dailyzen_sdg3

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MaterialTheme {
                DailyZenApp()
            }
        }
    }
}

@Composable
fun DailyZenApp() {
    Surface(modifier = Modifier.fillMaxSize()) {
        HomeScreen()
    }
}

@Composable
fun HomeScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF9F9F9))
            .verticalScroll(rememberScrollState()) // ✅ SCROLLABLE
            .padding(16.dp)
    ) {

        // 🔝 HEADER
        Row(verticalAlignment = Alignment.CenterVertically) {
            Column {
                Text("DailyZen", fontSize = 26.sp, fontWeight = FontWeight.Bold)
                Text("Good Morning ☀️", fontSize = 14.sp, color = Color.Gray)
            }

            Spacer(modifier = Modifier.weight(1f))

            Box(
                modifier = Modifier
                    .background(Color(0xFF4CAF50), RoundedCornerShape(20.dp))
                    .padding(horizontal = 14.dp, vertical = 6.dp)
            ) {
                Text("Upgrade", color = Color.White)
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // 📋 TITLE
        Row {
            Text("Your Plan Today", fontSize = 18.sp, fontWeight = FontWeight.SemiBold)
            Spacer(modifier = Modifier.weight(1f))
            Text("Show All", color = Color.Gray)
        }

        Spacer(modifier = Modifier.height(14.dp))

        // 🟦 MAIN CARD
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    brush = Brush.horizontalGradient(
                        listOf(Color(0xFF42A5F5), Color(0xFF1E88E5))
                    ),
                    shape = RoundedCornerShape(24.dp)
                )
                .padding(16.dp)
        ) {

            Text(
                text = "3 min",
                color = Color.White,
                fontSize = 12.sp,
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .background(
                        Color.White.copy(alpha = 0.3f),
                        RoundedCornerShape(12.dp)
                    )
                    .padding(horizontal = 8.dp, vertical = 4.dp)
            )

            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("📘", fontSize = 28.sp)
                Spacer(modifier = Modifier.width(12.dp))

                Column {
                    Text("Daily Reading", color = Color.White, fontWeight = FontWeight.Bold)
                    Text("Improve your knowledge", color = Color.White.copy(0.85f))
                }
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        // ⚪ SMALL CARDS
        SmallCard("💧", "Hydrate Now", "Tap to complete")
        SmallCard("🧘", "Quick Stretch", "Stay flexible")
        SmallCard("😴", "Sleep Well", "Rest your body")

        Spacer(modifier = Modifier.height(20.dp))

        // 📊 PROGRESS SECTION
        Text("Your Progress", fontSize = 18.sp, fontWeight = FontWeight.SemiBold)
        Spacer(modifier = Modifier.height(10.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            ProgressCard("Steps", "3,200 👣")
            ProgressCard("Sleep", "7h 😴")
        }

        Spacer(modifier = Modifier.height(20.dp))

        // 🌅 DAILY BOOST
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(180.dp)
                .background(
                    brush = Brush.verticalGradient(
                        listOf(Color(0xFF2196F3), Color(0xFF26C6DA))
                    ),
                    shape = RoundedCornerShape(24.dp)
                )
                .padding(16.dp)
        ) {
            Column {
                Text("Daily Boost", color = Color.White, fontWeight = FontWeight.Bold)

                Spacer(modifier = Modifier.height(12.dp))

                Box(
                    modifier = Modifier
                        .background(Color.White, RoundedCornerShape(20.dp))
                        .padding(horizontal = 16.dp, vertical = 10.dp)
                ) {
                    Text("Stay Active 🏃")
                }

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    "Keep going! You're doing great 💪",
                    color = Color.White.copy(alpha = 0.8f),
                    fontSize = 12.sp
                )
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // 🔥 ROUTINES
        Text("Your Routines", fontSize = 18.sp, fontWeight = FontWeight.SemiBold)
        Spacer(modifier = Modifier.height(10.dp))

        RoutineCard("Morning Routine 🌅")
        RoutineCard("Evening Routine 🌙")

        Spacer(modifier = Modifier.height(20.dp))

        // 🌐 EXPLORE
        Text("Explore", fontSize = 18.sp, fontWeight = FontWeight.SemiBold)
        Spacer(modifier = Modifier.height(10.dp))

        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            ExploreCard("Focus 🧠")
            ExploreCard("Relax 🌊")
        }

        Spacer(modifier = Modifier.height(20.dp))

        // ✍️ REFLECTION
        Text("Reflect on your day", fontSize = 18.sp, fontWeight = FontWeight.SemiBold)
        Spacer(modifier = Modifier.height(10.dp))

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color.White, RoundedCornerShape(16.dp))
                .padding(16.dp)
        ) {
            Text("Write your thoughts ✍️")
        }

        Spacer(modifier = Modifier.height(80.dp))

        // 🔻 NAV BAR
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceAround
        ) {
            NavItem("🏠", "Home", true)
            NavItem("📊", "Progress", false)
            NavItem("⭐", "Goals", false)
        }
    }
}

// ---------- COMPONENTS ----------

@Composable
fun SmallCard(icon: String, title: String, subtitle: String) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp)
            .background(Color(0xFFF1F1F1), RoundedCornerShape(18.dp))
            .padding(14.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(icon, fontSize = 20.sp)
            Spacer(modifier = Modifier.width(10.dp))

            Column {
                Text(title, fontWeight = FontWeight.SemiBold)
                Text(subtitle, color = Color.Gray)
            }
        }
    }
}

@Composable
fun ProgressCard(title: String, value: String) {
    Box(
        modifier = Modifier
            .width(150.dp)
            .background(Color.White, RoundedCornerShape(16.dp))
            .padding(16.dp)
    ) {
        Column {
            Text(title, color = Color.Gray)
            Text(value, fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
fun RoutineCard(title: String) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp)
            .background(
                brush = Brush.horizontalGradient(
                    listOf(Color(0xFF42A5F5), Color(0xFF1E88E5))
                ),
                shape = RoundedCornerShape(20.dp)
            )
            .padding(16.dp)
    ) {
        Text(title, color = Color.White, fontWeight = FontWeight.Bold)
    }
}

@Composable
fun ExploreCard(title: String) {
    Box(
        modifier = Modifier
            .width(150.dp)
            .height(120.dp)
            .background(
                brush = Brush.verticalGradient(
                    listOf(Color(0xFF64B5F6), Color(0xFF1E88E5))
                ),
                shape = RoundedCornerShape(20.dp)
            )
            .padding(12.dp)
    ) {
        Text(title, color = Color.White, fontWeight = FontWeight.Bold)
    }
}

@Composable
fun NavItem(icon: String, label: String, isSelected: Boolean) {
    val color = if (isSelected) Color(0xFF1E88E5) else Color.Gray

    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(icon, fontSize = 20.sp, color = color)
        Text(label, fontSize = 12.sp, color = color)
    }
}