
package com.example.module3practice

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.material3.windowsizeclass.ExperimentalMaterial3WindowSizeClassApi
import androidx.compose.material3.windowsizeclass.calculateWindowSizeClass
import com.example.module3practice.presentation.navigation.PracticeApp
import com.example.module3practice.presentation.viewmodel.CounterViewModel
import com.example.module3practice.presentation.viewmodel.TodoViewModel
import com.example.module3practice.ui.theme.Module3Theme

class MainActivity : ComponentActivity() {

    private val counterViewModel: CounterViewModel by viewModels()

    private val todoViewModel: TodoViewModel by viewModels {
        TodoViewModel.factory(applicationContext)
    }

    @OptIn(ExperimentalMaterial3WindowSizeClassApi::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d(TAG, "onCreate")

        setContent {
            val windowSizeClass = calculateWindowSizeClass(this@MainActivity)

            Module3Theme {
                PracticeApp(
                    windowSize = windowSizeClass.widthSizeClass,
                    counterViewModel = counterViewModel,
                    todoViewModel = todoViewModel
                )
            }
        }
    }

    override fun onStart() {
        super.onStart()
        Log.d(TAG, "onStart")
    }

    override fun onResume() {
        super.onResume()
        Log.d(TAG, "onResume")
    }

    override fun onPause() {
        Log.d(TAG, "onPause")
        super.onPause()
    }

    override fun onStop() {
        Log.d(TAG, "onStop")
        super.onStop()
    }

    override fun onDestroy() {
        Log.d(TAG, "onDestroy")
        super.onDestroy()
    }

    companion object {
        private const val TAG = "Module3Lifecycle"
    }
}
