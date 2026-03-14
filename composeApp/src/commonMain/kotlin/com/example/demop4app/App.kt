package com.example.demop4app

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.demop4app.ui.TodoScreen

@Composable
@Preview
fun App() {
    MaterialTheme {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = MaterialTheme.colorScheme.background
        ) {
            // cara 1 counter stateful
//            CounterStateful()

//            var count by remember { mutableIntStateOf(0) }
//
//            CounterStateless(
//                count = count,
//                onIncrement = { count++ },
//                onDecrement = { count-- },
//                onReset = { count = 0 }
//            )
            TodoScreen()
        }

    }
}