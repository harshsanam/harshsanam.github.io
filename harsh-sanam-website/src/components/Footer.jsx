import { IDENTITY, SOCIAL_PROFILES } from '../data/identity.js';
import { BrandMark } from './BrandMark.jsx';

export function Footer() {
  const year = new Date().getFullYear();

  return (
    <footer className="footer">
      <div className="container">
        <div className="footer-grid">
          <div>
            <a href="#top" className="brand-cluster" aria-label="Back to top">
              <BrandMark size={28} />
              <span className="brand-title">{IDENTITY.wordmark}</span>
            </a>
            <p className="footer-bio">
              Official digital identity of Harsh Sanam — Cybersecurity &amp; Digital Intelligence Creator based in Quetta, Balochistan, Pakistan.
            </p>
          </div>

          <div className="footer-col">
            <h4>Index</h4>
            <ul>
              <li><a href="#about">01 · About Harsh</a></li>
              <li><a href="#interests">02 · Interests</a></li>
              <li><a href="#workstation">03 · Kali Workstation</a></li>
              <li><a href="#forensics">04 · Digital Forensics</a></li>
              <li><a href="#research">07 · Research</a></li>
            </ul>
          </div>

          <div className="footer-col">
            <h4>Official Links</h4>
            <ul>
              {SOCIAL_PROFILES.map((profile) => (
                <li key={profile.id}>
                  <a href={profile.url} target="_blank" rel="noopener noreferrer">
                    {profile.platform} · {profile.handle}
                  </a>
                </li>
              ))}
            </ul>
          </div>
        </div>

        <div className="footer-bottom">
          <span>&copy; {year} {IDENTITY.fullName}</span>
          <span>{IDENTITY.location}</span>
        </div>
      </div>
    </footer>
  );
}
