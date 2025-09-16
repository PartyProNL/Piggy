package me.partypronl.piggy

import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.ui.Modifier
import androidx.fragment.app.FragmentActivity
import me.partypronl.piggy.navigation.RootNavHost
import me.partypronl.piggy.ui.theme.PiggyTheme
import org.koin.androidx.compose.KoinAndroidContext

class MainActivity : FragmentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PiggyTheme(
                dynamicColor = false,
                darkTheme = false,
            ) {
                KoinAndroidContext {
                    RootNavHost(modifier = Modifier.fillMaxSize())
                }
            }
        }
    }
}
