package com.bimo.cardpairmaster.widgets

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.offset
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp

@Composable
fun ShadowText(
    title: String,
    color: Color = Color.Black,
    shadowColor: Color = Color.White,
    style: TextStyle,
    offset: Double = 1.0,
) {
    Box {
        Text(
            text = title,
            style = style,
            color = shadowColor,
            modifier = Modifier.offset(x = offset.dp, y = offset.dp),
            textAlign = TextAlign.Center,
        )
        Text(
            text = title,
            style = style,
            color = shadowColor,
            modifier = Modifier.offset(x = (-offset).dp, y = offset.dp),
            textAlign = TextAlign.Center,
        )
        Text(
            text = title,
            style = style,
            color = shadowColor,
            modifier = Modifier.offset(x = offset.dp, y = (-offset).dp),
            textAlign = TextAlign.Center,
        )
        Text(
            text = title,
            style = style,
            color = shadowColor,
            modifier = Modifier.offset(x = (-offset).dp, y = (-offset).dp),
            textAlign = TextAlign.Center,
        )
        Text(
            text = title,
//            text = buildAnnotatedString {
//                withStyle(
//                    style = SpanStyle(
//                        brush = Brush.linearGradient(
//                            colors = listOf(
//                                Color(0xFF000000),
//                                Color(0xFFFF9E00),
//                                Color(0xFFD48600),
//                                Color(0xFF8A5B00),
//                                Color(0xFF00BCD4),
//                                Color(0xFF3F51B5),
//                                Color(0xFF6013CC)
//                            )
//                        )
//                    )
//                ) {
//                    append(title)
//                }
//            },
            style = style,
            color = color,
            textAlign = TextAlign.Center,
        )
    }
}