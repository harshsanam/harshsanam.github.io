package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowForward
import androidx.compose.material.icons.outlined.ArrowDownward
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material.icons.outlined.Code
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.EditorialEntry
import com.example.data.IdentityRepository
import com.example.ui.components.EditorialFooter
import com.example.ui.components.EditorialSectionHeader
import com.example.ui.components.LocationPill
import com.example.ui.components.SocialIconRow
import com.example.ui.theme.AccentHairline
import com.example.ui.theme.AccentViolet
import com.example.ui.theme.DeepVoidSurface
import com.example.ui.theme.HairlineBorder
import com.example.ui.theme.ObsidianBackground
import com.example.ui.theme.PrimaryPurple
import com.example.ui.theme.PureWhite
import com.example.ui.theme.SecondaryBackground
import com.example.ui.theme.SecondaryText
import kotlinx.coroutines.launch

@Composable
fun HomeScreen(
    onExploreWork: () -> Unit,
    onExploreFocus: () -> Unit,
    onOpenSeoKit: () -> Unit,
    onOpenArticle: (EditorialEntry) -> Unit,
    onOpenUrl: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    val listState = rememberLazyListState()
    val scope = rememberCoroutineScope()
    var heroVisible by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        heroVisible = true
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(ObsidianBackground),
        contentAlignment = Alignment.TopCenter,
    ) {
        LazyColumn(
            state = listState,
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 720.dp),
            contentPadding = PaddingValues(horizontal = 20.dp, vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(28.dp),
        ) {
            // 1. CINEMATIC HERO
            item(key = "hero") {
                AnimatedVisibility(
                    visible = heroVisible,
                    enter = fadeIn(tween(420)) + slideInVertically(tween(420)) { it / 16 },
                ) {
                    HeroSection(
                        onExploreWork = onExploreWork,
                        onAboutMe = {
                            scope.launch { listState.animateScrollToItem(1) }
                        },
                        onOpenUrl = onOpenUrl,
                    )
                }
            }

            // 2. ABOUT HARSH SANAM (Real secondary portrait + authentic biography)
            item(key = "about") {
                AboutSection()
            }

            // 3. AREAS OF INTEREST PREVIEW
            item(key = "focus_preview") {
                FocusPreviewSection(onExploreFocus = onExploreFocus)
            }

            // 4. FEATURED RESEARCH & CONTENT PREVIEW
            item(key = "featured_work") {
                FeaturedContentPreview(
                    onOpenArticle = onOpenArticle,
                    onExploreWork = onExploreWork,
                )
            }

            // 5. SEARCH IDENTITY FOUNDATION CALLOUT
            item(key = "seo_callout") {
                SeoFoundationCallout(onOpenSeoKit = onOpenSeoKit)
            }

            // 6. FOOTER
            item(key = "footer") {
                EditorialFooter(onOpenUrl = onOpenUrl)
            }
        }
    }
}

@Composable
private fun HeroSection(
    onExploreWork: () -> Unit,
    onAboutMe: () -> Unit,
    onOpenUrl: (String) -> Unit,
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 4.dp),
    ) {
        LocationPill(location = IdentityRepository.LOCATION)

        Spacer(modifier = Modifier.height(18.dp))

        // Original photograph with restrained directional purple edge lighting
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .drawBehind {
                    drawRect(
                        brush = Brush.radialGradient(
                            colors = listOf(
                                PrimaryPurple.copy(alpha = 0.28f),
                                Color.Transparent,
                            ),
                            center = Offset(size.width * 0.80f, size.height * 0.22f),
                            radius = size.width * 0.78f,
                        ),
                    )
                },
        ) {
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(4f / 4.4f),
                shape = RoundedCornerShape(18.dp),
                color = SecondaryBackground,
                border = BorderStroke(
                    width = 1.dp,
                    brush = Brush.linearGradient(
                        colors = listOf(
                            AccentViolet.copy(alpha = 0.65f),
                            HairlineBorder,
                            PrimaryPurple.copy(alpha = 0.35f),
                        ),
                    ),
                ),
            ) {
                Box(modifier = Modifier.fillMaxSize()) {
                    Image(
                        painter = painterResource(id = R.drawable.harsh_sanam_cybersecurity),
                        contentDescription = IdentityRepository.PORTRAIT_ALT_MAIN,
                        contentScale = ContentScale.Crop,
                        alignment = Alignment.TopCenter,
                        modifier = Modifier.fillMaxSize(),
                    )
                    // Subtle lower editorial scrim for crisp text legibility without altering the face
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(130.dp)
                            .align(Alignment.BottomCenter)
                            .background(
                                Brush.verticalGradient(
                                    colors = listOf(
                                        Color.Transparent,
                                        ObsidianBackground.copy(alpha = 0.86f),
                                        ObsidianBackground,
                                    ),
                                ),
                            ),
                    )
                    Column(
                        modifier = Modifier
                            .align(Alignment.BottomStart)
                            .padding(horizontal = 18.dp, vertical = 16.dp),
                    ) {
                        Text(
                            text = "OFFICIAL DIGITAL IDENTITY",
                            style = MaterialTheme.typography.labelMedium,
                            color = AccentViolet,
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = IdentityRepository.WORDMARK,
                            style = MaterialTheme.typography.displayLarge.copy(
                                letterSpacing = 0.8.sp,
                            ),
                            color = PureWhite,
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(18.dp))

        Text(
            text = IdentityRepository.HERO_SUBTITLE,
            style = MaterialTheme.typography.titleLarge,
            color = AccentViolet,
        )

        Spacer(modifier = Modifier.height(10.dp))

        Text(
            text = IdentityRepository.HERO_STATEMENT,
            style = MaterialTheme.typography.bodyLarge.copy(
                fontSize = 16.sp,
                lineHeight = 25.sp,
            ),
            color = PureWhite.copy(alpha = 0.9f),
        )

        Spacer(modifier = Modifier.height(22.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Button(
                onClick = onExploreWork,
                modifier = Modifier
                    .weight(1f)
                    .height(50.dp)
                    .testTag("explore_work_button"),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = PrimaryPurple,
                    contentColor = PureWhite,
                ),
            ) {
                Text(
                    text = "Explore My Work",
                    style = MaterialTheme.typography.labelLarge,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
                Spacer(modifier = Modifier.width(6.dp))
                Icon(
                    imageVector = Icons.AutoMirrored.Outlined.ArrowForward,
                    contentDescription = null,
                    modifier = Modifier.size(18.dp),
                )
            }

            OutlinedButton(
                onClick = onAboutMe,
                modifier = Modifier
                    .weight(0.85f)
                    .height(50.dp)
                    .testTag("about_me_button"),
                shape = RoundedCornerShape(12.dp),
                border = BorderStroke(1.dp, AccentHairline),
                colors = ButtonDefaults.outlinedButtonColors(
                    containerColor = SecondaryBackground,
                    contentColor = PureWhite,
                ),
            ) {
                Text(
                    text = "About Me",
                    style = MaterialTheme.typography.labelLarge,
                    maxLines = 1,
                )
                Spacer(modifier = Modifier.width(6.dp))
                Icon(
                    imageVector = Icons.Outlined.ArrowDownward,
                    contentDescription = null,
                    modifier = Modifier.size(16.dp),
                )
            }
        }

        Spacer(modifier = Modifier.height(18.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
        ) {
            Text(
                text = "VERIFIED CHANNELS",
                style = MaterialTheme.typography.labelSmall,
                color = SecondaryText,
            )
            SocialIconRow(onOpenUrl = onOpenUrl)
        }
    }
}

@Composable
private fun AboutSection() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(20.dp))
            .background(DeepVoidSurface)
            .border(1.dp, HairlineBorder, RoundedCornerShape(20.dp))
            .padding(20.dp),
    ) {
        EditorialSectionHeader(
            index = "01",
            eyebrow = "Biography",
            title = "About Harsh Sanam",
        )

        Spacer(modifier = Modifier.height(18.dp))

        // Secondary real portrait frame with upper crop focused clearly on face & shoulders
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Surface(
                modifier = Modifier
                    .size(width = 96.dp, height = 112.dp),
                shape = RoundedCornerShape(14.dp),
                border = BorderStroke(1.dp, AccentHairline),
                color = SecondaryBackground,
            ) {
                Image(
                    painter = painterResource(id = R.drawable.harsh_sanam_portrait),
                    contentDescription = IdentityRepository.PORTRAIT_ALT_SECONDARY,
                    contentScale = ContentScale.Crop,
                    alignment = Alignment.TopCenter,
                    modifier = Modifier.fillMaxSize(),
                )
            }

            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(6.dp),
            ) {
                Text(
                    text = IdentityRepository.FULL_NAME,
                    style = MaterialTheme.typography.titleLarge,
                    color = PureWhite,
                )
                Text(
                    text = IdentityRepository.PROFESSIONAL_TITLE,
                    style = MaterialTheme.typography.bodySmall.copy(color = AccentViolet),
                )
                Text(
                    text = IdentityRepository.LOCATION,
                    style = MaterialTheme.typography.bodySmall,
                    color = SecondaryText,
                )
            }
        }

        Spacer(modifier = Modifier.height(18.dp))

        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            IdentityRepository.aboutParagraphs.forEach { paragraph ->
                Text(
                    text = paragraph,
                    style = MaterialTheme.typography.bodyLarge,
                    color = SecondaryText,
                )
            }
        }

        Spacer(modifier = Modifier.height(20.dp))
        HorizontalDivider(color = HairlineBorder, thickness = 1.dp)
        Spacer(modifier = Modifier.height(16.dp))

        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            IdentityRepository.identityPrinciples.forEach { (title, description) ->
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
                            text = title,
                            style = MaterialTheme.typography.titleSmall,
                            color = PureWhite,
                        )
                        Text(
                            text = description,
                            style = MaterialTheme.typography.bodySmall,
                            color = SecondaryText,
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun FocusPreviewSection(
    onExploreFocus: () -> Unit,
) {
    Column(modifier = Modifier.fillMaxWidth()) {
        EditorialSectionHeader(
            index = "02",
            eyebrow = "Disciplines",
            title = "Areas of Interest",
            subtitle = "Six core pillars shaping ongoing research notes, explainers, and online safety education.",
        )

        Spacer(modifier = Modifier.height(16.dp))

        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            IdentityRepository.focusDomains.chunked(2).forEach { pair ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    pair.forEach { domain ->
                        Surface(
                            modifier = Modifier
                                .weight(1f)
                                .clickable(onClick = onExploreFocus)
                                .testTag("home_focus_card_${domain.index}"),
                            shape = RoundedCornerShape(14.dp),
                            color = SecondaryBackground,
                            border = BorderStroke(1.dp, HairlineBorder),
                        ) {
                            Column(modifier = Modifier.padding(14.dp)) {
                                Text(
                                    text = domain.index,
                                    style = MaterialTheme.typography.labelMedium,
                                    color = AccentViolet,
                                )
                                Spacer(modifier = Modifier.height(8.dp))
                                Text(
                                    text = domain.title,
                                    style = MaterialTheme.typography.titleSmall.copy(
                                        fontWeight = FontWeight.SemiBold,
                                    ),
                                    color = PureWhite,
                                    maxLines = 2,
                                    overflow = TextOverflow.Ellipsis,
                                )
                            }
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedButton(
            onClick = onExploreFocus,
            modifier = Modifier
                .fillMaxWidth()
                .height(48.dp)
                .testTag("view_all_focus_button"),
            shape = RoundedCornerShape(12.dp),
            border = BorderStroke(1.dp, HairlineBorder),
        ) {
            Text(
                text = "Explore All 6 Domains",
                style = MaterialTheme.typography.labelLarge,
                color = PureWhite,
            )
            Spacer(modifier = Modifier.width(6.dp))
            Icon(
                imageVector = Icons.AutoMirrored.Outlined.ArrowForward,
                contentDescription = null,
                tint = AccentViolet,
                modifier = Modifier.size(16.dp),
            )
        }
    }
}

@Composable
private fun FeaturedContentPreview(
    onOpenArticle: (EditorialEntry) -> Unit,
    onExploreWork: () -> Unit,
) {
    val featured = remember { IdentityRepository.editorialEntries.take(2) }

    Column(modifier = Modifier.fillMaxWidth()) {
        EditorialSectionHeader(
            index = "03",
            eyebrow = "Editorial",
            title = "Featured Guides & Research",
            subtitle = "Structured educational breakdowns built for clarity and reusable publishing.",
        )

        Spacer(modifier = Modifier.height(16.dp))

        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            featured.forEach { entry ->
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onOpenArticle(entry) }
                        .testTag("home_article_${entry.id}"),
                    shape = RoundedCornerShape(16.dp),
                    color = SecondaryBackground,
                    border = BorderStroke(1.dp, HairlineBorder),
                ) {
                    Column(modifier = Modifier.padding(18.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Text(
                                text = entry.format.label.uppercase(),
                                style = MaterialTheme.typography.labelMedium,
                                color = AccentViolet,
                            )
                            Text(
                                text = entry.readTime,
                                style = MaterialTheme.typography.labelSmall,
                                color = SecondaryText,
                            )
                        }
                        Spacer(modifier = Modifier.height(10.dp))
                        Text(
                            text = entry.title,
                            style = MaterialTheme.typography.titleLarge,
                            color = PureWhite,
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = entry.excerpt,
                            style = MaterialTheme.typography.bodyMedium,
                            color = SecondaryText,
                            maxLines = 3,
                            overflow = TextOverflow.Ellipsis,
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                        ) {
                            Text(
                                text = "Read explainer",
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

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedButton(
            onClick = onExploreWork,
            modifier = Modifier
                .fillMaxWidth()
                .height(48.dp)
                .testTag("browse_portfolio_button"),
            shape = RoundedCornerShape(12.dp),
            border = BorderStroke(1.dp, HairlineBorder),
        ) {
            Text(
                text = "Browse Full Portfolio",
                style = MaterialTheme.typography.labelLarge,
                color = PureWhite,
            )
            Spacer(modifier = Modifier.width(6.dp))
            Icon(
                imageVector = Icons.AutoMirrored.Outlined.ArrowForward,
                contentDescription = null,
                tint = AccentViolet,
                modifier = Modifier.size(16.dp),
            )
        }
    }
}

@Composable
private fun SeoFoundationCallout(
    onOpenSeoKit: () -> Unit,
) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onOpenSeoKit)
            .testTag("seo_callout_card"),
        shape = RoundedCornerShape(18.dp),
        color = DeepVoidSurface,
        border = BorderStroke(1.dp, AccentHairline),
    ) {
        Row(
            modifier = Modifier.padding(18.dp),
            horizontalArrangement = Arrangement.spacedBy(14.dp),
            verticalAlignment = Alignment.Top,
        ) {
            Box(
                modifier = Modifier
                    .size(44.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(PrimaryPurple.copy(alpha = 0.16f))
                    .border(1.dp, AccentViolet.copy(alpha = 0.4f), RoundedCornerShape(12.dp)),
                contentAlignment = Alignment.Center,
            ) {
                Icon(
                    imageVector = Icons.Outlined.Code,
                    contentDescription = null,
                    tint = AccentViolet,
                    modifier = Modifier.size(22.dp),
                )
            }
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "GOOGLE IDENTITY & SEO KIT",
                    style = MaterialTheme.typography.labelMedium,
                    color = AccentViolet,
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = "Person JSON-LD, Meta Tags, Sitemap & Deployment Guide",
                    style = MaterialTheme.typography.titleMedium,
                    color = PureWhite,
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = "Inspect and copy standards-compliant structured data for your Cloudflare Pages site directly from your phone.",
                    style = MaterialTheme.typography.bodySmall,
                    color = SecondaryText,
                )
            }
        }
    }
}
