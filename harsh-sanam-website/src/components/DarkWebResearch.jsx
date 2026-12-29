import { useState } from 'react';
import { motion } from 'framer-motion';
import { Globe, Lock, EyeOff } from 'lucide-react';
import { WEB_LAYERS } from '../data/identity.js';
import { SimpleBrandIcon } from './Icons.jsx';

function LayerIcon({ id }) {
  if (id === 'surface') return <Globe size={18} color="#927BFF" aria-hidden="true" />;
  if (id === 'deep') return <Lock size={18} color="#927BFF" aria-hidden="true" />;
  return <SimpleBrandIcon name="torbrowser" size={18} title="Overlay privacy networks" />;
}

export function DarkWebResearch() {
  const [selected, setSelected] = useState('dark');

  return (
    <section id="dark-web" className="section section-purple-wash">
      <div className="container">
        <motion.div
          className="section-head"
          initial={{ opacity: 0, y: 18 }}
          whileInView={{ opacity: 1, y: 0 }}
          viewport={{ once: true, amount: 0.25 }}
          transition={{ duration: 0.5 }}
        >
          <div className="section-meta">
            <span className="idx">06</span>
            <span className="rule" />
            <span>Dark Web Research</span>
          </div>
          <h2 className="section-title">Architecture of the Layered Web</h2>
          <p className="section-lead">
            Demystifying anonymity networks through clear structure. Select any tier to compare access models and practical security relevance.
          </p>
        </motion.div>

        <div className="layers-stack">
          {WEB_LAYERS.map((layer) => {
            const isActive = selected === layer.id;
            return (
              <motion.button
                key={layer.id}
                type="button"
                className={`layer-band ${isActive ? 'active' : ''}`}
                onClick={() => setSelected(layer.id)}
                whileHover={{ x: 4 }}
                transition={{ duration: 0.18 }}
              >
                <div>
                  <div className="layer-band-head" style={{ marginBottom: 8 }}>
                    <span className="layer-tier">{layer.tier}</span>
                    <LayerIcon id={layer.id} />
                  </div>
                  <h3>{layer.name}</h3>
                  <span className="layer-access">{layer.access}</span>
                </div>
                <div>
                  <p style={{ marginBottom: 10 }}>{layer.description}</p>
                  <div className="layer-note" style={{ display: 'inline-flex', alignItems: 'center', gap: 6 }}>
                    <EyeOff size={13} color="#927BFF" aria-hidden="true" />
                    <span>{layer.note}</span>
                  </div>
                </div>
              </motion.button>
            );
          })}
        </div>
      </div>
    </section>
  );
}
