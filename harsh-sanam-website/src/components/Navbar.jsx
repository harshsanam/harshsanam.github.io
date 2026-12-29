import { useState } from 'react';
import { Menu, X, Instagram, Youtube, Linkedin } from 'lucide-react';
import { IDENTITY, SOCIAL_PROFILES } from '../data/identity.js';
import { BrandMark } from './BrandMark.jsx';

const NAV_ITEMS = [
  { label: 'About', href: '#about' },
  { label: 'Areas of Interest', href: '#focus' },
  { label: 'Content & Research', href: '#research' },
  { label: 'Social', href: '#social' },
  { label: 'Contact', href: '#contact' },
];

export function SocialIcon({ id, size = 18 }) {
  if (id === 'instagram') return <Instagram size={size} />;
  if (id === 'youtube') return <Youtube size={size} />;
  if (id === 'linkedin') return <Linkedin size={size} />;
  return null;
}

export function Navbar() {
  const [menuOpen, setMenuOpen] = useState(false);

  return (
    <header className="navbar">
      <div className="container navbar-inner">
        <a href="#top" className="brand-link" aria-label="Harsh Sanam home">
          <BrandMark size={34} />
          <span className="brand-text">
            <span className="brand-name">{IDENTITY.wordmark}</span>
            <span className="brand-sub">Cybersecurity &amp; Intelligence</span>
          </span>
        </a>

        <nav className="nav-links" aria-label="Primary navigation">
          {NAV_ITEMS.map((item) => (
            <a key={item.href} href={item.href}>
              {item.label}
            </a>
          ))}
        </nav>

        <div className="nav-social">
          {SOCIAL_PROFILES.map((profile) => (
            <a
              key={profile.id}
              href={profile.url}
              target="_blank"
              rel="noopener noreferrer"
              className="icon-btn"
              aria-label={`Open Harsh Sanam on ${profile.platform}`}
              title={profile.platform}
            >
              <SocialIcon id={profile.id} />
            </a>
          ))}
        </div>

        <button
          type="button"
          className="mobile-menu-btn"
          aria-expanded={menuOpen}
          aria-label={menuOpen ? 'Close navigation menu' : 'Open navigation menu'}
          onClick={() => setMenuOpen((prev) => !prev)}
        >
          {menuOpen ? <X size={20} /> : <Menu size={20} />}
        </button>
      </div>

      {menuOpen && (
        <nav className="mobile-drawer" aria-label="Mobile navigation">
          {NAV_ITEMS.map((item) => (
            <a
              key={item.href}
              href={item.href}
              onClick={() => setMenuOpen(false)}
            >
              {item.label}
            </a>
          ))}
          <div className="mobile-drawer-socials">
            {SOCIAL_PROFILES.map((profile) => (
              <a
                key={profile.id}
                href={profile.url}
                target="_blank"
                rel="noopener noreferrer"
                className="icon-btn"
                aria-label={`Open Harsh Sanam on ${profile.platform}`}
              >
                <SocialIcon id={profile.id} />
              </a>
            ))}
          </div>
        </nav>
      )}
    </header>
  );
}
