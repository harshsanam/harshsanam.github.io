package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.ExpandLess
import androidx.compose.material.icons.outlined.ExpandMore
import androidx.compose.material.icons.outlined.Fingerprint
import androidx.compose.material.icons.outlined.Lock
import androidx.compose.material.icons.outlined.Memory
import androidx.compose.material.icons.outlined.Radar
import androidx.compose.material.icons.outlined.Shield
import androidx.compose.material.icons.outlined.TravelExplore
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.example.data.FocusDomain
import com.example.data.IdentityRepository
import com.example.ui.components.EditorialFooter
import com.example.ui.components.EditorialSectionHeader
import com.example.ui.theme.AccentHairline
import com.example.ui.theme.AccentViolet
import com.example.ui.theme.DeepPurpleContainer
import com.example.ui.theme.HairlineBorder
import com.example.ui.theme.ObsidianBackground
import com.example.ui.theme.PrimaryPurple
import com.example.ui.theme.PureWhite
import com.example.ui.theme.SecondaryBackground
import com.example.ui.theme.SecondaryText
import com.example.ui.theme.SoftLavender

private fun domainIcon(index: String): ImageVector {
    return when (index) {
        "01" -> Icons.Outlined.Shield
        "02" -> Icons.Outlined.TravelExplore
        "03" -> Icons.Outlined.Fingerprint
        "04" -> Icons.Outlined.Radar
        "05" -> Icons.Outlined.Lock
        "06" -> Icons.Outlined.Memory
        else -> Icons.Outlined.Shield
    }
}

@Composable
fun FocusScreen(
    expandedDomainIndex: String?,
    onToggleDomain: (String) -> Unit,
    onOpenUrl: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(ObsidianBackground),
        contentAlignment = Alignment.TopCenter,
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 720.dp),
            contentPadding = PaddingValues(horizontal = 20.dp, vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            item(key = "header") {
                EditorialSectionHeader(
                    index = "02",
                    eyebrow = "Areas of Interest",
                    title = "Core Security & Intelligence Domains",
                    subtitle = "Tap any discipline to inspect its focus scope and key educational themes.",
                )
                Spacer(modifier = Modifier.height(8.dp))
            }

            items(
                items = IdentityRepository.focusDomains,
                key = { it.index },
            ) { domain ->
                DomainAccordionCard(
                    domain = domain,
                    expanded = expandedDomainIndex == domain.index,
                    onClick = { onToggleDomain(domain.index) },
                )
            }

            item(key = "footer") {
                EditorialFooter(onOpenUrl = onOpenUrl)
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun DomainAccordionCard(
    domain: FocusDomain,
    expanded: Boolean,
    onClick: () -> Unit,
) {
    val borderColor = if (expanded) AccentHairline else HairlineBorder
    val iconContainerColor = if (expanded) DeepPurpleContainer else ObsidianBackground

    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .testTag("domain_card_${domain.index}"),
        shape = RoundedCornerShape(18.dp),
        color = SecondaryBackground,
        border = BorderStroke(1.dp, borderColor),
    ) {
        Column(modifier = Modifier.padding(18.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(14.dp),
            ) {
                Box(
                    modifier = Modifier
                        .size(44.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(iconContainerColor)
                        .border(1.dp, if (expanded) AccentViolet.copy(alpha = 0.5f) else HairlineBorder, RoundedCornerShape(12.dp)),
                    contentAlignment = Alignment.Center,
                ) {
                    Icon(
                        imageVector = domainIcon(domain.index),
                        contentDescription = null,
                        tint = if (expanded) AccentViolet else PureWhite,
                        modifier = Modifier.size(22.dp),
                    )
                }

                Column(modifier = Modifier.weight(1f)) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        Text(
                            text = domain.index,
                            style = MaterialTheme.typography.labelMedium,
                            color = AccentViolet,
                        )
                        Text(
                            text = "·  ${domain.shortTag}",
                            style = MaterialTheme.typography.labelSmall,
                            color = SecondaryText,
                        )
                    }
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = domain.title,
                        style = MaterialTheme.typography.titleLarge,
                        color = PureWhite,
                    )
                }

                Icon(
                    imageVector = if (expanded) Icons.Outlined.ExpandLess else Icons.Outlined.ExpandMore,
                    contentDescription = if (expanded) "Collapse ${domain.title}" else "Expand ${domain.title}",
                    tint = if (expanded) AccentViolet else SecondaryText,
                    modifier = Modifier.size(22.dp),
                )
            }

            AnimatedVisibility(
                visible = expanded,
                enter = expandVertically() + fadeIn(),
                exit = shrinkVertically() + fadeOut(),
            ) {
                Column(modifier = Modifier.padding(top = 16.dp)) {
                    HorizontalDivider(color = HairlineBorder, thickness = 1.dp)
                    Spacer(modifier = Modifier.height(14.dp))
                    Text(
                        text = domain.summary,
                        style = MaterialTheme.typography.bodyLarge,
                        color = SecondaryText,
                    )
                    Spacer(modifier = Modifier.height(14.dp))
                    Text(
                        text = "FOCUS TOPICS",
                        style = MaterialTheme.typography.labelSmall,
                        color = AccentViolet,
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        domain.keyTopics.forEach { topic ->
                            Surface(
                                shape = RoundedCornerShape(8.dp),
                                color = PrimaryPurple.copy(alpha = 0.14f),
                                border = BorderStroke(1.dp, AccentHairline),
                            ) {
                                Text(
                                    text = topic,
                                    style = MaterialTheme.typography.bodySmall.copy(color = SoftLavender),
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
