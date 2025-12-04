package com.team.noteappcompose.ui.manageNote

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.graphics.toColorInt

@Composable
fun BaseManageNote(
    screenTitle: String,
    buttonTitle: String,
    onClick: (String, String, String) -> Unit,
    title: String = "",
    desc: String = "",
    currentColor: String = "#FFFFFF",
    customButtons: (@Composable (String, String, String) -> Unit)? = null
) {
    var _title by remember(title) { mutableStateOf(title) }
    var _desc by remember(desc) { mutableStateOf(desc) }
    var selectedColor by remember(currentColor) { mutableStateOf(currentColor) }

    val colors = listOf(
        "#FFFFFF", // white
        "#EF5350", // red
        "#FFA726", // orange
        "#FFEE58", // yellow
        "#66BB6A", // green
        "#42A5F5"  // blue
    )

    Box(
        modifier = Modifier.fillMaxSize().padding(32.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {

            Text(
                screenTitle,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
            )
            Spacer(Modifier.height(20.dp))

            OutlinedTextField(
                value = _title,
                onValueChange = { _title = it.take(20) },
                label = { Text("Enter title (max 20 chars)") },
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(Modifier.height(20.dp))

            OutlinedTextField(
                value = _desc,
                onValueChange = { _desc = it.take(120) },
                label = { Text("Enter description (max 120 chars)") },
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier.fillMaxWidth().heightIn(min = 150.dp)
            )

            Spacer(Modifier.height(20.dp))

            // Color picker
            Row(
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 8.dp)
            ) {
                colors.forEach { c ->
                    val isSelected = c == selectedColor

                    Box(
                        modifier = Modifier
                            .size(40.dp)
                            .background(Color(c.toColorInt()), CircleShape)
                            .border(
                                width = if (isSelected) 3.dp else 1.dp,
                                color = if (isSelected) Color.Black else Color.Gray,
                                shape = CircleShape
                            )
                            .clickable { selectedColor = c }
                            .padding(4.dp)
                    )

                    Spacer(Modifier.width(12.dp))
                }
            }

            Spacer(Modifier.height(20.dp))

            if (customButtons != null) {
                customButtons(_title, _desc, selectedColor)
            } else {
                Button(
                    onClick = { onClick(_title, _desc, selectedColor) },
                    shape = RoundedCornerShape(18.dp)
                ) {
                    Text(buttonTitle)
                }
            }
        }
    }
}
