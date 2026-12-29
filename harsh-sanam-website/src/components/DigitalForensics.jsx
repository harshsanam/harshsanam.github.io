import { useState } from 'react';
import { AnimatePresence, motion } from 'framer-motion';
import { FORENSICS_PIPELINE } from '../data/identity.js';

export function DigitalForensics() {
  const [activeIndex, setActiveIndex] = useState(0);
  const current = FORENSICS_PIPELINE[activeIndex];

  return (
    <section id="forensics" className="section section-graphite">
      <div className="container">
        <motion.div
          className="section-head"
          initial={{ opacity: 0, y: 18 }}
          whileInView={{ opacity: 1, y: 0 }}
          viewport={{ once: true, amount: 0.25 }}
          transition={{ duration: 0.5 }}
        >
          <div className="section-meta">
            <span className="idx">04</span>
            <span className="rule" />
            <span>Digital Forensics</span>
          </div>
          <h2 className="section-title">Evidence &amp; Artifact Workflow</h2>
          <p className="section-lead">
            Conceptual four-stage framework guiding educational breakdowns on metadata hygiene, integrity verification, and chronological timeline review.
          </p>
        </motion.div>

        <div className="forensics-steps" role="tablist" aria-label="Digital forensics stages">
          {FORENSICS_PIPELINE.map((item, idx) => (
            <button
              key={item.step}
              type="button"
              role="tab"
              aria-selected={activeIndex === idx}
              className={`forensics-tab ${activeIndex === idx ? 'active' : ''}`}
              onClick={() => setActiveIndex(idx)}
            >
              <div className="forensics-tab-top">
                <span>STAGE {item.step}</span>
                <span>→</span>
              </div>
              <strong>{item.phase}</strong>
            </button>
          ))}
        </div>

        <AnimatePresence mode="wait">
          <motion.div
            key={current.step}
            className="forensics-detail"
            initial={{ opacity: 0, y: 10 }}
            animate={{ opacity: 1, y: 0 }}
            exit={{ opacity: 0, y: -8 }}
            transition={{ duration: 0.24 }}
          >
            <div>
              <div className="forensics-detail-code">{current.code}</div>
              <h3>
                {current.step} — {current.phase}
              </h3>
              <p>{current.summary}</p>
            </div>
            <div>
              <div className="forensics-detail-code">TYPICAL CONCEPTS</div>
              <div className="artifact-chips">
                {current.artifacts.map((artifact) => (
                  <span key={artifact} className="artifact-chip">
                    {artifact}
                  </span>
                ))}
              </div>
            </div>
          </motion.div>
        </AnimatePresence>
      </div>
    </section>
  );
}
