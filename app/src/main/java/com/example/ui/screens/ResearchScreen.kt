package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowBack
import androidx.compose.material.icons.automirrored.outlined.ArrowForward
import androidx.compose.material.icons.automirrored.outlined.OpenInNew
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material.icons.outlined.Schedule
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.example.data.ContentFormat
import com.example.data.EditorialEntry
import com.example.data.IdentityRepository
import com.example.ui.components.EditorialFooter
import com.example.ui.components.EditorialSectionHeader
import com.example.ui.theme.AccentHairline
import com.example.ui.theme.AccentViolet
import com.example.ui.theme.DeepPurpleContainer
import com.example.ui.theme.DeepVoidSurface
import com.example.ui.theme.HairlineBorder
import com.example.ui.theme.ObsidianBackground
import com.example.ui.theme.PrimaryPurple
import com.example.ui.theme.PureWhite
import com.example.ui.theme.SecondaryBackground
import com.example.ui.theme.SecondaryText
import com.example.ui.theme.SoftLavender

@Composable
fun ResearchScreen(
    selectedFormat: ContentFormat?,
    selectedArticle: EditorialEntry?,
    onSelectFormat: (ContentFormat?) -> Unit,
    onOpenArticle: (EditorialEntry) -> Unit,
    onCloseArticle: () -> Unit,
    onOpenUrl: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    if (selectedArticle != null) {
        ArticleReaderView(
            article = selectedArticle,
            onBack = onCloseArticle,
            onOpenUrl = onOpenUrl,
            modifier = modifier,
        )
        return
    }

    val entries = if (selectedFormat == null) {
        IdentityRepository.editorialEntries
    } else {
        IdentityRepository.editorialEntries.filter { it.format == selectedFormat }
    }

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
                    index = "03",
                    eyebrow = "Content & Research",
                    title = "Guides, Explainers & Notes",
                    subtitle = "Evergreen educational breakdowns built with a reusable publishing structure. No fabricated investigations or case studies.",
                )
            }

            item(key = "filters") {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    FilterChip(
                        selected = selectedFormat == null,
                        onClick = { onSelectFormat(null) },
                        label = {
                            Text(
                                text = "All",
                                style = MaterialTheme.typography.bodySmall,
                            )
                        },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = PrimaryPurple,
                            selectedLabelColor = PureWhite,
                            containerColor = SecondaryBackground,
                            labelColor = SecondaryText,
                        ),
                        border = FilterChipDefaults.filterChipBorder(
                            enabled = true,
                            selected = selectedFormat == null,
                            borderColor = HairlineBorder,
                            selectedBorderColor = AccentViolet,
                        ),
                        modifier = Modifier.testTag("filter_all"),
                    )
                    ContentFormat.entries.forEach { format ->
                        FilterChip(
                            selected = selectedFormat == format,
                            onClick = { onSelectFormat(format) },
                            label = {
                                Text(
                                    text = format.label,
                                    style = MaterialTheme.typography.bodySmall,
                                )
                            },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = PrimaryPurple,
                                selectedLabelColor = PureWhite,
                                containerColor = SecondaryBackground,
                                labelColor = SecondaryText,
                            ),
                            border = FilterChipDefaults.filterChipBorder(
                                enabled = true,
                                selected = selectedFormat == format,
                                borderColor = HairlineBorder,
                                selectedBorderColor = AccentViolet,
                            ),
                            modifier = Modifier.testTag("filter_${format.name.lowercase()}"),
                        )
                    }
                }
            }

            items(
                items = entries,
                key = { it.id },
            ) { article ->
                EditorialCard(
                    article = article,
                    onClick = { onOpenArticle(article) },
                )
            }

            item(key = "footer") {
                EditorialFooter(onOpenUrl = onOpenUrl)
            }
        }
    }
}

@Composable
private fun EditorialCard(
    article: EditorialEntry,
    onClick: () -> Unit,
) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .testTag("article_card_${article.id}"),
        shape = RoundedCornerShape(18.dp),
        color = SecondaryBackground,
        border = BorderStroke(1.dp, HairlineBorder),
    ) {
        Column(modifier = Modifier.padding(18.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Text(
                        text = article.index,
                        style = MaterialTheme.typography.labelMedium,
                        color = AccentViolet,
                    )
                    Surface(
                        shape = RoundedCornerShape(6.dp),
                        color = DeepPurpleContainer,
                    ) {
                        Text(
                            text = article.format.label.uppercase(),
                            style = MaterialTheme.typography.labelSmall.copy(color = SoftLavender),
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                        )
                    }
                }
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                ) {
                    Icon(
                        imageVector = Icons.Outlined.Schedule,
                        contentDescription = null,
                        tint = SecondaryText,
                        modifier = Modifier.size(13.dp),
                    )
                    Text(
                        text = article.readTime,
                        style = MaterialTheme.typography.labelSmall,
                        color = SecondaryText,
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = article.title,
                style = MaterialTheme.typography.titleLarge,
                color = PureWhite,
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = article.excerpt,
                style = MaterialTheme.typography.bodyMedium,
                color = SecondaryText,
            )

            Spacer(modifier = Modifier.height(14.dp))
            HorizontalDivider(color = HairlineBorder, thickness = 1.dp)
            Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    text = article.domain,
                    style = MaterialTheme.typography.labelSmall,
                    color = SecondaryText,
                )
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                ) {
                    Text(
                        text = "Open article",
                        style = MaterialTheme.typography.labelLarge,
                        color = AccentViolet,
                    )
                    Icon(
                        imageVector = Icons.AutoMirrored.Outlined.ArrowForward,
                        contentDescription = null,
                        tint = AccentViolet,
                        modifier = Modifier.size(16.dp),
                    )
                }
            }
        }
    }
}

@Composable
private fun ArticleReaderView(
    article: EditorialEntry,
    onBack: () -> Unit,
    onOpenUrl: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    BackHandler(onBack = onBack)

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
            contentPadding = PaddingValues(horizontal = 20.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(18.dp),
        ) {
            item(key = "back_bar") {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                ) {
                    IconButton(
                        onClick = onBack,
                        modifier = Modifier.testTag("article_back_button"),
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Outlined.ArrowBack,
                            contentDescription = "Back to portfolio",
                            tint = PureWhite,
                        )
                    }
                    Text(
                        text = "Back to Portfolio",
                        style = MaterialTheme.typography.titleSmall,
                        color = SecondaryText,
                    )
                }
            }

            item(key = "article_header") {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Surface(
                            shape = RoundedCornerShape(6.dp),
                            color = DeepPurpleContainer,
                        ) {
                            Text(
                                text = article.format.label.uppercase(),
                                style = MaterialTheme.typography.labelSmall.copy(color = SoftLavender),
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                            )
                        }
                        Text(
                            text = "${article.domain}  ·  ${article.readTime}",
                            style = MaterialTheme.typography.labelSmall,
                            color = SecondaryText,
                        )
                    }

                    Text(
                        text = article.title,
                        style = MaterialTheme.typography.displayMedium,
                        color = PureWhite,
                    )
                    Text(
                        text = article.excerpt,
                        style = MaterialTheme.typography.bodyLarge,
                        color = SecondaryText,
                    )
                    HorizontalDivider(color = HairlineBorder, thickness = 1.dp)
                }
            }

            items(
                items = article.sections,
                key = { it.heading },
            ) { section ->
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        text = section.heading,
                        style = MaterialTheme.typography.titleLarge,
                        color = PureWhite,
                    )
                    Text(
                        text = section.body,
                        style = MaterialTheme.typography.bodyLarge,
                        color = SecondaryText,
                    )
                }
            }

            item(key = "takeaways") {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    color = DeepVoidSurface,
                    border = BorderStroke(1.dp, AccentHairline),
                ) {
                    Column(
                        modifier = Modifier.padding(18.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp),
                    ) {
                        Text(
                            text = "KEY TAKEAWAYS",
                            style = MaterialTheme.typography.labelMedium,
                            color = AccentViolet,
                        )
                        article.keyTakeaways.forEach { point ->
                            Row(
                                horizontalArrangement = Arrangement.spacedBy(10.dp),
                                verticalAlignment = Alignment.Top,
                            ) {
                                Icon(
                                    imageVector = Icons.Outlined.CheckCircle,
                                    contentDescription = null,
                                    tint = AccentViolet,
                                    modifier = Modifier
                                        .padding(top = 2.dp)
                                        .size(16.dp),
                                )
                                Text(
                                    text = point,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = PureWhite.copy(alpha = 0.92f),
                                )
                            }
                        }
                    }
                }
            }

            item(key = "channel_cta") {
                Button(
                    onClick = { onOpenUrl(article.channelUrl) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp)
                        .testTag("article_open_channel_button"),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = PrimaryPurple,
                        contentColor = PureWhite,
                    ),
                ) {
                    Text(
                        text = "Follow updates on ${article.channelPlatform}",
                        style = MaterialTheme.typography.labelLarge,
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Icon(
                        imageVector = Icons.AutoMirrored.Outlined.OpenInNew,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp),
                    )
                }
                Spacer(modifier = Modifier.height(16.dp))
            }
        }
    }
}
