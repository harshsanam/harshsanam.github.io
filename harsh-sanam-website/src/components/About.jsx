import { motion } from 'framer-motion';
import { ABOUT_PARAGRAPHS, DOSSIER_METADATA, IDENTITY, PRINCIPLES } from '../data/identity.js';

export function About() {
  return (
    <section id="about" className="section section-graphite">
      <div className="container">
        <motion.div
          className="section-head"
          initial={{ opacity: 0, y: 18 }}
          whileInView={{ opacity: 1, y: 0 }}
          viewport={{ once: true, amount: 0.25 }}
          transition={{ duration: 0.5 }}
        >
          <div className="section-meta">
            <span className="idx">01</span>
            <span className="rule" />
            <span>Dossier · Biography</span>
          </div>
          <h2 className="section-title">About Harsh Sanam</h2>
        </motion.div>

        <div className="about-grid">
          <motion.figure
            className="about-aside"
            initial={{ opacity: 0, y: 20 }}
            whileInView={{ opacity: 1, y: 0 }}
            viewport={{ once: true, amount: 0.2 }}
            transition={{ duration: 0.55 }}
          >
            <img
              src={IDENTITY.portraitSecondary.src}
              alt={IDENTITY.portraitSecondary.alt}
              title={IDENTITY.portraitSecondary.title}
              width={IDENTITY.portraitSecondary.width}
              height={IDENTITY.portraitSecondary.height}
              loading="lazy"
              decoding="async"
            />
            <figcaption className="meta-table">
              {DOSSIER_METADATA.map((item) => (
                <div key={item.key} className="meta-row">
                  <span className="meta-k">{item.key}</span>
                  <span className="meta-v">{item.value}</span>
                </div>
              ))}
            </figcaption>
          </motion.figure>

          <motion.div
            className="about-prose"
            initial={{ opacity: 0, y: 20 }}
            whileInView={{ opacity: 1, y: 0 }}
            viewport={{ once: true, amount: 0.18 }}
            transition={{ duration: 0.55, delay: 0.08 }}
          >
            {ABOUT_PARAGRAPHS.map((text, idx) => (
              <p key={idx}>{text}</p>
            ))}

            <div className="principles-strip">
              {PRINCIPLES.map((item) => (
                <div key={item.index} className="principle-col">
                  <span>{item.index} //</span>
                  <strong>{item.title}</strong>
                  <p>{item.text}</p>
                </div>
              ))}
            </div>
          </motion.div>
        </div>
      </div>
    </section>
  );
}
