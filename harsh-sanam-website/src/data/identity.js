export const IDENTITY = {
  fullName: 'Harsh Sanam',
  wordmark: 'HARSH SANAM',
  title: 'Cybersecurity & Digital Intelligence Creator',
  heroSubtitle: 'Cybersecurity & Digital Intelligence',
  heroStatement:
    'Exploring the digital world. Understanding emerging threats. Making cybersecurity knowledge accessible.',
  location: 'Quetta, Balochistan, Pakistan',
  portraitMain: {
    src: '/images/harsh-sanam-cybersecurity.jpg',
    alt: 'Harsh Sanam, cybersecurity and digital intelligence creator from Quetta, Pakistan.',
    width: 1000,
    height: 1120,
  },
  portraitSecondary: {
    src: '/images/harsh-sanam-portrait.jpg',
    alt: 'Harsh Sanam portrait, cybersecurity and digital forensics creator based in Quetta, Balochistan, Pakistan.',
    width: 800,
    height: 1100,
  },
};

export const SOCIAL_PROFILES = [
  {
    id: 'instagram',
    platform: 'Instagram',
    handle: '@whoisharsh.sanam',
    description:
      'Visual breakdowns, digital safety reminders, and concise cybersecurity awareness posts.',
    url: 'https://www.instagram.com/whoisharsh.sanam?fqnt=OTN0NjQ3ZXpjcmN5',
  },
  {
    id: 'youtube',
    platform: 'YouTube',
    handle: '@cybersecuritywithharsh',
    description:
      'Longer-form explanations covering cybersecurity fundamentals, online threats, and technology.',
    url: 'https://youtube.com/@cybersecuritywithharsh?si=_D8FDrDGOn3pyyVI',
  },
  {
    id: 'linkedin',
    platform: 'LinkedIn',
    handle: 'Harsh Sanam',
    description:
      'Professional connections, topic notes, and digital intelligence discussions.',
    url: 'https://www.linkedin.com/in/harsh-sanam-baa8a0385?utm_source=share_via&utm_content=profile&utm_medium=member_android',
  },
];

export const ABOUT_PARAGRAPHS = [
  'I am Harsh Sanam, a cybersecurity and digital intelligence creator based in Quetta, Balochistan, Pakistan. My work centers on understanding how modern digital systems behave, how emerging threats take shape, and how everyday users can protect themselves online.',
  'I am deeply interested in dark web intelligence, digital forensics, threat research, and online privacy. Rather than treating security as an intimidating field reserved for specialists, I focus on breaking down complex technical concepts into clear, structured explanations.',
  'Through educational videos, research-based explainers, and technology breakdowns across YouTube, Instagram, and LinkedIn, I aim to build practical digital safety awareness grounded in clarity and credibility.',
  'This website serves as my central official digital identity — connecting my real portrait, areas of focus, educational content, and verified social channels in one consistent, crawlable place.',
];

export const PRINCIPLES = [
  {
    title: 'Clarity over jargon',
    text: 'Explaining threat patterns and defense habits in plain, structured language.',
  },
  {
    title: 'Evidence before hype',
    text: 'Focusing on verifiable mechanics rather than fear-driven headlines.',
  },
  {
    title: 'Privacy by default',
    text: 'Encouraging practical habits that strengthen personal digital hygiene.',
  },
];

export const FOCUS_AREAS = [
  {
    index: '01',
    icon: 'shield',
    title: 'Cybersecurity',
    summary:
      'Exploring how networks, accounts, and everyday software are secured against modern attacks — and the foundational habits that reduce personal and organizational risk.',
    topics: ['Account hardening', 'Network hygiene', 'Phishing awareness', 'Incident readiness'],
  },
  {
    index: '02',
    icon: 'explore',
    title: 'Dark Web Intelligence',
    summary:
      'Understanding the structure of hidden services, anonymity networks, and how open-source awareness helps explain where leaked credentials and cyber risks circulate.',
    topics: ['Anonymity networks', 'Credential exposure', 'Threat awareness', 'Responsible research'],
  },
  {
    index: '03',
    icon: 'fingerprint',
    title: 'Digital Forensics',
    summary:
      'Studying the principles of digital artifacts, metadata trails, log timelines, and careful preservation of technical evidence across devices and online services.',
    topics: ['Metadata analysis', 'Timeline reconstruction', 'Artifact hygiene', 'Integrity verification'],
  },
  {
    index: '04',
    icon: 'radar',
    title: 'Threat Research',
    summary:
      'Observing emerging attack vectors, social engineering playbooks, and shifting malware behaviors to translate technical signals into understandable public guidance.',
    topics: ['Social engineering', 'Scam mechanics', 'Emerging vectors', 'Pattern analysis'],
  },
  {
    index: '05',
    icon: 'lock',
    title: 'Digital Privacy',
    summary:
      'Examining tracking ecosystems, browser footprints, encryption fundamentals, and practical settings that give individuals stronger control over their personal data.',
    topics: ['Tracking resistance', 'Encryption basics', 'Permission audits', 'Footprint reduction'],
  },
  {
    index: '06',
    icon: 'cpu',
    title: 'Artificial Intelligence & Technology',
    summary:
      'Investigating how artificial intelligence shapes both defense and misuse — from deepfake verification challenges to smarter defensive workflows and safer daily tech.',
    topics: ['Deepfake awareness', 'AI-assisted scams', 'Safe tool adoption', 'Tech literacy'],
  },
];

export const CONTENT_FORMATS = [
  'All',
  'Digital Safety Guide',
  'Tech Explainer',
  'Video Series',
  'Instagram Brief',
];

export const ARTICLES = [
  {
    id: 'account-security-baseline',
    format: 'Digital Safety Guide',
    domain: 'Cybersecurity',
    readTime: '4 min read',
    title: 'A Practical Account Security Baseline for Everyday Users',
    excerpt:
      'Why most compromises begin with reused passwords and weak recovery paths — and a calm checklist to close the common gaps first.',
    sections: [
      {
        heading: 'Start with the highest-value accounts',
        body: 'Your primary email address acts as the reset key for almost every other service you use. Securing email first multiplies the protection across social profiles, banking, and cloud storage.',
      },
      {
        heading: 'Move beyond memorable passwords',
        body: 'Reusing a single password means a leak on a minor site immediately puts major accounts at risk. Unique passphrases generated per service prevent automated credential-stuffing attacks from cascading.',
      },
      {
        heading: 'Prefer app-based or hardware multi-factor authentication',
        body: 'Whenever supported, authenticator apps or passkeys resist interception far more reliably than SMS codes. Keep backup recovery codes stored safely offline so lockouts stay recoverable.',
      },
    ],
    takeaways: [
      'Lock down your primary email account before secondary apps.',
      'Never reuse passwords across unrelated websites.',
      'Review active login sessions and recovery phone numbers periodically.',
    ],
    channelPlatform: 'YouTube',
    channelUrl: SOCIAL_PROFILES[1].url,
  },
  {
    id: 'understanding-dark-web-myths',
    format: 'Tech Explainer',
    domain: 'Dark Web Intelligence',
    readTime: '5 min read',
    title: 'Surface Web, Deep Web, and Dark Web: Separating Fact from Myth',
    excerpt:
      'A clear structural breakdown of the three layers of the internet, why privacy networks exist, and what everyday users actually need to understand.',
    sections: [
      {
        heading: 'The deep web is mostly ordinary',
        body: 'The deep web simply refers to pages not indexed by search engines — email inboxes, private dashboards, banking portals, and internal documents. Almost everyone uses it daily without noticing.',
      },
      {
        heading: 'How overlay networks create anonymity',
        body: 'Dark web sites run on specialized overlay networks such as Tor that route encrypted traffic through multiple relays. While this architecture supports legitimate privacy use cases, it also attracts illicit marketplaces.',
      },
      {
        heading: 'Focus on personal exposure, not sensationalism',
        body: 'For most individuals, the practical concern is not browsing hidden directories — it is understanding how leaked passwords, phishing kits, and compromised data from ordinary breaches move downstream.',
      },
    ],
    takeaways: [
      'Deep web means unindexed private pages, not illegal content.',
      'Strong personal hygiene neutralizes most credential-leak risks.',
      'Approach sensational dark web claims with critical skepticism.',
    ],
    channelPlatform: 'Instagram',
    channelUrl: SOCIAL_PROFILES[0].url,
  },
  {
    id: 'digital-footprints-metadata',
    format: 'Digital Safety Guide',
    domain: 'Digital Forensics',
    readTime: '4 min read',
    title: 'What Metadata Reveals About Everyday Files and Photos',
    excerpt:
      'Images, documents, and PDFs quietly carry creation timestamps, device models, and sometimes location coordinates. Here is why digital hygiene starts before you hit send.',
    sections: [
      {
        heading: 'Hidden context inside ordinary uploads',
        body: 'Modern smartphones and office editors embed EXIF and document properties to help organize files. That same context can reveal camera hardware, software versions, author names, and exact timestamps.',
      },
      {
        heading: 'Why forensic investigators check metadata first',
        body: 'In digital forensics, file metadata helps establish chronological context and check whether a document appears edited or re-saved. Understanding those traces also teaches regular users how to share more thoughtfully.',
      },
      {
        heading: 'Simple habits before public sharing',
        body: 'Check whether messaging platforms preserve original metadata, strip location tags before publishing original images publicly, and verify document properties on sensitive attachments.',
      },
    ],
    takeaways: [
      'Files often store more than their visible pixels or text.',
      'Disable unnecessary location tagging for public photography.',
      'Treat original uncompressed uploads with extra care.',
    ],
    channelPlatform: 'LinkedIn',
    channelUrl: SOCIAL_PROFILES[2].url,
  },
  {
    id: 'ai-social-engineering',
    format: 'Video Series',
    domain: 'Artificial Intelligence & Technology',
    readTime: '5 min read',
    title: 'Spotting Modern Social Engineering in the Age of AI',
    excerpt:
      'Grammatical errors used to be a reliable red flag for phishing. As generated text and voice cloning improve, verification habits must evolve too.',
    sections: [
      {
        heading: 'Urgency remains the core lever',
        body: 'Even when wording looks polished and natural, social engineering still relies on emotional pressure — urgent account warnings, surprise opportunities, or requests to bypass normal verification.',
      },
      {
        heading: 'Verify through an independent channel',
        body: 'If a message claims to come from a bank, colleague, or friend asking for money or codes, pause and contact them using a number or official app you already trust — never the link inside the message.',
      },
      {
        heading: 'Guard your public audio and personal details',
        body: 'Recognizing how small public clues make impersonation more convincing encourages healthier sharing boundaries across social media profiles.',
      },
    ],
    takeaways: [
      'Clean grammar no longer guarantees a message is authentic.',
      'Always verify high-stakes requests through a second channel.',
      'Urgency and secrecy are stronger warning signs than typos.',
    ],
    channelPlatform: 'YouTube',
    channelUrl: SOCIAL_PROFILES[1].url,
  },
  {
    id: 'android-privacy-audit',
    format: 'Instagram Brief',
    domain: 'Digital Privacy',
    readTime: '3 min read',
    title: 'Five-Minute Android Privacy Checkup',
    excerpt:
      'A concise walkthrough of permissions, unused apps, and notification previews you can audit right from your phone settings.',
    sections: [
      {
        heading: 'Review high-sensitivity permissions',
        body: 'Check which apps hold access to your microphone, camera, contacts, and precise location. Set location to approximate or "while using" whenever full precision is unnecessary.',
      },
      {
        heading: 'Prune forgotten applications',
        body: 'Unused apps still consume background resources and remain potential notification or update risks. Removing apps you no longer rely on simplifies your personal attack surface.',
      },
      {
        heading: 'Keep lock-screen notifications restrained',
        body: 'Hiding sensitive preview text on the lock screen prevents verification codes and private messages from being read if your phone rests face up.',
      },
    ],
    takeaways: [
      'Audit camera, microphone, and location permissions quarterly.',
      'Uninstall abandoned apps instead of letting them sit idle.',
      'Restrict lock-screen previews for verification and messaging apps.',
    ],
    channelPlatform: 'Instagram',
    channelUrl: SOCIAL_PROFILES[0].url,
  },
];
