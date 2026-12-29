import { useEffect, useState } from 'react';
import { motion } from 'framer-motion';
import { ArrowRight, MapPin, ShieldCheck } from 'lucide-react';
import { IDENTITY, SOCIAL_PROFILES } from '../data/identity.js';
import { SimpleBrandIcon } from './Icons.jsx';

const STRIP_PHRASES = [
  'whoami -> harsh-sanam',
  'focus  -> forensics · threat-intel · privacy',
  'base   -> quetta, balochistan, pakistan',
];

export function Hero() {
  const [phraseIndex, setPhraseIndex] = useState(0);
  const [typed, setTyped] = useState('');

  useEffect(() => {
    const full = STRIP_PHRASES[phraseIndex];
    let charIdx = 0;
    let timeoutId;

    const tick = () => {
      charIdx += 1;
      setTyped(full.slice(0, charIdx));
      if (charIdx < full.length) {
        timeoutId = window.setTimeout(tick, 34);
      } else {
        timeoutId = window.setTimeout(() => {
          setPhraseIndex((prev) => (prev + 1) % STRIP_PHRASES.length);
        }, 2400);
      }
    };

    setTyped('');
    timeoutId = window.setTimeout(tick, 180);
    return () => window.clearTimeout(timeoutId);
  }, [phraseIndex]);

  const instagram = SOCIAL_PROFILES.find((p) => p.id === 'instagram');
  const linkedin = SOCIAL_PROFILES.find((p) => p.id === 'linkedin');

  return (
    <section id="top" className="hero">
      <motion.div
        className="hero-glow"
        aria-hidden="true"
        animate={{
          x: [0, -24, 0],
          y: [0, 18, 0],
          opacity: [0.85, 1, 0.85],
        }}
        transition={{
          duration: 12,
          repeat: Infinity,
          ease: 'easeInOut',
        }}
      />

      <div className="container hero-grid">
        <div>
          <motion.div
            className="status-bar"
            initial={{ opacity: 0, y: 12 }}
            animate={{ opacity: 1, y: 0 }}
            transition={{ duration: 0.45, ease: [0.22, 1, 0.36, 1] }}
          >
            <span className="status-dot" aria-hidden="true" />
            <span>Digital Identity</span>
            <span style={{ opacity: 0.35 }}>//</span>
            <span style={{ display: 'inline-flex', alignItems: 'center', gap: 5 }}>
              <MapPin size={12} aria-hidden="true" />
              {IDENTITY.shortLocation}, PK
            </span>
          </motion.div>

          <motion.h1
            className="hero-name"
            initial={{ opacity: 0, y: 18 }}
            animate={{ opacity: 1, y: 0 }}
            transition={{ duration: 0.55, delay: 0.08, ease: [0.22, 1, 0.36, 1] }}
          >
            {IDENTITY.wordmark}
          </motion.h1>

          <motion.p
            className="hero-headline"
            initial={{ opacity: 0, y: 16 }}
            animate={{ opacity: 1, y: 0 }}
            transition={{ duration: 0.55, delay: 0.16, ease: [0.22, 1, 0.36, 1] }}
          >
            {IDENTITY.heroHeadline}
          </motion.p>

          <motion.p
            className="hero-subline"
            initial={{ opacity: 0, y: 14 }}
            animate={{ opacity: 1, y: 0 }}
            transition={{ duration: 0.5, delay: 0.24, ease: [0.22, 1, 0.36, 1] }}
          >
            {IDENTITY.heroSubheading}
          </motion.p>

          <motion.p
            className="hero-statement"
            initial={{ opacity: 0, y: 14 }}
            animate={{ opacity: 1, y: 0 }}
            transition={{ duration: 0.5, delay: 0.3, ease: [0.22, 1, 0.36, 1] }}
          >
            {IDENTITY.heroStatement}
          </motion.p>

          <motion.div
            className="hero-buttons"
            initial={{ opacity: 0, y: 14 }}
            animate={{ opacity: 1, y: 0 }}
            transition={{ duration: 0.5, delay: 0.36, ease: [0.22, 1, 0.36, 1] }}
          >
            <a href="#research" className="btn btn-primary">
              <span>Explore My Work</span>
              <ArrowRight size={17} aria-hidden="true" />
            </a>
            {instagram && (
              <a
                href={instagram.url}
                target="_blank"
                rel="noopener noreferrer"
                className="btn btn-outline"
              >
                <SimpleBrandIcon name="instagram" size={16} />
                <span>Instagram</span>
              </a>
            )}
            {linkedin && (
              <a
                href={linkedin.url}
                target="_blank"
                rel="noopener noreferrer"
                className="btn btn-outline"
              >
                <SimpleBrandIcon name="linkedin" size={16} />
                <span>LinkedIn</span>
              </a>
            )}
          </motion.div>

          <motion.div
            className="hero-terminal-strip"
            initial={{ opacity: 0, y: 12 }}
            animate={{ opacity: 1, y: 0 }}
            transition={{ duration: 0.5, delay: 0.44, ease: [0.22, 1, 0.36, 1] }}
            aria-label="Animated identity terminal readout"
          >
            <span className="prompt-user">harsh@lab:~$</span>
            <span>
              {typed}
              <span className="typed-cursor" aria-hidden="true" />
            </span>
          </motion.div>
        </div>

        <motion.figure
          className="portrait-dossier"
          initial={{ opacity: 0, scale: 0.96, y: 18 }}
          animate={{ opacity: 1, scale: 1, y: 0 }}
          transition={{ duration: 0.65, delay: 0.14, ease: [0.22, 1, 0.36, 1] }}
        >
          <span className="corner-tick tick-tl" aria-hidden="true" />
          <span className="corner-tick tick-br" aria-hidden="true" />

          <div className="portrait-frame">
            <img
              src={IDENTITY.portraitMain.src}
              alt={IDENTITY.portraitMain.alt}
              title={IDENTITY.portraitMain.title}
              width={IDENTITY.portraitMain.width}
              height={IDENTITY.portraitMain.height}
              fetchPriority="high"
              decoding="async"
            />
            <div className="portrait-frame-vignette" aria-hidden="true" />

            <div className="portrait-top-bar">
              <span className="glass-chip">
                <ShieldCheck size={12} color="#927BFF" aria-hidden="true" />
                Verified Identity
              </span>
              <span className="glass-chip">30.17° N</span>
            </div>

            <figcaption className="portrait-bottom-plate">
              <div>
                <div className="portrait-plate-name">{IDENTITY.fullName}</div>
                <div className="portrait-plate-sub">Cybersecurity &amp; Intelligence</div>
              </div>
              <SimpleBrandIcon name="kalilinux" size={22} className="portrait-kali-mark" title="Kali Linux Inspired" />
            </figcaption>
          </div>
        </motion.figure>
      </div>
    </section>
  );
}
