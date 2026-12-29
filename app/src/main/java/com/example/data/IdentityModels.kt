package com.example.data

import androidx.compose.runtime.Immutable

enum class IdentityTab(val route: String) {
    HOME("home"),
    FOCUS("focus"),
    RESEARCH("research"),
    SEO("seo"),
    CONNECT("connect"),
}

@Immutable
data class SocialProfile(
    val id: String,
    val platform: String,
    val handle: String,
    val roleLabel: String,
    val description: String,
    val url: String,
)

@Immutable
data class FocusDomain(
    val index: String,
    val title: String,
    val shortTag: String,
    val summary: String,
    val keyTopics: List<String>,
)

enum class ContentFormat(val label: String) {
    GUIDE("Digital Safety Guide"),
    EXPLAINER("Tech Explainer"),
    VIDEO("Video Series"),
    SOCIAL("Instagram Brief"),
}

@Immutable
data class ArticleSection(
    val heading: String,
    val body: String,
)

@Immutable
data class EditorialEntry(
    val id: String,
    val index: String,
    val format: ContentFormat,
    val domain: String,
    val title: String,
    val excerpt: String,
    val readTime: String,
    val sections: List<ArticleSection>,
    val keyTakeaways: List<String>,
    val channelPlatform: String,
    val channelUrl: String,
)

@Immutable
data class SeoArtifact(
    val id: String,
    val label: String,
    val filename: String,
    val description: String,
    val code: String,
)

@Immutable
data class DeploymentStep(
    val index: String,
    val title: String,
    val instruction: String,
)
