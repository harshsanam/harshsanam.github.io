import { motion } from 'framer-motion';
import { ArrowUpRight, MapPin, ShieldCheck } from 'lucide-react';
import { IDENTITY, SOCIAL_PROFILES } from '../data/identity.js';
import { SimpleBrandIcon } from './Icons.jsx';

export function ContactSection() {
  return (
    <section id="contact" className="section section-graphite">
      <div className="container">
        <motion.div
          className="section-head"
          initial={{ opacity: 0, y: 18 }}
          whileInView={{ opacity: 1, y: 0 }}
          viewport={{ once: true, amount: 0.25 }}
          transition={{ duration: 0.5 }}
        >
          <div className="section-meta">
            <span className="idx">09</span>
            <span className="rule" />
            <span>Contact</span>
          </div>
          <h2 className="section-title">Connect Directly</h2>
          <p className="section-lead">
            For cybersecurity education collaborations, research discussions, or technology breakdowns, reach out through official verified profiles.
          </p>
        </motion.div>

        <motion.div
          className="contact-slab"
          initial={{ opacity: 0, y: 16 }}
          whileInView={{ opacity: 1, y: 0 }}
          viewport={{ once: true, amount: 0.2 }}
          transition={{ duration: 0.5 }}
        >
          <div style={{ display: 'flex', flexDirection: 'column', gap: 22 }}>
            <div className="contact-item">
              <MapPin size={20} aria-hidden="true" />
              <div>
                <strong>Primary Location</strong>
                <p>{IDENTITY.location}</p>
              </div>
            </div>
            <div className="contact-item">
              <ShieldCheck size={20} aria-hidden="true" />
              <div>
                <strong>Privacy-First Communication</strong>
                <p>
                  No personal email address is publicly listed here. Direct inquiries are handled through LinkedIn and Instagram messaging.
                </p>
              </div>
            </div>
          </div>

          <div className="contact-cta-group">
            {SOCIAL_PROFILES.map((profile) => (
              <a
                key={profile.id}
                href={profile.url}
                target="_blank"
                rel="noopener noreferrer"
                className={profile.id === 'linkedin' ? 'btn btn-primary' : 'btn btn-outline'}
              >
                <SimpleBrandIcon name={profile.icon} size={16} />
                <span>{profile.platform}</span>
                <ArrowUpRight size={15} aria-hidden="true" />
              </a>
            ))}
          </div>
        </motion.div>
      </div>
    </section>
  );
}
