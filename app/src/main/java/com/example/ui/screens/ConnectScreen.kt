package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.OpenInNew
import androidx.compose.material.icons.outlined.ContentCopy
import androidx.compose.material.icons.outlined.LocationOn
import androidx.compose.material.icons.outlined.MailOutline
import androidx.compose.material.icons.outlined.Share
import androidx.compose.material.icons.outlined.Verified
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.IdentityRepository
import com.example.data.SocialProfile
import com.example.ui.components.EditorialFooter
import com.example.ui.components.EditorialSectionHeader
import com.example.ui.components.platformIconFor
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
fun ConnectScreen(
    onOpenUrl: (String) -> Unit,
    onCopyText: (label: String, text: String) -> Unit,
    onShareIdentity: () -> Unit,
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
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            item(key = "header") {
                EditorialSectionHeader(
                    index = "05",
                    eyebrow = "Connect & Verify",
                    title = "Official Social Channels",
                    subtitle = "Connect directly through Harsh Sanam's verified public profiles. These exact URLs match the sameAs entries in the identity schema.",
                )
            }

            // Compact Identity Card with real portrait & share action
            item(key = "identity_card") {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(18.dp),
                    color = DeepVoidSurface,
                    border = BorderStroke(1.dp, AccentHairline),
                ) {
                    Column(
                        modifier = Modifier.padding(18.dp),
                        verticalArrangement = Arrangement.spacedBy(16.dp),
                    ) {
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(14.dp),
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Surface(
                                modifier = Modifier.size(64.dp),
                                shape = RoundedCornerShape(14.dp),
                                border = BorderStroke(1.dp, AccentViolet.copy(alpha = 0.6f)),
                            ) {
                                Image(
                                    painter = painterResource(id = R.drawable.harsh_sanam_cybersecurity),
                                    contentDescription = IdentityRepository.PORTRAIT_ALT_MAIN,
                                    contentScale = ContentScale.Crop,
                                    alignment = Alignment.TopCenter,
                                    modifier = Modifier.fillMaxSize(),
                                )
                            }
                            Column(modifier = Modifier.weight(1f)) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                                ) {
                                    Text(
                                        text = IdentityRepository.FULL_NAME,
                                        style = MaterialTheme.typography.titleLarge,
                                        color = PureWhite,
                                    )
                                    Icon(
                                        imageVector = Icons.Outlined.Verified,
                                        contentDescription = "Official identity",
                                        tint = AccentViolet,
                                        modifier = Modifier.size(16.dp),
                                    )
                                }
                                Text(
                                    text = IdentityRepository.PROFESSIONAL_TITLE,
                                    style = MaterialTheme.typography.bodySmall.copy(color = SoftLavender),
                                )
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                                ) {
                                    Icon(
                                        imageVector = Icons.Outlined.LocationOn,
                                        contentDescription = null,
                                        tint = SecondaryText,
                                        modifier = Modifier.size(13.dp),
                                    )
                                    Text(
                                        text = IdentityRepository.LOCATION,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = SecondaryText,
                                    )
                                }
                            }
                        }

                        Button(
                            onClick = onShareIdentity,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(48.dp)
                                .testTag("share_identity_button"),
                            shape = RoundedCornerShape(12.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = PrimaryPurple,
                                contentColor = PureWhite,
                            ),
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.Share,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp),
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "Share Official Identity Links",
                                style = MaterialTheme.typography.labelLarge,
                            )
                        }
                    }
                }
            }

            // Real Social Profile Cards
            items(
                items = IdentityRepository.socialProfiles,
                key = { it.id },
            ) { profile ->
                SocialProfileCard(
                    profile = profile,
                    onOpen = { onOpenUrl(profile.url) },
                    onCopy = { onCopyText("${profile.platform} URL", profile.url) },
                )
            }

            // Privacy-respecting Public Contact Note (no invented email!)
            item(key = "contact_note") {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    color = SecondaryBackground,
                    border = BorderStroke(1.dp, HairlineBorder),
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        verticalAlignment = Alignment.Top,
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.MailOutline,
                            contentDescription = null,
                            tint = AccentViolet,
                            modifier = Modifier
                                .padding(top = 2.dp)
                                .size(20.dp),
                        )
                        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Text(
                                text = "Direct Inquiries",
                                style = MaterialTheme.typography.titleSmall,
                                color = PureWhite,
                            )
                            Text(
                                text = "For collaborations, educational inquiries, or discussions, reach out directly through LinkedIn or Instagram messaging. No public email address has been published to protect personal privacy.",
                                style = MaterialTheme.typography.bodySmall,
                                color = SecondaryText,
                            )
                        }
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
private fun SocialProfileCard(
    profile: SocialProfile,
    onOpen: () -> Unit,
    onCopy: () -> Unit,
) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("connect_card_${profile.id}"),
        shape = RoundedCornerShape(18.dp),
        color = SecondaryBackground,
        border = BorderStroke(1.dp, HairlineBorder),
    ) {
        Column(
            modifier = Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Surface(
                    modifier = Modifier.size(46.dp),
                    shape = RoundedCornerShape(12.dp),
                    color = DeepPurpleContainer,
                    border = BorderStroke(1.dp, AccentHairline),
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = platformIconFor(profile.id),
                            contentDescription = null,
                            tint = AccentViolet,
                            modifier = Modifier.size(22.dp),
                        )
                    }
                }
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = profile.platform,
                        style = MaterialTheme.typography.titleLarge,
                        color = PureWhite,
                    )
                    Text(
                        text = profile.handle,
                        style = MaterialTheme.typography.labelMedium,
                        color = AccentViolet,
                    )
                }
                IconButton(
                    onClick = onCopy,
                    modifier = Modifier.testTag("copy_url_${profile.id}"),
                ) {
                    Icon(
                        imageVector = Icons.Outlined.ContentCopy,
                        contentDescription = "Copy ${profile.platform} URL",
                        tint = SecondaryText,
                        modifier = Modifier.size(20.dp),
                    )
                }
            }

            Text(
                text = profile.description,
                style = MaterialTheme.typography.bodyMedium,
                color = SecondaryText,
            )

            OutlinedButton(
                onClick = onOpen,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp)
                    .testTag("open_profile_${profile.id}"),
                shape = RoundedCornerShape(12.dp),
                border = BorderStroke(1.dp, AccentHairline),
            ) {
                Text(
                    text = "Open ${profile.platform}",
                    style = MaterialTheme.typography.labelLarge,
                    color = PureWhite,
                )
                Spacer(modifier = Modifier.width(8.dp))
                Icon(
                    imageVector = Icons.AutoMirrored.Outlined.OpenInNew,
                    contentDescription = null,
                    tint = AccentViolet,
                    modifier = Modifier.size(16.dp),
                )
            }
        }
    }
}
