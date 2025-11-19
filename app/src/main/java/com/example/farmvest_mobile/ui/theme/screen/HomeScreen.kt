package com.example.farmvest_mobile.ui.screen

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.farmvest_mobile.ui.components.CustomButton
import androidx.compose.material3.Text
import com.example.farmvest_mobile.viewmodel.HomeViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
@Composable
 fun HomeScreen(navController: NavController, viewModel: HomeViewModel = viewModel()) {
    Column(modifier = Modifier.padding(16.dp)) {
        Text(text="Homepage")
        CustomButton(text = "Go to Details") {
            navController.navigate("login")
            viewModel.onButtonClick()
        }
    }
}
