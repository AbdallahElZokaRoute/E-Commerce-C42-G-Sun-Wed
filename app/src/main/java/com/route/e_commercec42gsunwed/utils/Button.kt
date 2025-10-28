package com.route.e_commercec42gsunwed.utils

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


@Composable
fun AuthButton(modifier: Modifier = Modifier, text: String, onClick: () -> Unit) {
    val scheme = MaterialTheme.colorScheme
    Button(
        modifier = modifier.fillMaxWidth(0.9F),
        onClick = {
            onClick()
        },
        colors = ButtonDefaults.buttonColors(
            containerColor = scheme.secondary,
            contentColor = scheme.primary,
        ),
        shape = RoundedCornerShape(16.dp)
    ) {
        Text(
            text = text,
            fontSize = 20.sp,
            fontWeight = FontWeight.SemiBold,
            modifier = Modifier.padding(vertical = 13.dp)
        )
    }
}
