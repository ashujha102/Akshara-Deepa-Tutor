package com.example.akshara_deepatutor.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.akshara_deepatutor.ui.components.AppButton
import com.example.akshara_deepatutor.ui.theme.RoyalBlue
import com.example.akshara_deepatutor.ui.theme.TextGray

@Composable
fun LoginScreen(onLoginSuccess: () -> Unit) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
    ) {
        Text(
            text = "Welcome Back",
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold,
            color = RoyalBlue
        )
        Text(
            text = "Login to continue your learning journey",
            fontSize = 16.sp,
            color = TextGray,
            modifier = Modifier.padding(top = 8.dp, bottom = 32.dp)
        )

        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            label = { Text("Email or Mobile Number") },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = RoyalBlue,
                focusedLabelColor = RoyalBlue
            )
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = password,
            onValueChange = { password = it },
            label = { Text("Password") },
            visualTransformation = PasswordVisualTransformation(),
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = RoyalBlue,
                focusedLabelColor = RoyalBlue
            )
        )

        Spacer(modifier = Modifier.height(32.dp))

        AppButton(
            text = "Login",
            onClick = onLoginSuccess
        )

        Spacer(modifier = Modifier.height(16.dp))

        TextButton(onClick = { /* Handle Signup */ }) {
            Text(
                text = "Don't have an account? Sign Up",
                color = RoyalBlue,
                fontWeight = FontWeight.Medium
            )
        }
    }
}
