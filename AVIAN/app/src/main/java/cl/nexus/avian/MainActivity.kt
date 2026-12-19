package cl.nexus.avian

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import cl.nexus.avian.core.common.Settings
import cl.nexus.avian.core.navigation.AvianApp
import cl.nexus.avian.core.theme.AvianTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Settings.init(this)
        setContent { AvianTheme { AvianApp() } }
    }
}
