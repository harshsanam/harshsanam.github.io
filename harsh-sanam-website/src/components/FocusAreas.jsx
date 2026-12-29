import { Shield, Compass, Fingerprint, Radar, Lock, Cpu } from 'lucide-react';
import { FOCUS_AREAS } from '../data/identity.js';

function FocusIcon({ name }) {
  const props = { size: 22, 'aria-hidden': true };
  if (name === 'shield') return <Shield {...props} />;
  if (name === 'explore') return <Compass {...props} />;
  if (name === 'fingerprint') return <Fingerprint {...props} />;
  if (name === 'radar') return <Radar {...props} />;
  if (name === 'lock') return <Lock {...props} />;
  return <Cpu {...props} />;
}

export function FocusAreas() {
  return (
    <section id="focus" className="section">
      <div className="container">
        <div className="eyebrow-row">
          <span className="eyebrow-index">02</span>
          <span className="eyebrow-line" />
          <span className="eyebrow-label">Disciplines</span>
        </div>
        <h2 className="section-title">Areas of Interest</h2>
        <p className="section-subtitle">
          Six core pillars guiding ongoing research notes, educational videos, and practical online safety awareness.
        </p>

        <div className="focus-grid">
          {FOCUS_AREAS.map((area) => (
            <article key={area.index} className="focus-card">
              <div className="focus-card-top">
                <div className="focus-icon-box">
                  <FocusIcon name={area.icon} />
                </div>
                <span className="focus-index">{area.index}</span>
              </div>
              <h3>{area.title}</h3>
              <p>{area.summary}</p>
              <div className="tag-row">
                {area.topics.map((topic) => (
                  <span key={topic} className="tag">
                    {topic}
                  </span>
                ))}
              </div>
            </article>
          ))}
        </div>
      </div>
    </section>
  );
}
