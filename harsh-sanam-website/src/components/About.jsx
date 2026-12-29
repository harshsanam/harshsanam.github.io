import { CheckCircle2 } from 'lucide-react';
import { ABOUT_PARAGRAPHS, IDENTITY, PRINCIPLES } from '../data/identity.js';

export function About() {
  return (
    <section id="about" className="section">
      <div className="container">
        <div className="eyebrow-row">
          <span className="eyebrow-index">01</span>
          <span className="eyebrow-line" />
          <span className="eyebrow-label">Biography</span>
        </div>
        <h2 className="section-title">About Harsh Sanam</h2>

        <div className="about-grid">
          <figure className="about-photo-card">
            <img
              src={IDENTITY.portraitSecondary.src}
              alt={IDENTITY.portraitSecondary.alt}
              width={IDENTITY.portraitSecondary.width}
              height={IDENTITY.portraitSecondary.height}
              loading="lazy"
              decoding="async"
            />
            <figcaption className="about-photo-footer">
              <strong>{IDENTITY.fullName}</strong>
              <span>{IDENTITY.location}</span>
            </figcaption>
          </figure>

          <div className="about-copy">
            {ABOUT_PARAGRAPHS.map((paragraph, idx) => (
              <p key={idx}>{paragraph}</p>
            ))}

            <div className="principles-list">
              {PRINCIPLES.map((item) => (
                <div key={item.title} className="principle-item">
                  <CheckCircle2 size={18} aria-hidden="true" />
                  <div>
                    <strong>{item.title}</strong>
                    <span>{item.text}</span>
                  </div>
                </div>
              ))}
            </div>
          </div>
        </div>
      </div>
    </section>
  );
}
