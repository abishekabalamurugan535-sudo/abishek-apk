package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddTask
import androidx.compose.material.icons.filled.AttachFile
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.Event
import androidx.compose.material.icons.filled.Link
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Tag
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.FlowStateViewModel
import com.example.ui.components.GlassCard
import com.example.ui.theme.FlowOnPrimary
import com.example.ui.theme.FlowOnPrimaryContainer
import com.example.ui.theme.FlowPrimary
import com.example.ui.theme.FlowPrimaryContainer
import com.example.ui.theme.FlowSecondary
import com.example.ui.theme.FlowTertiary

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun SmartTaskScreen(
    viewModel: FlowStateViewModel,
    modifier: Modifier = Modifier
) {
    var inputText by remember {
        mutableStateOf("Budget review every Monday at 10am #finance @Sarah")
    }

    var aiDecompositionEnabled by remember { mutableStateOf(true) }
    var locationTriggerText by remember { mutableStateOf("Remind me when I arrive at...") }
    var activeAttachment by remember { mutableStateOf<String?>(null) }

    // Subtasks Checklist
    var subTask1Checked by remember { mutableStateOf(false) }
    var subTask2Checked by remember { mutableStateOf(false) }

    // Natural Language Parsing simulation
    val hasDateTag = inputText.contains("Monday", ignoreCase = true) || inputText.contains("10am", ignoreCase = true)
    val hasCategoryTag = inputText.contains("#finance", ignoreCase = true) || inputText.contains("#")
    val hasPersonTag = inputText.contains("@Sarah", ignoreCase = true) || inputText.contains("@")

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        item { Spacer(modifier = Modifier.height(8.dp)) }

        // Header
        item {
            Text(
                text = "SMART ENTRY",
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 1.sp,
                color = MaterialTheme.colorScheme.outline
            )
        }

        // Smart Input Field
        item {
            GlassCard(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(16.dp)) {
                    OutlinedTextField(
                        value = inputText,
                        onValueChange = { inputText = it },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(120.dp)
                            .testTag("smart_input_field"),
                        placeholder = {
                            Text(
                                "Type anything... (e.g., Budget review every Monday at 10am #finance @Sarah)",
                                color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.5f)
                            )
                        },
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = FlowPrimary,
                            unfocusedBorderColor = Color.Transparent
                        )
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    // Dynamic Chips
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        if (hasDateTag) {
                            ChipItem(
                                icon = Icons.Default.Event,
                                text = "Every Mon, 10:00 AM",
                                color = FlowSecondary
                            )
                        }
                        if (hasCategoryTag) {
                            ChipItem(
                                icon = Icons.Default.Tag,
                                text = "finance",
                                color = FlowTertiary
                            )
                        }
                        if (hasPersonTag) {
                            ChipItem(
                                icon = Icons.Default.Person,
                                text = "Sarah",
                                color = FlowPrimary
                            )
                        }
                    }
                }
            }
        }

        // AI Decomposition Card
        item {
            GlassCard(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(18.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Box(
                                modifier = Modifier
                                    .size(40.dp)
                                    .clip(RoundedCornerShape(8.dp))
                                    .background(MaterialTheme.colorScheme.surfaceVariant),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Default.AutoAwesome,
                                    contentDescription = "AI Decomposition",
                                    tint = FlowPrimary
                                )
                            }
                            Spacer(modifier = Modifier.width(12.dp))
                            Column {
                                Text(
                                    text = "AI Decomposition",
                                    fontSize = 16.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Text(
                                    text = "Break into sub-tasks",
                                    fontSize = 12.sp,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }

                        Switch(
                            checked = aiDecompositionEnabled,
                            onCheckedChange = { aiDecompositionEnabled = it },
                            colors = SwitchDefaults.colors(
                                checkedThumbColor = MaterialTheme.colorScheme.surface,
                                checkedTrackColor = FlowPrimary
                            ),
                            modifier = Modifier.testTag("ai_decomposition_switch")
                        )
                    }

                    if (aiDecompositionEnabled) {
                        Spacer(modifier = Modifier.height(16.dp))
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(start = 8.dp)
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Checkbox(
                                    checked = subTask1Checked,
                                    onCheckedChange = { subTask1Checked = it },
                                    colors = CheckboxDefaults.colors(checkedColor = FlowPrimary)
                                )
                                Text(
                                    text = "Gather Q3 expense reports",
                                    fontSize = 14.sp,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }

                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Checkbox(
                                    checked = subTask2Checked,
                                    onCheckedChange = { subTask2Checked = it },
                                    colors = CheckboxDefaults.colors(checkedColor = FlowPrimary)
                                )
                                Text(
                                    text = "Draft initial summary",
                                    fontSize = 14.sp,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }

                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                modifier = Modifier.padding(start = 12.dp, top = 4.dp)
                            ) {
                                Text(
                                    text = "• Generating more...",
                                    fontSize = 13.sp,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.5f)
                                )
                            }
                        }
                    }
                }
            }
        }

        // Location Trigger Card
        item {
            GlassCard(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable {
                        locationTriggerText = "Office HQ (Arriving)"
                    }
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier
                                .size(40.dp)
                                .clip(RoundedCornerShape(8.dp))
                                .background(MaterialTheme.colorScheme.surfaceVariant),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.LocationOn,
                                contentDescription = "Location",
                                tint = FlowTertiary
                            )
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Column {
                            Text(
                                text = "Location Trigger",
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = locationTriggerText,
                                fontSize = 12.sp,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }

                    Icon(
                        imageVector = Icons.Default.ChevronRight,
                        contentDescription = "Select Location",
                        tint = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }

        // Attachments Card
        item {
            GlassCard(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "ATTACHMENTS",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 1.sp,
                        color = MaterialTheme.colorScheme.outline
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        AttachmentButton(
                            title = "Voice",
                            icon = Icons.Default.Mic,
                            isSelected = activeAttachment == "Voice",
                            onClick = { activeAttachment = "Voice" },
                            modifier = Modifier.weight(1f)
                        )
                        AttachmentButton(
                            title = "File",
                            icon = Icons.Default.AttachFile,
                            isSelected = activeAttachment == "File",
                            onClick = { activeAttachment = "File" },
                            modifier = Modifier.weight(1f)
                        )
                        AttachmentButton(
                            title = "URL",
                            icon = Icons.Default.Link,
                            isSelected = activeAttachment == "URL",
                            onClick = { activeAttachment = "URL" },
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            }
        }

        // Create Button
        item {
            Button(
                onClick = {
                    val titleClean = inputText.split("#")[0].split("@")[0].trim()
                    viewModel.createSmartTask(
                        title = if (titleClean.isNotBlank()) titleClean else "Smart Budget Review Task",
                        project = if (hasCategoryTag) "Finance" else "General",
                        dueText = if (hasDateTag) "Every Mon 10:00 AM" else "Today",
                        assignee = if (hasPersonTag) "Sarah" else "",
                        subTasks = listOf("Gather Q3 expense reports", "Draft initial summary")
                    )
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp)
                    .testTag("create_smart_task_button"),
                colors = ButtonDefaults.buttonColors(containerColor = FlowPrimaryContainer),
                shape = RoundedCornerShape(12.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.AddTask,
                    contentDescription = null,
                    tint = FlowOnPrimaryContainer
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "Create Smart Task",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = FlowOnPrimaryContainer
                )
            }
        }

        item { Spacer(modifier = Modifier.height(80.dp)) }
    }
}

@Composable
private fun ChipItem(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    text: String,
    color: Color
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .clip(CircleShape)
            .background(MaterialTheme.colorScheme.surfaceVariant)
            .border(1.dp, Color.White.copy(alpha = 0.1f), CircleShape)
            .padding(horizontal = 12.dp, vertical = 6.dp)
    ) {
        Icon(
            imageVector = icon,
            contentDescription = text,
            tint = color,
            modifier = Modifier.size(16.dp)
        )
        Spacer(modifier = Modifier.width(6.dp))
        Text(
            text = text,
            fontSize = 13.sp,
            fontWeight = FontWeight.Medium,
            color = MaterialTheme.colorScheme.onSurface
        )
    }
}

@Composable
private fun AttachmentButton(
    title: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    isSelected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(8.dp))
            .background(if (isSelected) FlowPrimaryContainer.copy(alpha = 0.3f) else MaterialTheme.colorScheme.surfaceContainer)
            .border(
                1.dp,
                if (isSelected) FlowPrimary else Color.White.copy(alpha = 0.05f),
                RoundedCornerShape(8.dp)
            )
            .clickable { onClick() }
            .padding(vertical = 12.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Icon(
                imageVector = icon,
                contentDescription = title,
                tint = if (isSelected) FlowPrimary else MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = title,
                fontSize = 12.sp,
                color = if (isSelected) FlowPrimary else MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}
