package com.example.data

object IdentityRepository {

    const val FULL_NAME = "Harsh Sanam"
    const val WORDMARK = "HARSH SANAM"
    const val PROFESSIONAL_TITLE = "Cybersecurity & Digital Intelligence Creator"
    const val JOB_TITLE_SCHEMA = "Cybersecurity Content Creator"
    const val HERO_SUBTITLE = "Cybersecurity & Digital Intelligence"
    const val HERO_STATEMENT =
        "Exploring the digital world. Understanding emerging threats. Making cybersecurity knowledge accessible."
    const val LOCATION = "Quetta, Balochistan, Pakistan"
    const val CITY = "Quetta"
    const val REGION = "Balochistan"
    const val COUNTRY = "Pakistan"
    const val COUNTRY_CODE = "PK"
    const val PORTRAIT_ALT_MAIN =
        "Harsh Sanam, cybersecurity and digital intelligence creator from Quetta, Pakistan."
    const val PORTRAIT_ALT_SECONDARY =
        "Harsh Sanam portrait wearing dark textured shirt, cybersecurity creator based in Quetta, Balochistan, Pakistan."
    const val PORTRAIT_FILENAME_MAIN = "harsh-sanam-cybersecurity.jpg"

    const val INSTAGRAM_URL =
        "https://www.instagram.com/whoisharsh.sanam?fqnt=OTN0NjQ3ZXpjcmN5"
    const val LINKEDIN_URL =
        "https://www.linkedin.com/in/harsh-sanam-baa8a0385?utm_source=share_via&utm_content=profile&utm_medium=member_android"
    const val YOUTUBE_URL =
        "https://youtube.com/@cybersecuritywithharsh?si=_D8FDrDGOn3pyyVI"

    val aboutParagraphs: List<String> = listOf(
        "I am Harsh Sanam, a cybersecurity and digital intelligence creator based in Quetta, Balochistan, Pakistan. My work centers on understanding how modern digital systems behave, how emerging threats take shape, and how everyday users can protect themselves online.",
        "I am deeply interested in dark web intelligence, digital forensics, threat research, and online privacy. Rather than treating security as an intimidating field reserved for specialists, I focus on breaking down complex technical concepts into clear, structured explanations.",
        "Through educational videos, research-based explainers, and technology breakdowns across YouTube, Instagram, and LinkedIn, I aim to build practical digital safety awareness grounded in clarity and credibility.",
        "This space serves as my central digital identity — connecting my real portrait, my areas of focus, my educational content, and my official social channels in one consistent, verifiable place.",
    )

    val identityPrinciples: List<Pair<String, String>> = listOf(
        "Clarity over jargon" to "Explaining threat patterns and defense habits in plain, structured language.",
        "Evidence before hype" to "Focusing on verifiable mechanics rather than fear-driven headlines.",
        "Privacy by default" to "Encouraging practical habits that strengthen personal digital hygiene.",
    )

    val socialProfiles: List<SocialProfile> = listOf(
        SocialProfile(
            id = "instagram",
            platform = "Instagram",
            handle = "@whoisharsh.sanam",
            roleLabel = "Short-form security explainers",
            description = "Visual breakdowns, digital safety reminders, and concise cybersecurity awareness posts.",
            url = INSTAGRAM_URL,
        ),
        SocialProfile(
            id = "youtube",
            platform = "YouTube",
            handle = "@cybersecuritywithharsh",
            roleLabel = "Educational video breakdowns",
            description = "Longer-form explanations covering cybersecurity fundamentals, online threats, and technology.",
            url = YOUTUBE_URL,
        ),
        SocialProfile(
            id = "linkedin",
            platform = "LinkedIn",
            handle = "Harsh Sanam",
            roleLabel = "Professional identity & updates",
            description = "Professional connections, topic notes, and digital intelligence discussions.",
            url = LINKEDIN_URL,
        ),
    )

    val focusDomains: List<FocusDomain> = listOf(
        FocusDomain(
            index = "01",
            title = "Cybersecurity",
            shortTag = "DEFENSE",
            summary = "Exploring how networks, accounts, and everyday software are secured against modern attacks — and the foundational habits that reduce personal and organizational risk.",
            keyTopics = listOf("Account hardening", "Network hygiene", "Phishing awareness", "Incident readiness"),
        ),
        FocusDomain(
            index = "02",
            title = "Dark Web Intelligence",
            shortTag = "OSINT",
            summary = "Understanding the structure of hidden services, anonymity networks, and how open-source awareness helps explain where leaked credentials and cyber risks circulate.",
            keyTopics = listOf("Anonymity networks", "Credential exposure", "Threat awareness", "Responsible research"),
        ),
        FocusDomain(
            index = "03",
            title = "Digital Forensics",
            shortTag = "EVIDENCE",
            summary = "Studying the principles of digital artifacts, metadata trails, log timelines, and careful preservation of technical evidence across devices and online services.",
            keyTopics = listOf("Metadata analysis", "Timeline reconstruction", "Artifact hygiene", "Integrity verification"),
        ),
        FocusDomain(
            index = "04",
            title = "Threat Research",
            shortTag = "ANALYSIS",
            summary = "Observing emerging attack vectors, social engineering playbooks, and shifting malware behaviors to translate technical signals into understandable public guidance.",
            keyTopics = listOf("Social engineering", "Scam mechanics", "Emerging vectors", "Pattern analysis"),
        ),
        FocusDomain(
            index = "05",
            title = "Digital Privacy",
            shortTag = "PRIVACY",
            summary = "Examining tracking ecosystems, browser footprints, encryption fundamentals, and practical settings that give individuals stronger control over their personal data.",
            keyTopics = listOf("Tracking resistance", "Encryption basics", "Permission audits", "Footprint reduction"),
        ),
        FocusDomain(
            index = "06",
            title = "Artificial Intelligence & Technology",
            shortTag = "AI & TECH",
            summary = "Investigating how artificial intelligence shapes both defense and misuse — from deepfake verification challenges to smarter defensive workflows and safer daily tech.",
            keyTopics = listOf("Deepfake awareness", "AI-assisted scams", "Safe tool adoption", "Tech literacy"),
        ),
    )

    val editorialEntries: List<EditorialEntry> = listOf(
        EditorialEntry(
            id = "account-security-baseline",
            index = "01",
            format = ContentFormat.GUIDE,
            domain = "Cybersecurity",
            title = "A Practical Account Security Baseline for Everyday Users",
            excerpt = "Why most compromises begin with reused passwords and weak recovery paths — and a calm checklist to close the common gaps first.",
            readTime = "4 min read",
            sections = listOf(
                ArticleSection(
                    heading = "Start with the highest-value accounts",
                    body = "Your primary email address acts as the reset key for almost every other service you use. Securing email first multiplies the protection across social profiles, banking, and cloud storage.",
                ),
                ArticleSection(
                    heading = "Move beyond memorable passwords",
                    body = "Reusing a single password means a leak on a minor site immediately puts major accounts at risk. Unique passphrases generated per service prevent automated credential-stuffing attacks from cascading.",
                ),
                ArticleSection(
                    heading = "Prefer app-based or hardware multi-factor authentication",
                    body = "Whenever supported, authenticator apps or passkeys resist interception far more reliably than SMS codes. Keep backup recovery codes stored safely offline so lockouts stay recoverable.",
                ),
            ),
            keyTakeaways = listOf(
                "Lock down your primary email account before secondary apps.",
                "Never reuse passwords across unrelated websites.",
                "Review active login sessions and recovery phone numbers periodically.",
            ),
            channelPlatform = "YouTube",
            channelUrl = YOUTUBE_URL,
        ),
        EditorialEntry(
            id = "understanding-dark-web-myths",
            index = "02",
            format = ContentFormat.EXPLAINER,
            domain = "Dark Web Intelligence",
            title = "Surface Web, Deep Web, and Dark Web: Separating Fact from Myth",
            excerpt = "A clear structural breakdown of the three layers of the internet, why privacy networks exist, and what everyday users actually need to understand.",
            readTime = "5 min read",
            sections = listOf(
                ArticleSection(
                    heading = "The deep web is mostly ordinary",
                    body = "The deep web simply refers to pages not indexed by search engines — email inboxes, private dashboards, banking portals, and internal documents. Almost everyone uses it daily without noticing.",
                ),
                ArticleSection(
                    heading = "How overlay networks create anonymity",
                    body = "Dark web sites run on specialized overlay networks such as Tor that route encrypted traffic through multiple relays. While this architecture supports legitimate privacy use cases, it also attracts illicit marketplaces.",
                ),
                ArticleSection(
                    heading = "Focus on personal exposure, not sensationalism",
                    body = "For most individuals, the practical concern is not browsing hidden directories — it is understanding how leaked passwords, phishing kits, and compromised data from ordinary breaches move downstream.",
                ),
            ),
            keyTakeaways = listOf(
                "Deep web means unindexed private pages, not illegal content.",
                "Strong personal hygiene neutralizes most credential-leak risks.",
                "Approach sensational dark web claims with critical skepticism.",
            ),
            channelPlatform = "Instagram",
            channelUrl = INSTAGRAM_URL,
        ),
        EditorialEntry(
            id = "digital-footprints-metadata",
            index = "03",
            format = ContentFormat.GUIDE,
            domain = "Digital Forensics",
            title = "What Metadata Reveals About Everyday Files and Photos",
            excerpt = "Images, documents, and PDFs quietly carry creation timestamps, device models, and sometimes location coordinates. Here is why digital hygiene starts before you hit send.",
            readTime = "4 min read",
            sections = listOf(
                ArticleSection(
                    heading = "Hidden context inside ordinary uploads",
                    body = "Modern smartphones and office editors embed EXIF and document properties to help organize files. That same context can reveal camera hardware, software versions, author names, and exact timestamps.",
                ),
                ArticleSection(
                    heading = "Why forensic investigators check metadata first",
                    body = "In digital forensics, file metadata helps establish chronological context and check whether a document appears edited or re-saved. Understanding those traces also teaches regular users how to share more thoughtfully.",
                ),
                ArticleSection(
                    heading = "Simple habits before public sharing",
                    body = "Check whether messaging platforms preserve original metadata, strip location tags before publishing original images publicly, and verify document properties on sensitive attachments.",
                ),
            ),
            keyTakeaways = listOf(
                "Files often store more than their visible pixels or text.",
                "Disable unnecessary location tagging for public photography.",
                "Treat original uncompressed uploads with extra care.",
            ),
            channelPlatform = "LinkedIn",
            channelUrl = LINKEDIN_URL,
        ),
        EditorialEntry(
            id = "ai-social-engineering",
            index = "04",
            format = ContentFormat.VIDEO,
            domain = "Artificial Intelligence & Technology",
            title = "Spotting Modern Social Engineering in the Age of AI",
            excerpt = "Grammatical errors used to be a reliable red flag for phishing. As generated text and voice cloning improve, verification habits must evolve too.",
            readTime = "5 min read",
            sections = listOf(
                ArticleSection(
                    heading = "Urgency remains the core lever",
                    body = "Even when wording looks polished and natural, social engineering still relies on emotional pressure — urgent account warnings, surprise opportunities, or requests to bypass normal verification.",
                ),
                ArticleSection(
                    heading = "Verify through an independent channel",
                    body = "If a message claims to come from a bank, colleague, or friend asking for money or codes, pause and contact them using a number or official app you already trust — never the link inside the message.",
                ),
                ArticleSection(
                    heading = "Guard your public audio and personal details",
                    body = "Recognizing how small public clues make impersonation more convincing encourages healthier sharing boundaries across social media profiles.",
                ),
            ),
            keyTakeaways = listOf(
                "Clean grammar no longer guarantees a message is authentic.",
                "Always verify high-stakes requests through a second channel.",
                "Urgency and secrecy are stronger warning signs than typos.",
            ),
            channelPlatform = "YouTube",
            channelUrl = YOUTUBE_URL,
        ),
        EditorialEntry(
            id = "android-privacy-audit",
            index = "05",
            format = ContentFormat.SOCIAL,
            domain = "Digital Privacy",
            title = "Five-Minute Android Privacy Checkup",
            excerpt = "A concise walkthrough of permissions, unused apps, and notification previews you can audit right from your phone settings.",
            readTime = "3 min read",
            sections = listOf(
                ArticleSection(
                    heading = "Review high-sensitivity permissions",
                    body = "Check which apps hold access to your microphone, camera, contacts, and precise location. Set location to approximate or 'while using' whenever full precision is unnecessary.",
                ),
                ArticleSection(
                    heading = "Prune forgotten applications",
                    body = "Unused apps still consume background resources and remain potential notification or update risks. Removing apps you no longer rely on simplifies your personal attack surface.",
                ),
                ArticleSection(
                    heading = "Keep lock-screen notifications restrained",
                    body = "Hiding sensitive preview text on the lock screen prevents verification codes and private messages from being read if your phone rests face up.",
                ),
            ),
            keyTakeaways = listOf(
                "Audit camera, microphone, and location permissions quarterly.",
                "Uninstall abandoned apps instead of letting them sit idle.",
                "Restrict lock-screen previews for verification and messaging apps.",
            ),
            channelPlatform = "Instagram",
            channelUrl = INSTAGRAM_URL,
        ),
    )

    val searchQueriesTargeted: List<String> = listOf(
        "Harsh Sanam",
        "Harsh Sanam Cybersecurity",
        "Harsh Sanam Quetta",
        "Harsh Sanam Pakistan",
        "Harsh Sanam Digital Forensics",
    )

    val seoArtifacts: List<SeoArtifact> = listOf(
        SeoArtifact(
            id = "json_ld",
            label = "Person JSON-LD",
            filename = "person-schema.json",
            description = "Valid Schema.org Person structured data linking your name, portrait, location, verified focus areas, and exact social profiles.",
            code = """
<script type="application/ld+json">
{
  "@context": "https://schema.org",
  "@type": "Person",
  "name": "Harsh Sanam",
  "url": "https://YOUR-DOMAIN.com/",
  "image": {
    "@type": "ImageObject",
    "url": "https://YOUR-DOMAIN.com/images/harsh-sanam-cybersecurity.jpg",
    "caption": "Harsh Sanam, cybersecurity and digital intelligence creator from Quetta, Pakistan."
  },
  "jobTitle": "Cybersecurity Content Creator",
  "description": "Harsh Sanam is a cybersecurity and digital intelligence creator based in Quetta, Balochistan, Pakistan, sharing educational content on cybersecurity, dark web intelligence, digital forensics, threat research, digital privacy, and AI.",
  "address": {
    "@type": "PostalAddress",
    "addressLocality": "Quetta",
    "addressRegion": "Balochistan",
    "addressCountry": "PK"
  },
  "sameAs": [
    "$INSTAGRAM_URL",
    "$LINKEDIN_URL",
    "$YOUTUBE_URL"
  ],
  "knowsAbout": [
    "Cybersecurity",
    "Dark Web Intelligence",
    "Digital Forensics",
    "Threat Research",
    "Digital Privacy",
    "Artificial Intelligence"
  ]
}
</script>
            """.trimIndent(),
        ),
        SeoArtifact(
            id = "meta_tags",
            label = "HTML Meta",
            filename = "index-head.html",
            description = "Canonical, Open Graph, and Twitter/X preview metadata using your original portrait for consistent social and search presentation.",
            code = """
<title>Harsh Sanam — Cybersecurity &amp; Digital Intelligence Creator</title>
<meta name="description" content="Official digital identity of Harsh Sanam, a cybersecurity and digital intelligence creator from Quetta, Balochistan, Pakistan covering threat research, digital forensics, dark web intelligence, privacy, and AI." />
<link rel="canonical" href="https://YOUR-DOMAIN.com/" />
<meta name="robots" content="index, follow, max-image-preview:large" />

<!-- Open Graph -->
<meta property="og:type" content="profile" />
<meta property="og:title" content="Harsh Sanam — Cybersecurity &amp; Digital Intelligence" />
<meta property="og:description" content="Exploring the digital world. Understanding emerging threats. Making cybersecurity knowledge accessible." />
<meta property="og:url" content="https://YOUR-DOMAIN.com/" />
<meta property="og:image" content="https://YOUR-DOMAIN.com/images/harsh-sanam-cybersecurity.jpg" />
<meta property="og:image:alt" content="Harsh Sanam, cybersecurity and digital intelligence creator from Quetta, Pakistan." />

<!-- Twitter / X -->
<meta name="twitter:card" content="summary_large_image" />
<meta name="twitter:title" content="Harsh Sanam — Cybersecurity &amp; Digital Intelligence" />
<meta name="twitter:description" content="Official site of Harsh Sanam, cybersecurity creator from Quetta, Pakistan." />
<meta name="twitter:image" content="https://YOUR-DOMAIN.com/images/harsh-sanam-cybersecurity.jpg" />
            """.trimIndent(),
        ),
        SeoArtifact(
            id = "sitemap",
            label = "Sitemap XML",
            filename = "sitemap.xml",
            description = "Image-enabled sitemap exposing your canonical page and original portrait directly to Google Search and Google Images.",
            code = """
<?xml version="1.0" encoding="UTF-8"?>
<urlset xmlns="http://www.sitemaps.org/schemas/sitemap/0.9"
        xmlns:image="http://www.google.com/schemas/sitemap-image/1.1">
  <url>
    <loc>https://YOUR-DOMAIN.com/</loc>
    <changefreq>monthly</changefreq>
    <priority>1.0</priority>
    <image:image>
      <image:loc>https://YOUR-DOMAIN.com/images/harsh-sanam-cybersecurity.jpg</image:loc>
      <image:title>Harsh Sanam — Cybersecurity &amp; Digital Intelligence</image:title>
      <image:caption>Harsh Sanam, cybersecurity and digital intelligence creator from Quetta, Pakistan.</image:caption>
    </image:image>
  </url>
</urlset>
            """.trimIndent(),
        ),
        SeoArtifact(
            id = "robots",
            label = "Robots.txt",
            filename = "robots.txt",
            description = "Clean crawler rules welcoming Googlebot and Googlebot-Image with your sitemap location declared.",
            code = """
User-agent: *
Allow: /

User-agent: Googlebot-Image
Allow: /images/

Sitemap: https://YOUR-DOMAIN.com/sitemap.xml
            """.trimIndent(),
        ),
    )

    val deploymentSteps: List<DeploymentStep> = listOf(
        DeploymentStep(
            index = "01",
            title = "Prepare your domain & files",
            instruction = "Replace https://YOUR-DOMAIN.com/ in the copied JSON-LD, meta tags, sitemap.xml, and robots.txt with your real Pages or custom domain URL.",
        ),
        DeploymentStep(
            index = "02",
            title = "Upload your portrait unchanged",
            instruction = "Host your original photo at /images/harsh-sanam-cybersecurity.jpg with the descriptive ALT text so Google Images can crawl it clearly.",
        ),
        DeploymentStep(
            index = "03",
            title = "Push to GitHub from Android",
            instruction = "Create a public or private GitHub repository in your mobile browser and upload your project files (index.html, src/, public/sitemap.xml, public/robots.txt).",
        ),
        DeploymentStep(
            index = "04",
            title = "Connect Cloudflare Pages Free",
            instruction = "Log into Cloudflare Dashboard -> Workers & Pages -> Create -> Connect GitHub. Set build command to npm run build and output directory to dist.",
        ),
        DeploymentStep(
            index = "05",
            title = "Verify in Google Search Console",
            instruction = "Submit your canonical URL and sitemap.xml, then link your live site URL inside your Instagram, LinkedIn, and YouTube bios for consistent cross-verification.",
        ),
    )
}
