// File: ui/components/CustomButton.kt
package com.example.farmvest_mobile.ui.components


import androidx.compose.material3.Button          // ✅ Material 3 Button
import androidx.compose.material3.Text            // ✅ Material 3 Text
import androidx.compose.runtime.Composable
import android.util.Log


@Composable
fun CustomButton(
    text: String,
    onClick: () -> Unit
) {
    Button(onClick = onClick) {
        Text(text)
        Log.d("CustomButton", "Button clicked!")
    }
}
