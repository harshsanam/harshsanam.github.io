import { IDENTITY, SOCIAL_PROFILES } from '../data/identity.js';
import { BrandMark } from './BrandMark.jsx';

export function Footer() {
  const year = new Date().getFullYear();

  return (
    <footer className="footer">
      <div className="container">
        <div className="footer-grid">
          <div>
            <a href="#top" className="brand-link" aria-label="Back to top">
              <BrandMark size={32} />
              <span className="brand-text">
                <span className="brand-name">{IDENTITY.wordmark}</span>
                <span className="brand-sub">{IDENTITY.location}</span>
              </span>
            </a>
            <p className="footer-desc">
              Official central digital identity of Harsh Sanam — connecting original photography, cybersecurity education, and verified social profiles.
            </p>
          </div>

          <div className="footer-col">
            <h4>Navigation</h4>
            <ul>
              <li><a href="#about">About Harsh Sanam</a></li>
              <li><a href="#focus">Areas of Interest</a></li>
              <li><a href="#research">Content &amp; Research</a></li>
              <li><a href="#contact">Contact</a></li>
            </ul>
          </div>

          <div className="footer-col">
            <h4>Official Profiles</h4>
            <ul>
              {SOCIAL_PROFILES.map((profile) => (
                <li key={profile.id}>
                  <a href={profile.url} target="_blank" rel="noopener noreferrer">
                    {profile.platform} ({profile.handle})
                  </a>
                </li>
              ))}
            </ul>
          </div>
        </div>

        <div className="footer-bottom">
          <span>&copy; {year} {IDENTITY.fullName}. All rights reserved.</span>
          <span>Cybersecurity &amp; Digital Intelligence · Quetta, Pakistan</span>
        </div>
      </div>
    </footer>
  );
}
