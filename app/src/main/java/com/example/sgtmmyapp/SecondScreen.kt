package com.example.sgtmmyapp

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.navigation.NavController
import com.google.firebase.analytics.FirebaseAnalytics

@Composable
fun SecondScreen(firebaseAnalytics: FirebaseAnalytics, navController: NavController) {
    Column {
        Button(onClick = { navController.navigate(("Top Screen")) }) {
            Text(text = "Go To Top Screen")
        }
    }
}