package com.example.jetpackcomposelearning

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.jetpackcomposelearning.data.remote.AuthService
import com.example.jetpackcomposelearning.data.repository.AuthRepository
import com.example.jetpackcomposelearning.ui.login.LoginScreen
import com.example.jetpackcomposelearning.ui.login.LoginViewModel
import com.example.jetpackcomposelearning.ui.theme.JetpackComposeLearningTheme

private const val TAG = "MainActivity"

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Manual Dependency Injection for this example
        val authService = AuthService()
        val authRepository = AuthRepository(authService)
        val loginViewModel = LoginViewModel(authRepository)

        enableEdgeToEdge()
        setContent {
            JetpackComposeLearningTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    // To handle multiple elements in a Scaffold, use a layout like Column or Box.
                    // Column stacks elements vertically.
                    Column(modifier = Modifier.padding(innerPadding)) {
                        Greeting(
                            name = "Android",
                            modifier = Modifier.padding(16.dp)
                        )
                        
                        // The LoginScreen already contains its own Column with internal padding
                        LoginScreen(viewModel = loginViewModel)
                    }
                }
            }
        }

        Log.d(TAG, "onCreate: Activity started")
        
        // Note: This still runs on the main thread!
        // In a real app, you'd move this into a Coroutine in the ViewModel
        CalculationEngine.performCalculations("Hello World")
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier,
        fontSize = 30.sp,
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    JetpackComposeLearningTheme {
        Greeting("Android")
    }
}
