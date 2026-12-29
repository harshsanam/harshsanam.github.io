package com.example.ui.components

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.OpenInNew
import androidx.compose.material.icons.outlined.CameraAlt
import androidx.compose.material.icons.outlined.LocationOn
import androidx.compose.material.icons.outlined.PlayCircleOutline
import androidx.compose.material.icons.outlined.WorkOutline
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.net.toUri
import com.example.data.IdentityRepository
import com.example.ui.theme.AccentHairline
import com.example.ui.theme.AccentViolet
import com.example.ui.theme.HairlineBorder
import com.example.ui.theme.MutedText
import com.example.ui.theme.ObsidianBackground
import com.example.ui.theme.PrimaryPurple
import com.example.ui.theme.PureWhite
import com.example.ui.theme.SecondaryBackground
import com.example.ui.theme.SecondaryText

fun openExternalUrl(context: Context, url: String) {
    try {
        val intent = Intent(Intent.ACTION_VIEW, url.toUri()).apply {
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }
        context.startActivity(intent)
    } catch (_: Exception) {
        // Safely ignore if no browser handler is available on restricted devices
    }
}

fun copyToClipboard(context: Context, label: String, text: String) {
    val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as? ClipboardManager
    clipboard?.setPrimaryClip(ClipData.newPlainText(label, text))
}

fun shareIdentityCard(context: Context) {
    val shareText = buildString {
        appendLine("${IdentityRepository.FULL_NAME} — ${IdentityRepository.PROFESSIONAL_TITLE}")
        appendLine(IdentityRepository.LOCATION)
        appendLine()
        appendLine(IdentityRepository.HERO_STATEMENT)
        appendLine()
        appendLine("Instagram: ${IdentityRepository.INSTAGRAM_URL}")
        appendLine("YouTube: ${IdentityRepository.YOUTUBE_URL}")
        appendLine("LinkedIn: ${IdentityRepository.LINKEDIN_URL}")
    }
    val intent = Intent(Intent.ACTION_SEND).apply {
        type = "text/plain"
        putExtra(Intent.EXTRA_SUBJECT, "Harsh Sanam — Official Digital Identity")
        putExtra(Intent.EXTRA_TEXT, shareText)
    }
    try {
        context.startActivity(Intent.createChooser(intent, "Share Harsh Sanam Identity"))
    } catch (_: Exception) {
        // Safely ignore
    }
}

fun platformIconFor(platformId: String): ImageVector {
    return when (platformId.lowercase()) {
        "instagram" -> Icons.Outlined.CameraAlt
        "youtube" -> Icons.Outlined.PlayCircleOutline
        "linkedin" -> Icons.Outlined.WorkOutline
        else -> Icons.AutoMirrored.Outlined.OpenInNew
    }
}

/**
 * Custom geometric octagonal monogram emblem drawn with precision lines.
 */
@Composable
fun BrandMonogramMark(
    modifier: Modifier = Modifier,
    size: Dp = 32.dp,
    accentColor: Color = AccentViolet,
    primaryColor: Color = PrimaryPurple,
) {
    Canvas(modifier = modifier.size(size)) {
        val w = this.size.width
        val h = this.size.height
        val pad = w * 0.08f
        val cut = w * 0.24f

        val octagon = Path().apply {
            moveTo(pad + cut, pad)
            lineTo(w - pad - cut, pad)
            lineTo(w - pad, pad + cut)
            lineTo(w - pad, h - pad - cut)
            lineTo(w - pad - cut, h - pad)
            lineTo(pad + cut, h - pad)
            lineTo(pad, h - pad - cut)
            lineTo(pad, pad + cut)
            close()
        }

        drawPath(
            path = octagon,
            color = primaryColor.copy(alpha = 0.14f),
        )
        drawPath(
            path = octagon,
            brush = Brush.linearGradient(
                colors = listOf(accentColor, primaryColor),
                start = Offset(0f, 0f),
                end = Offset(w, h),
            ),
            style = Stroke(
                width = w * 0.055f,
                cap = StrokeCap.Square,
                join = StrokeJoin.Miter,
            ),
        )

        // Geometric "H" mark on left half
        val strokeW = w * 0.068f
        val topY = h * 0.30f
        val botY = h * 0.70f
        val midY = h * 0.50f
        val hLeft = w * 0.28f
        val hRight = w * 0.45f

        drawLine(PureWhite, Offset(hLeft, topY), Offset(hLeft, botY), strokeWidth = strokeW, cap = StrokeCap.Square)
        drawLine(PureWhite, Offset(hRight, topY), Offset(hRight, botY), strokeWidth = strokeW, cap = StrokeCap.Square)
        drawLine(PureWhite, Offset(hLeft, midY), Offset(hRight, midY), strokeWidth = strokeW, cap = StrokeCap.Square)

        // Geometric angular "S" mark on right half
        val sLeft = w * 0.56f
        val sRight = w * 0.73f
        val sPath = Path().apply {
            moveTo(sRight, topY)
            lineTo(sLeft, topY)
            lineTo(sLeft, midY)
            lineTo(sRight, midY)
            lineTo(sRight, botY)
            lineTo(sLeft, botY)
        }
        drawPath(
            path = sPath,
            color = accentColor,
            style = Stroke(
                width = strokeW,
                cap = StrokeCap.Square,
                join = StrokeJoin.Miter,
            ),
        )
    }
}

@Composable
fun EditorialSectionHeader(
    index: String,
    eyebrow: String,
    title: String,
    modifier: Modifier = Modifier,
    subtitle: String? = null,
) {
    Column(modifier = modifier.fillMaxWidth()) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            Text(
                text = index,
                style = MaterialTheme.typography.labelMedium,
                color = AccentViolet,
            )
            Box(
                modifier = Modifier
                    .width(24.dp)
                    .height(1.dp)
                    .background(AccentHairline),
            )
            Text(
                text = eyebrow.uppercase(),
                style = MaterialTheme.typography.labelMedium,
                color = SecondaryText,
            )
        }
        Spacer(modifier = Modifier.height(10.dp))
        Text(
            text = title,
            style = MaterialTheme.typography.headlineLarge,
            color = PureWhite,
        )
        if (!subtitle.isNullOrBlank()) {
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodyMedium,
                color = SecondaryText,
            )
        }
    }
}

@Composable
fun LocationPill(
    location: String,
    modifier: Modifier = Modifier,
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(100.dp),
        color = SecondaryBackground,
        border = BorderStroke(1.dp, HairlineBorder),
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp),
        ) {
            Icon(
                imageVector = Icons.Outlined.LocationOn,
                contentDescription = null,
                tint = AccentViolet,
                modifier = Modifier.size(14.dp),
            )
            Text(
                text = location,
                style = MaterialTheme.typography.bodySmall.copy(
                    color = PureWhite.copy(alpha = 0.9f),
                    fontWeight = FontWeight.Medium,
                    letterSpacing = 0.2.sp,
                ),
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
        }
    }
}

@Composable
fun SocialIconRow(
    onOpenUrl: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(4.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        IdentityRepository.socialProfiles.forEach { profile ->
            IconButton(
                onClick = { onOpenUrl(profile.url) },
                modifier = Modifier
                    .border(1.dp, HairlineBorder, RoundedCornerShape(12.dp))
                    .background(SecondaryBackground, RoundedCornerShape(12.dp))
                    .testTag("social_icon_${profile.id}"),
            ) {
                Icon(
                    imageVector = platformIconFor(profile.id),
                    contentDescription = "Open ${profile.platform} profile for ${IdentityRepository.FULL_NAME}",
                    tint = PureWhite,
                    modifier = Modifier.size(20.dp),
                )
            }
        }
    }
}

@Composable
fun EditorialFooter(
    onOpenUrl: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .background(ObsidianBackground)
            .padding(top = 24.dp, bottom = 32.dp),
    ) {
        HorizontalDivider(color = HairlineBorder, thickness = 1.dp)
        Spacer(modifier = Modifier.height(24.dp))
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            BrandMonogramMark(size = 30.dp)
            Column {
                Text(
                    text = IdentityRepository.WORDMARK,
                    style = MaterialTheme.typography.titleMedium.copy(letterSpacing = 2.sp),
                    color = PureWhite,
                )
                Text(
                    text = IdentityRepository.LOCATION,
                    style = MaterialTheme.typography.bodySmall,
                    color = MutedText,
                )
            }
        }
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = "Official central digital identity connecting verified social profiles, original photography, and educational cybersecurity content.",
            style = MaterialTheme.typography.bodySmall,
            color = SecondaryText,
        )
        Spacer(modifier = Modifier.height(16.dp))
        SocialIconRow(onOpenUrl = onOpenUrl)
        Spacer(modifier = Modifier.height(20.dp))
        Text(
            text = "Harsh Sanam  ·  Cybersecurity & Digital Intelligence",
            style = MaterialTheme.typography.labelSmall,
            color = MutedText,
        )
    }
}
