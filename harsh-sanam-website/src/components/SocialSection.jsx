import { useState } from 'react';
import { motion } from 'framer-motion';
import { ArrowUpRight, Check, Copy } from 'lucide-react';
import { SOCIAL_PROFILES } from '../data/identity.js';
import { SimpleBrandIcon } from './Icons.jsx';

export function SocialSection() {
  const [copiedId, setCopiedId] = useState(null);

  const handleCopy = async (profile) => {
    try {
      await navigator.clipboard.writeText(profile.url);
      setCopiedId(profile.id);
      window.setTimeout(() => setCopiedId(null), 1800);
    } catch {
      // Clipboard API may be unavailable on non-HTTPS previews
    }
  };

  return (
    <section id="social" className="section">
      <div className="container">
        <motion.div
          className="section-head"
          initial={{ opacity: 0, y: 18 }}
          whileInView={{ opacity: 1, y: 0 }}
          viewport={{ once: true, amount: 0.25 }}
          transition={{ duration: 0.5 }}
        >
          <div className="section-meta">
            <span className="idx">08</span>
            <span className="rule" />
            <span>Social Profiles</span>
          </div>
          <h2 className="section-title">Verified Identity Channels</h2>
          <p className="section-lead">
            Exact public profile URLs synchronized with the Person structured data (sameAs) for consistent verification across search and social platforms.
          </p>
        </motion.div>

        <div className="social-plates">
          {SOCIAL_PROFILES.map((profile, idx) => (
            <motion.article
              key={profile.id}
              className="social-plate"
              initial={{ opacity: 0, y: 14 }}
              whileInView={{ opacity: 1, y: 0 }}
              viewport={{ once: true, amount: 0.2 }}
              transition={{ duration: 0.4, delay: idx * 0.05 }}
            >
              <div className="social-id-row">
                <div className="social-icon-frame">
                  <SimpleBrandIcon name={profile.icon} size={22} />
                </div>
                <div>
                  <h3>{profile.platform}</h3>
                  <span className="social-plate-handle">{profile.handle}</span>
                </div>
              </div>

              <p className="social-plate-desc">{profile.description}</p>

              <div className="social-plate-actions">
                <button
                  type="button"
                  className="icon-square"
                  aria-label={`Copy ${profile.platform} link`}
                  title={`Copy ${profile.platform} URL`}
                  onClick={() => handleCopy(profile)}
                >
                  {copiedId === profile.id ? <Check size={16} color="#927BFF" /> : <Copy size={15} />}
                </button>
                <a
                  href={profile.url}
                  target="_blank"
                  rel="noopener noreferrer"
                  className="btn btn-outline"
                >
                  <span>Open Profile</span>
                  <ArrowUpRight size={16} aria-hidden="true" />
                </a>
              </div>
            </motion.article>
          ))}
        </div>
      </div>
    </section>
  );
}
