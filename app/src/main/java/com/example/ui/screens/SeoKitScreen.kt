package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.horizontalScroll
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material.icons.outlined.ContentCopy
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.IdentityRepository
import com.example.ui.components.EditorialFooter
import com.example.ui.components.EditorialSectionHeader
import com.example.ui.theme.AccentHairline
import com.example.ui.theme.AccentViolet
import com.example.ui.theme.DeepPurpleContainer
import com.example.ui.theme.DeepVoidSurface
import com.example.ui.theme.HairlineBorder
import com.example.ui.theme.JetBrainsMonoFontFamily
import com.example.ui.theme.ObsidianBackground
import com.example.ui.theme.PrimaryPurple
import com.example.ui.theme.PureWhite
import com.example.ui.theme.SecondaryBackground
import com.example.ui.theme.SecondaryText
import com.example.ui.theme.SoftLavender

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun SeoKitScreen(
    selectedArtifactId: String,
    onSelectArtifact: (String) -> Unit,
    onCopyCode: (label: String, code: String) -> Unit,
    onOpenUrl: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    val activeArtifact = IdentityRepository.seoArtifacts.firstOrNull { it.id == selectedArtifactId }
        ?: IdentityRepository.seoArtifacts.first()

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
            verticalArrangement = Arrangement.spacedBy(20.dp),
        ) {
            item(key = "header") {
                EditorialSectionHeader(
                    index = "04",
                    eyebrow = "Search Identity Foundation",
                    title = "Google SEO & Schema Kit",
                    subtitle = "Ready-to-copy structured data, image sitemap, and mobile deployment steps built exclusively from your verified details.",
                )
            }

            // Target identity queries
            item(key = "queries") {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    color = SecondaryBackground,
                    border = BorderStroke(1.dp, HairlineBorder),
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp),
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.Search,
                                contentDescription = null,
                                tint = AccentViolet,
                                modifier = Modifier.size(18.dp),
                            )
                            Text(
                                text = "IDENTITY CONSISTENCY QUERIES",
                                style = MaterialTheme.typography.labelMedium,
                                color = AccentViolet,
                            )
                        }
                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp),
                        ) {
                            IdentityRepository.searchQueriesTargeted.forEach { query ->
                                Surface(
                                    shape = RoundedCornerShape(8.dp),
                                    color = DeepVoidSurface,
                                    border = BorderStroke(1.dp, HairlineBorder),
                                ) {
                                    Text(
                                        text = query,
                                        style = MaterialTheme.typography.bodySmall.copy(color = PureWhite),
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // Artifact switcher tabs
            item(key = "artifact_selector") {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        IdentityRepository.seoArtifacts.forEach { artifact ->
                            val selected = artifact.id == activeArtifact.id
                            FilterChip(
                                selected = selected,
                                onClick = { onSelectArtifact(artifact.id) },
                                label = {
                                    Text(
                                        text = artifact.label,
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
                                    selected = selected,
                                    borderColor = HairlineBorder,
                                    selectedBorderColor = AccentViolet,
                                ),
                                modifier = Modifier.testTag("seo_tab_${artifact.id}"),
                            )
                        }
                    }

                    // Active code panel
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(18.dp),
                        color = DeepVoidSurface,
                        border = BorderStroke(1.dp, AccentHairline),
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = activeArtifact.filename,
                                        style = MaterialTheme.typography.labelMedium,
                                        color = AccentViolet,
                                    )
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(
                                        text = activeArtifact.description,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = SecondaryText,
                                    )
                                }
                            }
                            Spacer(modifier = Modifier.height(14.dp))
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(ObsidianBackground)
                                    .border(1.dp, HairlineBorder, RoundedCornerShape(12.dp))
                                    .horizontalScroll(rememberScrollState())
                                    .padding(14.dp),
                            ) {
                                Text(
                                    text = activeArtifact.code,
                                    fontFamily = JetBrainsMonoFontFamily,
                                    fontSize = 11.sp,
                                    lineHeight = 17.sp,
                                    color = SoftLavender,
                                )
                            }
                            Spacer(modifier = Modifier.height(14.dp))
                            Button(
                                onClick = { onCopyCode(activeArtifact.filename, activeArtifact.code) },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(48.dp)
                                    .testTag("copy_seo_artifact_button"),
                                shape = RoundedCornerShape(12.dp),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = PrimaryPurple,
                                    contentColor = PureWhite,
                                ),
                            ) {
                                Icon(
                                    imageVector = Icons.Outlined.ContentCopy,
                                    contentDescription = null,
                                    modifier = Modifier.size(18.dp),
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = "Copy ${activeArtifact.filename}",
                                    style = MaterialTheme.typography.labelLarge,
                                )
                            }
                        }
                    }
                }
            }

            // Image SEO checklist
            item(key = "image_seo") {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    color = SecondaryBackground,
                    border = BorderStroke(1.dp, HairlineBorder),
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp),
                    ) {
                        Text(
                            text = "ORIGINAL PORTRAIT SEO SIGNALS",
                            style = MaterialTheme.typography.labelMedium,
                            color = AccentViolet,
                        )
                        ImageSeoCheckItem("Filename", IdentityRepository.PORTRAIT_FILENAME_MAIN)
                        ImageSeoCheckItem("ALT Text", IdentityRepository.PORTRAIT_ALT_MAIN)
                        ImageSeoCheckItem("Authenticity", "Original uploaded photo — zero AI face replacement")
                        ImageSeoCheckItem("Crawlability", "Declared in sitemap.xml and allowed in robots.txt")
                    }
                }
            }

            // Mobile-friendly Cloudflare Pages deployment steps
            item(key = "deployment") {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Text(
                        text = "Android-Friendly Deployment Guide",
                        style = MaterialTheme.typography.headlineMedium,
                        color = PureWhite,
                    )
                    Text(
                        text = "GitHub + Cloudflare Pages Free Plan",
                        style = MaterialTheme.typography.bodySmall.copy(color = AccentViolet),
                    )
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(18.dp),
                        color = SecondaryBackground,
                        border = BorderStroke(1.dp, HairlineBorder),
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            IdentityRepository.deploymentSteps.forEachIndexed { idx, step ->
                                Row(
                                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                                    verticalAlignment = Alignment.Top,
                                ) {
                                    Surface(
                                        shape = RoundedCornerShape(8.dp),
                                        color = DeepPurpleContainer,
                                    ) {
                                        Text(
                                            text = step.index,
                                            style = MaterialTheme.typography.labelMedium,
                                            color = SoftLavender,
                                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 5.dp),
                                        )
                                    }
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(
                                            text = step.title,
                                            style = MaterialTheme.typography.titleSmall.copy(
                                                fontWeight = FontWeight.SemiBold,
                                            ),
                                            color = PureWhite,
                                        )
                                        Spacer(modifier = Modifier.height(3.dp))
                                        Text(
                                            text = step.instruction,
                                            style = MaterialTheme.typography.bodySmall,
                                            color = SecondaryText,
                                        )
                                    }
                                }
                                if (idx < IdentityRepository.deploymentSteps.lastIndex) {
                                    HorizontalDivider(
                                        modifier = Modifier.padding(vertical = 12.dp),
                                        color = HairlineBorder,
                                        thickness = 1.dp,
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // Honest SEO disclaimer
            item(key = "disclaimer") {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(14.dp),
                    color = DeepVoidSurface,
                    border = BorderStroke(1.dp, HairlineBorder),
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        verticalAlignment = Alignment.Top,
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.Info,
                            contentDescription = null,
                            tint = AccentViolet,
                            modifier = Modifier
                                .padding(top = 2.dp)
                                .size(18.dp),
                        )
                        Text(
                            text = "Note: Google indexing, Knowledge Panels, AI Overviews, and Google Images rankings are never guaranteed. These files establish the strongest technically valid identity foundation using your verified information.",
                            style = MaterialTheme.typography.bodySmall,
                            color = SecondaryText,
                        )
                    }
                }
            }

            item(key = "footer") {
                EditorialFooter(onOpenUrl = onOpenUrl)
            }
        }
    }
}

@Composable
private fun ImageSeoCheckItem(
    label: String,
    value: String,
) {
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
        Column {
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = SecondaryText,
            )
            Text(
                text = value,
                style = MaterialTheme.typography.bodySmall.copy(color = PureWhite),
            )
        }
    }
}
