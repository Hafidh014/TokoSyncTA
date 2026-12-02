package com.example.tokosync

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.tokosync.navigation.AppNavigation
import com.example.tokosync.ui.theme.TokoSyncTheme

/** Entry point aplikasi yang menyiapkan tema dan navigasi utama. */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            TokoSyncTheme {
                AppNavigation()
            }
        }
    }
}
