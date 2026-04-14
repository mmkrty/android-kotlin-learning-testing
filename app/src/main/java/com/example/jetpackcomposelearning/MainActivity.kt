package com.example.jetpackcomposelearning

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.jetpackcomposelearning.ui.theme.JetpackComposeLearningTheme

private const val TAG = "MainActivity"

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            JetpackComposeLearningTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        name = "Android",
                        modifier = Modifier
                            .padding(innerPadding)
                    )
                }
            }
        }

        Log.d(TAG, "onCreate: Activity started")
        
        // Try changing this input to "error" to see how the debugger handles exceptions!
        performCalculations("Hello World")
    }

    private fun performCalculations(input: String) {
        Log.d(TAG, "Starting calculations for: $input")
        var accumulator = 0
        
        // 1. Breakpoint here: Observe the loop start
        for (char in input) {
            val charCode = char.code
            accumulator += charCode
            
            // 2. Conditional Breakpoint: Right-click a breakpoint here 
            // and set condition: char == 'e'
            if (char == 'e') {
                Log.i(TAG, "Found the letter 'e', adding bonus!")
                accumulator += 100
            }
            
            // 3. Watch: Keep an eye on 'accumulator' in the "Variables" tab
            Log.v(TAG, "Char: $char, Code: $charCode, Accumulator: $accumulator")
        }

        // 4. Exception Point: Set a breakpoint here and run with input "error"
        if (input == "error") {
            Log.e(TAG, "Simulation of a crash!")
            throw IllegalStateException("Testing Debugger with Exceptions")
        }

        val finalResult = (accumulator * 1.5).toInt()
        Log.i(TAG, "Final Result calculated: $finalResult")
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
        Greeting(
            "Android YoYo",
            modifier = Modifier
                .background(Color.LightGray)
                .padding(16.dp)
                .background(Color.Cyan)
                .padding(16.dp)
                .background(Color.Magenta)

        )
    }
}
