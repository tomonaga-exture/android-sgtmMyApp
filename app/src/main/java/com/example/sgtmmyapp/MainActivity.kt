package com.example.sgtmmyapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController  // 事前に gradle追加が必要
import com.example.sgtmmyapp.ui.theme.SgtmMyAppTheme
import com.google.firebase.Firebase
import com.google.firebase.analytics.FirebaseAnalytics
import com.google.firebase.analytics.analytics

class MainActivity : ComponentActivity() {

    private lateinit var firebaseAnalytics: FirebaseAnalytics

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {

            firebaseAnalytics = Firebase.analytics

            SgtmMyAppTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Box(
                        modifier = Modifier.fillMaxSize().padding(innerPadding),
                        contentAlignment = Alignment.Center
                    ) {
                        DisplayNav(firebaseAnalytics)
                    }
                }
            }
        }
    }
}

@Composable
fun DisplayNav(firebaseAnalytics: FirebaseAnalytics) {
    var navController = rememberNavController()

    // NavHostの作成
    NavHost(navController = navController, startDestination = "Top Screen") {
        composable(route = "Top Screen") {
            TopScreen(
                navController = navController,
                firebaseAnalytics = firebaseAnalytics
            )
        }

        composable(route = "Second Screen") {
            SecondScreen(
                navController = navController,
                firebaseAnalytics = firebaseAnalytics
            )
        }
    }
}

fun recordView(firebaseAnalytics: FirebaseAnalytics, screenName: String, screenClass: String) {
    val params = Bundle().apply {
        putString(FirebaseAnalytics.Param.SCREEN_NAME, screenName)
        putString(FirebaseAnalytics.Param.SCREEN_CLASS, screenClass)
    }

    firebaseAnalytics.logEvent(FirebaseAnalytics.Event.SCREEN_VIEW, params)
}

fun viewCart(firebaseAnalytics: FirebaseAnalytics) {
    val itemSocks = Bundle().apply {
        putString(FirebaseAnalytics.Param.ITEM_ID, "100")
        putString(FirebaseAnalytics.Param.ITEM_NAME, "socks")
        putLong(FirebaseAnalytics.Param.QUANTITY, 1)
        putDouble(FirebaseAnalytics.Param.PRICE, 200.0)
    }

    val itemBoots = Bundle().apply {
        putString(FirebaseAnalytics.Param.ITEM_ID, "200")
        putString(FirebaseAnalytics.Param.ITEM_NAME, "boots")
        putLong(FirebaseAnalytics.Param.QUANTITY, 1)
        putDouble(FirebaseAnalytics.Param.PRICE, 300.0)
    }

    val params = Bundle().apply {
        putString(FirebaseAnalytics.Param.CURRENCY, "JPY")
        putDouble(FirebaseAnalytics.Param.VALUE, 500.0)
        putParcelableArrayList(
            FirebaseAnalytics.Param.ITEMS,
            arrayListOf(itemSocks, itemBoots)
        )
    }

    firebaseAnalytics.logEvent(FirebaseAnalytics.Event.VIEW_CART, params)
}