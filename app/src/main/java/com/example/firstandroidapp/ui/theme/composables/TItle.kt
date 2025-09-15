package com.example.firstandroidapp.ui.theme.composables

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.firstandroidapp.ui.theme.TitleBlue
import com.example.firstandroidapp.ui.theme.poppinsFamily

@Composable
fun Title(modifier: Modifier, text: String){
    Text(
        modifier = modifier.padding(20.dp).fillMaxWidth(),
        text = text,
        fontSize = 40.sp,
        color = TitleBlue,
        textAlign = TextAlign.Center,
        lineHeight = 60.sp,
        fontWeight = FontWeight.Bold,
        fontFamily = poppinsFamily
    )
}