import { useEffect, useState } from 'react';
import { AnimatePresence, motion } from 'framer-motion';
import { ArrowRight, CheckCircle2, Clock, ExternalLink, X } from 'lucide-react';
import { ARTICLES, CONTENT_FORMATS } from '../data/identity.js';

export function Portfolio() {
  const [selectedFormat, setSelectedFormat] = useState('All');
  const [activeArticle, setActiveArticle] = useState(null);

  const filtered =
    selectedFormat === 'All'
      ? ARTICLES
      : ARTICLES.filter((article) => article.format === selectedFormat);

  const leadArticle = filtered[0] || null;
  const secondaryArticles = filtered.slice(1);

  useEffect(() => {
    if (!activeArticle) return undefined;
    const onKey = (e) => {
      if (e.key === 'Escape') setActiveArticle(null);
    };
    document.body.style.overflow = 'hidden';
    window.addEventListener('keydown', onKey);
    return () => {
      document.body.style.overflow = '';
      window.removeEventListener('keydown', onKey);
    };
  }, [activeArticle]);

  return (
    <section id="research" className="section section-graphite">
      <div className="container">
        <motion.div
          className="section-head"
          initial={{ opacity: 0, y: 18 }}
          whileInView={{ opacity: 1, y: 0 }}
          viewport={{ once: true, amount: 0.25 }}
          transition={{ duration: 0.5 }}
        >
          <div className="section-meta">
            <span className="idx">07</span>
            <span className="rule" />
            <span>Featured Content &amp; Research</span>
          </div>
          <h2 className="section-title">Guides, Explainers &amp; Briefings</h2>
          <p className="section-lead">
            Reusable editorial layout presenting evergreen cybersecurity guides and technology breakdowns without fabricated case studies.
          </p>
        </motion.div>

        <div className="filter-bar" role="tablist" aria-label="Filter content format">
          {CONTENT_FORMATS.map((format) => (
            <button
              key={format}
              type="button"
              role="tab"
              aria-selected={selectedFormat === format}
              className={`filter-pill ${selectedFormat === format ? 'active' : ''}`}
              onClick={() => setSelectedFormat(format)}
            >
              {format}
            </button>
          ))}
        </div>

        {leadArticle && (
          <motion.button
            type="button"
            className="editorial-lead"
            onClick={() => setActiveArticle(leadArticle)}
            initial={{ opacity: 0, y: 14 }}
            whileInView={{ opacity: 1, y: 0 }}
            viewport={{ once: true, amount: 0.2 }}
            transition={{ duration: 0.45 }}
          >
            <div className="editorial-meta">
              <span className="editorial-badge">{leadArticle.format}</span>
              <span style={{ display: 'inline-flex', alignItems: 'center', gap: 6 }}>
                <Clock size={12} aria-hidden="true" />
                {leadArticle.readTime}
              </span>
            </div>
            <h3>{leadArticle.title}</h3>
            <p>{leadArticle.excerpt}</p>
            <div className="editorial-foot" style={{ borderTop: '1px solid rgba(245,243,250,0.08)', width: '100%' }}>
              <span style={{ color: 'var(--dim)', fontFamily: 'var(--font-mono)', fontSize: 11 }}>
                {leadArticle.domain.toUpperCase()}
              </span>
              <span className="editorial-action">
                Read feature <ArrowRight size={15} aria-hidden="true" />
              </span>
            </div>
          </motion.button>
        )}

        {secondaryArticles.length > 0 && (
          <div className="editorial-grid">
            {secondaryArticles.map((article, idx) => (
              <motion.button
                key={article.id}
                type="button"
                className="editorial-item"
                onClick={() => setActiveArticle(article)}
                initial={{ opacity: 0, y: 14 }}
                whileInView={{ opacity: 1, y: 0 }}
                viewport={{ once: true, amount: 0.2 }}
                transition={{ duration: 0.4, delay: idx * 0.05 }}
              >
                <div className="editorial-meta">
                  <span className="editorial-badge">{article.format}</span>
                  <span>{article.readTime}</span>
                </div>
                <h3>{article.title}</h3>
                <p>{article.excerpt}</p>
                <div className="editorial-foot">
                  <span style={{ color: 'var(--dim)', fontSize: 12 }}>{article.domain}</span>
                  <span className="editorial-action">
                    Open <ArrowRight size={14} aria-hidden="true" />
                  </span>
                </div>
              </motion.button>
            ))}
          </div>
        )}
      </div>

      <AnimatePresence>
        {activeArticle && (
          <motion.div
            className="modal-backdrop"
            role="dialog"
            aria-modal="true"
            aria-labelledby="reader-title"
            onClick={() => setActiveArticle(null)}
            initial={{ opacity: 0 }}
            animate={{ opacity: 1 }}
            exit={{ opacity: 0 }}
          >
            <motion.div
              className="modal-panel"
              onClick={(e) => e.stopPropagation()}
              initial={{ opacity: 0, scale: 0.96, y: 16 }}
              animate={{ opacity: 1, scale: 1, y: 0 }}
              exit={{ opacity: 0, scale: 0.97, y: 10 }}
              transition={{ duration: 0.22 }}
            >
              <div className="modal-top">
                <span className="editorial-badge" style={{ fontFamily: 'var(--font-mono)', fontSize: 11 }}>
                  {activeArticle.format.toUpperCase()}
                </span>
                <button
                  type="button"
                  className="icon-square"
                  aria-label="Close article"
                  onClick={() => setActiveArticle(null)}
                >
                  <X size={18} />
                </button>
              </div>

              <h2 id="reader-title">{activeArticle.title}</h2>
              <p className="modal-excerpt">{activeArticle.excerpt}</p>

              {activeArticle.sections.map((section) => (
                <div key={section.heading} className="modal-sec">
                  <h3>{section.heading}</h3>
                  <p>{section.body}</p>
                </div>
              ))}

              <div className="takeaway-panel">
                <h4>KEY TAKEAWAYS</h4>
                <ul>
                  {activeArticle.takeaways.map((point) => (
                    <li key={point}>
                      <CheckCircle2 size={16} aria-hidden="true" />
                      <span>{point}</span>
                    </li>
                  ))}
                </ul>
              </div>

              <a
                href={activeArticle.channelUrl}
                target="_blank"
                rel="noopener noreferrer"
                className="btn btn-primary"
                style={{ width: '100%' }}
              >
                <span>Follow updates on {activeArticle.channelPlatform}</span>
                <ExternalLink size={16} aria-hidden="true" />
              </a>
            </motion.div>
          </motion.div>
        )}
      </AnimatePresence>
    </section>
  );
}
