import { motion } from 'framer-motion';
import { THREAT_VECTORS } from '../data/identity.js';

export function ThreatIntelligence() {
  return (
    <section id="threat-intel" className="section">
      <div className="container">
        <motion.div
          className="section-head"
          initial={{ opacity: 0, y: 18 }}
          whileInView={{ opacity: 1, y: 0 }}
          viewport={{ once: true, amount: 0.25 }}
          transition={{ duration: 0.5 }}
        >
          <div className="section-meta">
            <span className="idx">05</span>
            <span className="rule" />
            <span>Threat Intelligence</span>
          </div>
          <h2 className="section-title">Signals &amp; Defensive Reality</h2>
          <p className="section-lead">
            Translating recurring real-world threat patterns into calm, practical defense habits — zero sensationalism, zero fabricated breach metrics.
          </p>
        </motion.div>

        <div className="intel-matrix">
          {THREAT_VECTORS.map((item, idx) => (
            <motion.article
              key={item.code}
              className="intel-cell"
              initial={{ opacity: 0, y: 16 }}
              whileInView={{ opacity: 1, y: 0 }}
              viewport={{ once: true, amount: 0.2 }}
              transition={{ duration: 0.42, delay: idx * 0.05 }}
            >
              <span className="intel-code">{item.code}</span>
              <h3>{item.title}</h3>
              <div className="intel-pair">
                <div>
                  <strong className="signal-label">Observed Signal</strong>
                  <span>{item.signal}</span>
                </div>
                <div>
                  <strong className="defense-label">Practical Defense</strong>
                  <span>{item.defense}</span>
                </div>
              </div>
            </motion.article>
          ))}
        </div>
      </div>
    </section>
  );
}
