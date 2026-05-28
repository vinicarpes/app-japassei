package br.com.vinicarpes.japassei

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import br.com.vinicarpes.designsystem.theme.JaPasseiTheme
import br.com.vinicarpes.home.ui.ExamInfo
import br.com.vinicarpes.home.ui.HomeScreen
import br.com.vinicarpes.home.ui.HomeState

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            JaPasseiTheme(darkTheme = true) {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    HomeScreen(
                        modifier = Modifier.padding(innerPadding),
                        state = HomeState(examInfo = ExamInfo("15 jun", "13:00", "Florianópolis")),
                    )
                }
            }
        }
    }
}
