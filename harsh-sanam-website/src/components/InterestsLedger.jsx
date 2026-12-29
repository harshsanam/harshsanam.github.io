import { motion } from 'framer-motion';
import { Shield, Compass, Fingerprint, Radar, Lock, Cpu } from 'lucide-react';
import { INTERESTS_LEDGER } from '../data/identity.js';

function DomainIcon({ name }) {
  const props = { size: 20, className: 'ledger-icon', 'aria-hidden': true };
  if (name === 'shield') return <Shield {...props} />;
  if (name === 'compass') return <Compass {...props} />;
  if (name === 'fingerprint') return <Fingerprint {...props} />;
  if (name === 'radar') return <Radar {...props} />;
  if (name === 'lock') return <Lock {...props} />;
  return <Cpu {...props} />;
}

export function InterestsLedger() {
  return (
    <section id="interests" className="section">
      <div className="container">
        <motion.div
          className="section-head"
          initial={{ opacity: 0, y: 18 }}
          whileInView={{ opacity: 1, y: 0 }}
          viewport={{ once: true, amount: 0.25 }}
          transition={{ duration: 0.5 }}
        >
          <div className="section-meta">
            <span className="idx">02</span>
            <span className="rule" />
            <span>Cybersecurity Interests</span>
          </div>
          <h2 className="section-title">Research Index</h2>
          <p className="section-lead">
            Core technical disciplines driving ongoing study, educational breakdowns, and digital awareness content.
          </p>
        </motion.div>

        <div className="ledger">
          {INTERESTS_LEDGER.map((row, idx) => (
            <motion.article
              key={row.index}
              className="ledger-row"
              initial={{ opacity: 0, y: 14 }}
              whileInView={{ opacity: 1, y: 0 }}
              viewport={{ once: true, amount: 0.2 }}
              transition={{ duration: 0.4, delay: idx * 0.04 }}
            >
              <span className="ledger-idx">{row.index}</span>
              <div className="ledger-main">
                <div className="ledger-title-group">
                  <DomainIcon name={row.icon} />
                  <h3>{row.domain}</h3>
                </div>
                <p className="ledger-summary">{row.summary}</p>
                <span className="ledger-tag">{row.tag}</span>
              </div>
            </motion.article>
          ))}
        </div>
      </div>
    </section>
  );
}
