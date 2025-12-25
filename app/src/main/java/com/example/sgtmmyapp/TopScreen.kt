package com.example.sgtmmyapp

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.navigation.NavController
import com.google.firebase.analytics.FirebaseAnalytics

@Composable
fun TopScreen(firebaseAnalytics: FirebaseAnalytics, navController: NavController) {
    Column {
        Text(text = "Hello Top Screen")
        Button(onClick = { navController.navigate("Second Screen") }) {
            Text(text = "Go To Second Screen")
        }
    }

    LaunchedEffect(key1 = true) {
//        sendEventToSGTM()
        sendEventToSGTM2()
//        recordView(firebaseAnalytics, "TopScreen", "HomeClass")
//        viewCart(firebaseAnalytics)
    }
}