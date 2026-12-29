import { useState } from 'react';
import { AnimatePresence, motion } from 'framer-motion';
import { Menu, X, ArrowUpRight } from 'lucide-react';
import { IDENTITY, SOCIAL_PROFILES } from '../data/identity.js';
import { BrandMark } from './BrandMark.jsx';
import { SimpleBrandIcon } from './Icons.jsx';

const NAV_ITEMS = [
  { label: '01 About', href: '#about' },
  { label: '02 Focus', href: '#interests' },
  { label: '03 Workstation', href: '#workstation' },
  { label: '04 Forensics', href: '#forensics' },
  { label: '05 Research', href: '#research' },
  { label: '06 Connect', href: '#contact' },
];

export function Navbar() {
  const [menuOpen, setMenuOpen] = useState(false);

  return (
    <header className="navbar">
      <div className="container navbar-inner">
        <a href="#top" className="brand-cluster" aria-label="Harsh Sanam Home">
          <BrandMark size={30} />
          <span className="brand-title">{IDENTITY.wordmark}</span>
          <span className="brand-path">
            ~<span>/identity</span>
          </span>
        </a>

        <nav className="nav-links" aria-label="Primary navigation">
          {NAV_ITEMS.map((item) => (
            <a key={item.href} href={item.href}>
              {item.label}
            </a>
          ))}
        </nav>

        <div className="nav-actions">
          {SOCIAL_PROFILES.map((profile) => (
            <a
              key={profile.id}
              href={profile.url}
              target="_blank"
              rel="noopener noreferrer"
              className="icon-square"
              aria-label={`Open Harsh Sanam on ${profile.platform}`}
              title={profile.platform}
            >
              <SimpleBrandIcon name={profile.icon} size={16} />
            </a>
          ))}
        </div>

        <button
          type="button"
          className="mobile-toggle"
          aria-expanded={menuOpen}
          aria-label={menuOpen ? 'Close menu' : 'Open menu'}
          onClick={() => setMenuOpen((prev) => !prev)}
        >
          {menuOpen ? <X size={19} /> : <Menu size={19} />}
        </button>
      </div>

      <AnimatePresence>
        {menuOpen && (
          <motion.nav
            className="mobile-drawer"
            aria-label="Mobile navigation"
            initial={{ opacity: 0, height: 0 }}
            animate={{ opacity: 1, height: 'auto' }}
            exit={{ opacity: 0, height: 0 }}
            transition={{ duration: 0.22 }}
          >
            {NAV_ITEMS.map((item) => (
              <a
                key={item.href}
                href={item.href}
                onClick={() => setMenuOpen(false)}
              >
                <span>{item.label}</span>
                <ArrowUpRight size={14} aria-hidden="true" />
              </a>
            ))}
            <div className="mobile-drawer-socials">
              {SOCIAL_PROFILES.map((profile) => (
                <a
                  key={profile.id}
                  href={profile.url}
                  target="_blank"
                  rel="noopener noreferrer"
                  className="icon-square"
                  aria-label={`Open Harsh Sanam on ${profile.platform}`}
                >
                  <SimpleBrandIcon name={profile.icon} size={16} />
                </a>
              ))}
            </div>
          </motion.nav>
        )}
      </AnimatePresence>
    </header>
  );
}
