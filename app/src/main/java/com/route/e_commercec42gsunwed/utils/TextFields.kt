package com.route.e_commercec42gsunwed.utils

import android.R.attr.fontFamily
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.fontResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.font.createFontFamilyResolver
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.route.e_commercec42gsunwed.R
import com.route.e_commercec42gsunwed.ui.theme.black
import com.route.e_commercec42gsunwed.ui.theme.blackWithOpacity70


@Composable
fun AuthTextField(
    modifier: Modifier = Modifier,
    state: MutableState<String>,
    label: String,
    hint: String,
    error: Int?,
    isPassword: Boolean = false,
    onValueChanged: () -> Unit,
) {
    // Edit Text -> TextField
    val scheme = MaterialTheme.colorScheme
    Column(modifier.fillMaxWidth(0.9F), horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            label,
            color = scheme.secondary,
            fontWeight = FontWeight.W500,
            fontSize = 18.sp,
            modifier = modifier.align(Alignment.Start)
        )
        TextField(
            modifier = modifier.fillMaxWidth(),
            value = state.value, onValueChange = { newText ->
                state.value = newText
                onValueChanged()
            },
            singleLine = true,
            shape = RoundedCornerShape(16.dp),
            visualTransformation = if (isPassword) PasswordVisualTransformation() else VisualTransformation.None,
            placeholder = {
                Text(hint, color = blackWithOpacity70)
            },

            colors = TextFieldDefaults.colors(
                focusedPlaceholderColor = blackWithOpacity70,
                unfocusedPlaceholderColor = blackWithOpacity70,
                errorPlaceholderColor = blackWithOpacity70,
                focusedTextColor = scheme.onSecondary,
                unfocusedTextColor = scheme.onSecondary,
                errorTextColor = scheme.onSecondary,
                errorContainerColor = scheme.secondary,
                focusedContainerColor = scheme.secondary,
                unfocusedContainerColor = scheme.secondary,

                )
        )
        if (error != null)
            Text(
                text = stringResource(error),
                modifier = Modifier.align(Alignment.Start),
                color = scheme.error,
                fontWeight = FontWeight.W400,
                textAlign = TextAlign.Start,
            )
    }
}
