import { ArrowRight, ArrowDown, MapPin } from 'lucide-react';
import { IDENTITY, SOCIAL_PROFILES } from '../data/identity.js';
import { SocialIcon } from './Navbar.jsx';

export function Hero() {
  return (
    <section id="top" className="hero">
      <div className="container hero-grid">
        <div>
          <div className="location-pill">
            <MapPin size={14} aria-hidden="true" />
            <span>{IDENTITY.location}</span>
          </div>

          <p className="hero-kicker">Official Digital Identity</p>
          <h1 className="hero-title">{IDENTITY.wordmark}</h1>
          <p className="hero-subtitle">{IDENTITY.heroSubtitle}</p>
          <p className="hero-statement">“{IDENTITY.heroStatement}”</p>

          <div className="hero-actions">
            <a href="#research" className="btn btn-primary">
              <span>Explore My Work</span>
              <ArrowRight size={18} aria-hidden="true" />
            </a>
            <a href="#about" className="btn btn-secondary">
              <span>About Me</span>
              <ArrowDown size={17} aria-hidden="true" />
            </a>
          </div>

          <div className="hero-socials">
            <span className="hero-socials-label">Official</span>
            {SOCIAL_PROFILES.map((profile) => (
              <a
                key={profile.id}
                href={profile.url}
                target="_blank"
                rel="noopener noreferrer"
                className="icon-btn"
                aria-label={`Harsh Sanam on ${profile.platform}`}
              >
                <SocialIcon id={profile.id} />
              </a>
            ))}
          </div>
        </div>

        <figure className="portrait-stage">
          <div className="portrait-frame">
            <img
              src={IDENTITY.portraitMain.src}
              alt={IDENTITY.portraitMain.alt}
              width={IDENTITY.portraitMain.width}
              height={IDENTITY.portraitMain.height}
              fetchPriority="high"
              decoding="async"
            />
            <figcaption className="portrait-caption">
              <span className="portrait-caption-name">{IDENTITY.fullName}</span>
              <span className="portrait-caption-meta">Quetta, PK</span>
            </figcaption>
          </div>
        </figure>
      </div>
    </section>
  );
}
