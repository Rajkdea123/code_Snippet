package com.example.designsystem

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.requiredHeight
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.Offset
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.zIndex

@Composable
fun ExclusiveFamilyOfficeCard(
    modifier: Modifier = Modifier,
    indexLabel: String = "01",
    title: String = "Exclusive Family Office",
    description: String = "Private family office with dedicated wealth managers",
    avatarResources: List<Int>,
    chipPadding: PaddingValues = PaddingValues(horizontal = 12.dp, vertical = 6.dp),
    cornerRadius: Dp = 32.dp
) {
    val cardShape = remember(cornerRadius) { RoundedCornerShape(cornerRadius) }
    val borderGradient = remember {
        Brush.linearGradient(
            colors = listOf(Color(0xFFFFD37C), Color(0x00FFD37C)),
            start = Offset(0f, 0f),
            end = Offset(400f, 400f)
        )
    }

    Surface(
        modifier = modifier
            .clip(cardShape)
            .background(
                brush = Brush.linearGradient(
                    listOf(
                        Color(0xFF1D1E22),
                        Color(0xFF111217)
                    )
                )
            )
            .border(width = 1.dp, brush = borderGradient, shape = cardShape)
            .drawBehind { drawWaveContours() },
        color = Color.Transparent,
        contentColor = Color.White
    ) {
        Column(
            modifier = Modifier
                .padding(horizontal = 24.dp, vertical = 28.dp)
                .wrapContentHeight(),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            Surface(
                modifier = Modifier.align(Alignment.Start),
                shape = RoundedCornerShape(12.dp),
                color = Color(0xFF2E2F34),
                contentColor = Color(0xFFBF9C5D),
                shadowElevation = 0.dp
            ) {
                Text(
                    modifier = Modifier.padding(chipPadding),
                    text = indexLabel,
                    style = MaterialTheme.typography.labelMedium.copy(
                        fontSize = 12.sp,
                        letterSpacing = 0.8.sp
                    )
                )
            }

            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.headlineSmall.copy(
                        color = Color(0xFFFFD37C),
                        fontWeight = FontWeight.SemiBold,
                        letterSpacing = 0.sp
                    ),
                    lineHeight = 30.sp,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )

                Text(
                    text = description,
                    style = MaterialTheme.typography.bodyMedium.copy(
                        color = Color(0xFFC6CBD6),
                        lineHeight = 20.sp
                    ),
                    maxLines = 3,
                    overflow = TextOverflow.Ellipsis
                )
            }

            Spacer(modifier = Modifier.requiredHeight(8.dp))

            Box(modifier = Modifier.padding(top = 8.dp)) {
                avatarResources.take(3).forEachIndexed { index, avatar ->
                    AvatarBubble(
                        drawableRes = avatar,
                        hasOutline = index != 1,
                        modifier = Modifier
                            .align(Alignment.CenterStart)
                            .offset(x = (index * 56).dp)
                            .zIndex((3 - index).toFloat())
                    )
                }
            }
        }
    }
}

@Composable
private fun AvatarBubble(
    @DrawableRes drawableRes: Int,
    hasOutline: Boolean,
    outlineColor: Color = Color(0xFFFFD37C),
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .size(72.dp)
            .clip(CircleShape)
            .background(Color(0xFF1B1C20))
            .border(
                width = if (hasOutline) 3.dp else 0.dp,
                color = if (hasOutline) outlineColor else Color.Transparent,
                shape = CircleShape
            ),
        contentAlignment = Alignment.Center
    ) {
        Image(
            modifier = Modifier.clip(CircleShape),
            painter = painterResource(id = drawableRes),
            contentDescription = null,
            contentScale = ContentScale.Crop
        )
    }
}

private fun androidx.compose.ui.graphics.drawscope.DrawScope.drawWaveContours() {
    val contourColor = Color(0x33FFD37C)
    val strokeWidth = 1.5.dp.toPx()
    val horizontalInset = size.width * 0.35f
    val basePathHeight = size.height * 0.65f

    repeat(3) { index ->
        val yOffset = basePathHeight + index * 22.dp.toPx()
        val path = Path().apply {
            moveTo(horizontalInset, yOffset)
            cubicTo(
                horizontalInset + size.width * 0.15f,
                yOffset - size.height * 0.08f,
                size.width * 0.85f,
                yOffset + size.height * 0.12f,
                size.width,
                yOffset
            )
        }

        drawPath(
            path = path,
            color = contourColor.copy(alpha = 0.25f - index * 0.06f),
            style = Stroke(width = strokeWidth)
        )
    }
}

@Preview
@Composable
private fun ExclusiveFamilyOfficeCardPreview() {
    val placeholders = listOf(
        android.R.drawable.sym_def_app_icon,
        android.R.drawable.sym_def_app_icon,
        android.R.drawable.sym_def_app_icon
    )

    Box(
        modifier = Modifier
            .background(Color(0xFF0E0F13))
            .padding(24.dp)
    ) {
        ExclusiveFamilyOfficeCard(
            avatarResources = placeholders
        )
    }
}

