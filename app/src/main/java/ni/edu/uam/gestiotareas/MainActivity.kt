package ni.edu.uam.gestiotareas

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import ni.edu.uam.gestiotareas.ui.MainScreen
import ni.edu.uam.gestiotareas.ui.theme.GestioTareasTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContent {
            GestioTareasTheme {
                MainScreen()
            }
        }
    }
}