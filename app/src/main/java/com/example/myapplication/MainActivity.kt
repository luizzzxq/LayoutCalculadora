package com.example.myapplication

import android.R.attr.text
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TelaHome()
        }
    }
}

@Composable
fun TelaHome() {
    Column(
        verticalArrangement = Arrangement.Bottom,
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Gray)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight(0.25f)
                .background(Color.Black),
            contentAlignment = Alignment.CenterStart
        ) {
            Text(
                text = "0",
                color = Color.White,
                fontSize = 50.sp,
                modifier = Modifier.padding(start = 350.dp)
            )
        }



        Row(
            modifier = Modifier
                .padding(10.dp),
            horizontalArrangement = Arrangement.Start,
            verticalAlignment = Alignment.CenterVertically
        ) {
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .padding(10.dp),
            horizontalArrangement = Arrangement.Start,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(contentAlignment = Alignment.Center, modifier = Modifier.clip(RoundedCornerShape(8.dp)).fillMaxHeight().weight(1f).background(Color(0xFF2696BE))) { Text("7", color = Color.White, fontSize = 50.sp) }
            Spacer(modifier = Modifier.width(8.dp))
            Box(contentAlignment = Alignment.Center, modifier = Modifier.clip(RoundedCornerShape(8.dp)).fillMaxHeight().weight(1f).background(Color(0xFF2696BE))) { Text("8", color = Color.White, fontSize = 50.sp) }
            Spacer(modifier = Modifier.width(8.dp))
            Box(contentAlignment = Alignment.Center, modifier = Modifier.clip(RoundedCornerShape(8.dp)).fillMaxHeight().weight(1f).background(Color(0xFF2696BE))) { Text("9", color = Color.White, fontSize = 50.sp) }
            Spacer(modifier = Modifier.width(8.dp))
            Box(contentAlignment = Alignment.Center, modifier = Modifier.clip(RoundedCornerShape(8.dp)).fillMaxHeight().weight(1f).background(Color(0xFF2696BE))) { Text("/", color = Color.White, fontSize = 50.sp) }
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .padding(10.dp),
            horizontalArrangement = Arrangement.Start,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(contentAlignment = Alignment.Center, modifier = Modifier.clip(RoundedCornerShape(8.dp)).fillMaxHeight().weight(1f).background(Color(0xFF2696BE))) { Text("4", color = Color.White, fontSize = 50.sp) }
            Spacer(modifier = Modifier.width(8.dp))
            Box(contentAlignment = Alignment.Center, modifier = Modifier.clip(RoundedCornerShape(8.dp)).fillMaxHeight().weight(1f).background(Color(0xFF2696BE))) { Text("5", color = Color.White, fontSize = 50.sp) }
            Spacer(modifier = Modifier.width(8.dp))
            Box(contentAlignment = Alignment.Center, modifier = Modifier.clip(RoundedCornerShape(8.dp)).fillMaxHeight().weight(1f).background(Color(0xFF2696BE))) { Text("6", color = Color.White, fontSize = 50.sp) }
            Spacer(modifier = Modifier.width(8.dp))
            Box(contentAlignment = Alignment.Center, modifier = Modifier.clip(RoundedCornerShape(8.dp)).fillMaxHeight().weight(1f).background(Color(0xFF2696BE))) { Text("×", color = Color.White, fontSize = 50.sp) }
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .padding(10.dp),
            horizontalArrangement = Arrangement.Start,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(contentAlignment = Alignment.Center, modifier = Modifier.clip(RoundedCornerShape(8.dp)).fillMaxHeight().weight(1f).background(Color(0xFF2696BE))) { Text("1", color = Color.White, fontSize = 50.sp) }
            Spacer(modifier = Modifier.width(8.dp))
            Box(contentAlignment = Alignment.Center, modifier = Modifier.clip(RoundedCornerShape(8.dp)).fillMaxHeight().weight(1f).background(Color(0xFF2696BE))) { Text("2", color = Color.White, fontSize = 50.sp) }
            Spacer(modifier = Modifier.width(8.dp))
            Box(contentAlignment = Alignment.Center, modifier = Modifier.clip(RoundedCornerShape(8.dp)).fillMaxHeight().weight(1f).background(Color(0xFF2696BE))) { Text("3", color = Color.White, fontSize = 50.sp) }
            Spacer(modifier = Modifier.width(8.dp))
            Box(contentAlignment = Alignment.Center, modifier = Modifier.clip(RoundedCornerShape(8.dp)).fillMaxHeight().weight(1f).background(Color(0xFF2696BE))) { Text("-", color = Color.White, fontSize = 50.sp) }
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .padding(10.dp),
            horizontalArrangement = Arrangement.Start,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(contentAlignment = Alignment.Center, modifier = Modifier.clip(RoundedCornerShape(8.dp)).fillMaxHeight().weight(1f).background(Color(0xFF2696BE))) { Text("0", color = Color.White, fontSize = 50.sp) }
            Spacer(modifier = Modifier.width(8.dp))
            Box(contentAlignment = Alignment.Center, modifier = Modifier.clip(RoundedCornerShape(8.dp)).fillMaxHeight().weight(1f).background(Color(0xFF2696BE))) { Text(".", color = Color.White, fontSize = 50.sp) }
            Spacer(modifier = Modifier.width(8.dp))
            Box(contentAlignment = Alignment.Center, modifier = Modifier.clip(RoundedCornerShape(8.dp)).fillMaxHeight().weight(1f).background(Color(0xFF2696BE))) { Text("=", color = Color.White, fontSize = 50.sp) }
            Spacer(modifier = Modifier.width(8.dp))
            Box(contentAlignment = Alignment.Center, modifier = Modifier.clip(RoundedCornerShape(8.dp)).fillMaxHeight().weight(1f).background(Color(0xFF2696BE))) { Text("+", color = Color.White, fontSize = 50.sp) }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewHome() {
    TelaHome()
}