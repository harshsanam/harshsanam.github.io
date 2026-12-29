import { MapPin, ShieldCheck, ExternalLink } from 'lucide-react';
import { IDENTITY, SOCIAL_PROFILES } from '../data/identity.js';
import { SocialIcon } from './Navbar.jsx';

export function ContactSection() {
  return (
    <section id="contact" className="section">
      <div className="container">
        <div className="eyebrow-row">
          <span className="eyebrow-index">05</span>
          <span className="eyebrow-line" />
          <span className="eyebrow-label">Contact</span>
        </div>
        <h2 className="section-title">Connect With Harsh Sanam</h2>
        <p className="section-subtitle">
          Reach out for cybersecurity awareness collaborations, educational discussions, or technology breakdowns.
        </p>

        <div className="contact-box">
          <div style={{ display: 'flex', flexDirection: 'column', gap: '20px' }}>
            <div className="contact-meta-item">
              <MapPin size={20} aria-hidden="true" />
              <div>
                <strong>Location</strong>
                <p>{IDENTITY.location}</p>
              </div>
            </div>
            <div className="contact-meta-item">
              <ShieldCheck size={20} aria-hidden="true" />
              <div>
                <strong>Direct Channels Only</strong>
                <p>
                  To protect personal privacy, no public email address is exposed here. Please connect directly through LinkedIn or Instagram messaging.
                </p>
              </div>
            </div>
          </div>

          <div className="contact-links">
            {SOCIAL_PROFILES.map((profile) => (
              <a
                key={profile.id}
                href={profile.url}
                target="_blank"
                rel="noopener noreferrer"
                className={profile.id === 'linkedin' ? 'btn btn-primary' : 'btn btn-secondary'}
              >
                <SocialIcon id={profile.id} size={17} />
                <span>{profile.platform}</span>
                <ExternalLink size={15} aria-hidden="true" />
              </a>
            ))}
          </div>
        </div>
      </div>
    </section>
  );
}
