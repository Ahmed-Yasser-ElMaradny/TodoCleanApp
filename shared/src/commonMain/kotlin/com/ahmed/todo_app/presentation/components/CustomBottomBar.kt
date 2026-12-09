package com.ahmed.todo_app.presentation.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.Delete
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import com.ahmed.todo_app.presentation.navigation.Screen

@Composable
fun CustomBottomBar(
    currentScreen: Screen?,
    onHomeClick: () -> Unit,
    onTrashClick: () -> Unit,
    onAddClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(92.dp)
    ) {

        Surface(
            modifier = Modifier.fillMaxWidth().height(68.dp).align(Alignment.BottomCenter),
            shape = RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp),
            color = Color(0xFFEDDFF5),
            shadowElevation = 8.dp
        ) {
            Row(
                modifier = modifier.fillMaxSize(),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {

                BottomNavIcon(
                    icon = Icons.Rounded.Home,
                    contentDescription = "Home",
                    isSelected = currentScreen is Screen.Home,
                    onClick = onHomeClick
                )

                Spacer(modifier = Modifier.width(64.dp))

                BottomNavIcon(
                    icon = Icons.Rounded.Delete,
                    contentDescription = "Trash",
                    isSelected = currentScreen is Screen.Trash,
                    onClick = onTrashClick
                )

            }
        }


        // 3. الزرار العائم (+) في النص فوق الشريط
        Surface(
            onClick = onAddClick,
            modifier = Modifier
                .size(60.dp)
                .align(Alignment.TopCenter),
            shape = CircleShape,
            color = Color(0xFF5E35B1), // البنفسجي الغامق
            border = BorderStroke(5.dp, Color(0xFFEDE7F6)), // نفس لون خلفية الشاشة عشان يعمل شكل الانحناءة
            shadowElevation = 6.dp
        ) {
            Box(contentAlignment = Alignment.Center) {
                Icon(
                    imageVector = Icons.Rounded.Add,
                    contentDescription = "Add Todo",
                    tint = Color.White,
                    modifier = Modifier.size(28.dp)
                )
            }
        }
    }
}


@Composable
private fun BottomNavIcon(
    icon: ImageVector,
    contentDescription: String,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    val activeColor = Color(0xFF5E35B1)
    val inactiveColor = Color(0xFFB39DDB)

    Box(
        modifier = Modifier
            .size(48.dp)
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = null, // بيشيل المربع الرمادي اللي بيظهر وقت الضغط
                onClick = onClick
            ),
        contentAlignment = Alignment.Center
    ) {
        Icon(
            imageVector = icon,
            contentDescription = contentDescription,
            tint = if (isSelected) activeColor else inactiveColor,
            modifier = Modifier.size(26.dp)
        )
    }
}