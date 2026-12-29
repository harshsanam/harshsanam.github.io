import { ExternalLink } from 'lucide-react';
import { SOCIAL_PROFILES } from '../data/identity.js';
import { SocialIcon } from './Navbar.jsx';

export function SocialSection() {
  return (
    <section id="social" className="section">
      <div className="container">
        <div className="eyebrow-row">
          <span className="eyebrow-index">04</span>
          <span className="eyebrow-line" />
          <span className="eyebrow-label">Verified Presence</span>
        </div>
        <h2 className="section-title">Social Connections</h2>
        <p className="section-subtitle">
          Official profiles linked directly to Harsh Sanam’s identity schema for consistent verification across platforms.
        </p>

        <div className="social-grid">
          {SOCIAL_PROFILES.map((profile) => (
            <article key={profile.id} className="social-card">
              <div className="social-card-head">
                <div className="social-card-id">
                  <div className="focus-icon-box">
                    <SocialIcon id={profile.id} size={20} />
                  </div>
                  <div>
                    <h3>{profile.platform}</h3>
                    <span className="social-handle">{profile.handle}</span>
                  </div>
                </div>
              </div>
              <p>{profile.description}</p>
              <a
                href={profile.url}
                target="_blank"
                rel="noopener noreferrer"
                className="btn btn-secondary"
                style={{ width: '100%', marginTop: 'auto' }}
              >
                <span>Open {profile.platform}</span>
                <ExternalLink size={16} aria-hidden="true" />
              </a>
            </article>
          ))}
        </div>
      </div>
    </section>
  );
}
