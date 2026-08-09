package com.example.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.CalendarToday
import androidx.compose.material.icons.filled.Insights
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material.icons.outlined.CalendarToday
import androidx.compose.material.icons.outlined.Insights
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.Timer
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.NavTab
import com.example.ui.theme.BadgeLavenderContainer
import com.example.ui.theme.FlowOnPrimary
import com.example.ui.theme.FlowOnPrimaryContainer
import com.example.ui.theme.FlowPrimary
import com.example.ui.theme.FlowPrimaryContainer

@Composable
fun BottomNavBar(
    activeTab: NavTab,
    onTabSelected: (NavTab) -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .navigationBarsPadding()
            .background(MaterialTheme.colorScheme.background.copy(alpha = 0.95f))
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(72.dp)
                .padding(horizontal = 8.dp),
            horizontalArrangement = Arrangement.SpaceAround,
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Focus Tab
            NavItem(
                label = "Focus",
                activeIcon = Icons.Filled.Timer,
                inactiveIcon = Icons.Outlined.Timer,
                isSelected = activeTab == NavTab.FOCUS,
                onClick = { onTabSelected(NavTab.FOCUS) },
                testTag = "nav_tab_focus"
            )

            // Habits Tab
            NavItem(
                label = "Habits",
                activeIcon = Icons.Filled.CalendarToday,
                inactiveIcon = Icons.Outlined.CalendarToday,
                isSelected = activeTab == NavTab.HABITS,
                onClick = { onTabSelected(NavTab.HABITS) },
                testTag = "nav_tab_habits"
            )

            // Central Add FAB Button
            Box(
                modifier = Modifier
                    .offset(y = (-12).dp)
                    .size(56.dp)
                    .shadow(8.dp, CircleShape, spotColor = FlowPrimary)
                    .clip(CircleShape)
                    .background(FlowPrimaryContainer)
                    .clickable { onTabSelected(NavTab.ADD) }
                    .testTag("nav_tab_add"),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Filled.Add,
                    contentDescription = "Add Task",
                    tint = FlowOnPrimaryContainer,
                    modifier = Modifier.size(32.dp)
                )
            }

            // Insights Tab
            NavItem(
                label = "Insights",
                activeIcon = Icons.Filled.Insights,
                inactiveIcon = Icons.Outlined.Insights,
                isSelected = activeTab == NavTab.INSIGHTS,
                onClick = { onTabSelected(NavTab.INSIGHTS) },
                testTag = "nav_tab_insights"
            )

            // Profile Tab
            NavItem(
                label = "Profile",
                activeIcon = Icons.Filled.Person,
                inactiveIcon = Icons.Outlined.Person,
                isSelected = activeTab == NavTab.PROFILE,
                onClick = { onTabSelected(NavTab.PROFILE) },
                testTag = "nav_tab_profile"
            )
        }
    }
}

@Composable
private fun NavItem(
    label: String,
    activeIcon: ImageVector,
    inactiveIcon: ImageVector,
    isSelected: Boolean,
    onClick: () -> Unit,
    testTag: String
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
        modifier = Modifier
            .clickable { onClick() }
            .padding(horizontal = 8.dp, vertical = 4.dp)
            .testTag(testTag)
    ) {
        Box(
            modifier = Modifier
                .size(width = 52.dp, height = 30.dp)
                .clip(CircleShape)
                .background(if (isSelected) BadgeLavenderContainer else Color.Transparent),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = if (isSelected) activeIcon else inactiveIcon,
                contentDescription = label,
                tint = if (isSelected) FlowOnPrimaryContainer else MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.size(20.dp)
            )
        }
        Text(
            text = label,
            color = if (isSelected) FlowOnPrimaryContainer else MaterialTheme.colorScheme.onSurfaceVariant,
            fontSize = 11.sp,
            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
            modifier = Modifier.padding(top = 2.dp)
        )
    }
}
