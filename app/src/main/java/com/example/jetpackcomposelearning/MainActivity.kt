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

// Data class to see how objects look in the debugger
data class CharAnalysis(val character: Char, val code: Int, val isVowel: Boolean)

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
        
        performCalculations("Hello World")
    }

    private fun performCalculations(input: String) {
        Log.d(TAG, "Starting calculations for: $input")
        
        val analysisList = mutableListOf<CharAnalysis>()
        var accumulator = 0
        val vowels = setOf('a', 'e', 'i', 'o', 'u', 'A', 'E', 'I', 'O', 'U')

        for ((index, char) in input.withIndex()) {
            val charCode = char.code
            val isVowel = char in vowels
            
            // 1. Create an object: Good for seeing nested properties in debugger
            val info = CharAnalysis(char, charCode, isVowel)
            analysisList.add(info)
            
            accumulator += charCode
            if (isVowel) accumulator += 50
            
            // --- DEBUGGER EXERCISE: WATCHES ---
            // Set a breakpoint on the log line below. 
            // In the "Variables" tab, click the "+" (Add Watch) and try these expressions:
            // 1. accumulator / (index + 1)          <-- Calculate running average
            // 2. analysisList.size                  <-- See the list grow
            // 3. input.take(index + 1).uppercase()  <-- Transform current substring
            // 4. info.isVowel                       <-- Inspect object property
            
            Log.v(TAG, "Index: $index, Char: $char, Current Total: $accumulator")
        }

        if (input == "error") {
            throw IllegalStateException("Testing Debugger with Exceptions")
        }

        val finalResult = (accumulator * 1.5).toInt()
        Log.i(TAG, "Final Result: $finalResult")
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
