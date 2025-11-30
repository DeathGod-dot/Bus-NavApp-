package com.example.busapp.ui.login

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AccountScreen() {

    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }


    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(
                        text = "Create Account",
                        fontSize = 26.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            OutlinedTextField(
                value = email,
                maxLines = 1,
                onValueChange = { email = it },
                shape = RoundedCornerShape(16.dp),
                suffix = {
                    Text(
                        text = "@gmail.com", fontWeight = FontWeight.Medium
                    )
                },
                label = {
                    Text(
                        text = "Email", fontWeight = FontWeight.Medium
                    )
                }
            )
            Spacer(modifier = Modifier.height(12.dp))
            OutlinedTextField(
                value = password,
                maxLines = 1,
                onValueChange = { password = it },
                shape = RoundedCornerShape(16.dp),
                label = {
                    Text("Password", fontWeight = FontWeight.Medium)
                }, visualTransformation = PasswordVisualTransformation()

            )

            OutlinedTextField(
                value = confirmPassword,
                maxLines = 1,
                onValueChange = { confirmPassword = it },
                shape = RoundedCornerShape(16.dp),
                label = {
                    Text("Re- Enter Password", fontWeight = FontWeight.Medium)
                }, visualTransformation = PasswordVisualTransformation()

            )
            Spacer(modifier = Modifier.height(12.dp))

            Button(
                onClick = {},
                modifier = Modifier
                    .width(250.dp)
            ) {
                Text(text = "Confirm Account", fontSize = 16.sp)
            }
            Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {

                TextButton(
                    onClick = { }
                ) {
                    Text(text = " Go To Login Page")
                }
            }


        }

    }

}


@Preview(showSystemUi = true)
@Composable
fun PreviewAccountScreen() {
    AccountScreen()
}

