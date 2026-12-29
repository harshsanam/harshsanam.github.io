import { useState, useEffect } from 'react';
import { ArrowRight, Clock, X, CheckCircle2, ExternalLink } from 'lucide-react';
import { ARTICLES, CONTENT_FORMATS } from '../data/identity.js';

export function Portfolio() {
  const [selectedFormat, setSelectedFormat] = useState('All');
  const [activeArticle, setActiveArticle] = useState(null);

  const filtered =
    selectedFormat === 'All'
      ? ARTICLES
      : ARTICLES.filter((article) => article.format === selectedFormat);

  useEffect(() => {
    if (!activeArticle) return undefined;
    const handleKey = (event) => {
      if (event.key === 'Escape') setActiveArticle(null);
    };
    document.body.style.overflow = 'hidden';
    window.addEventListener('keydown', handleKey);
    return () => {
      document.body.style.overflow = '';
      window.removeEventListener('keydown', handleKey);
    };
  }, [activeArticle]);

  return (
    <section id="research" className="section">
      <div className="container">
        <div className="eyebrow-row">
          <span className="eyebrow-index">03</span>
          <span className="eyebrow-line" />
          <span className="eyebrow-label">Content &amp; Research</span>
        </div>
        <h2 className="section-title">Featured Guides &amp; Explainers</h2>
        <p className="section-subtitle">
          Structured educational articles and a reusable reading layout for future videos, technology breakdowns, and digital safety notes.
        </p>

        <div className="filter-row" role="tablist" aria-label="Filter content format">
          {CONTENT_FORMATS.map((format) => (
            <button
              key={format}
              type="button"
              role="tab"
              aria-selected={selectedFormat === format}
              className={`filter-btn ${selectedFormat === format ? 'active' : ''}`}
              onClick={() => setSelectedFormat(format)}
            >
              {format}
            </button>
          ))}
        </div>

        <div className="article-grid">
          {filtered.map((article) => (
            <button
              key={article.id}
              type="button"
              className="article-card"
              onClick={() => setActiveArticle(article)}
            >
              <div className="article-meta">
                <span className="article-badge">{article.format}</span>
                <span className="article-time">
                  <Clock size={13} aria-hidden="true" />
                  {article.readTime}
                </span>
              </div>
              <h3>{article.title}</h3>
              <p>{article.excerpt}</p>
              <div className="article-footer">
                <span className="article-domain">{article.domain}</span>
                <span className="article-cta">
                  Read article <ArrowRight size={15} aria-hidden="true" />
                </span>
              </div>
            </button>
          ))}
        </div>
      </div>

      {activeArticle && (
        <div
          className="modal-backdrop"
          role="dialog"
          aria-modal="true"
          aria-labelledby="article-modal-title"
          onClick={() => setActiveArticle(null)}
        >
          <div className="modal-panel" onClick={(e) => e.stopPropagation()}>
            <div className="modal-header">
              <span className="article-badge">{activeArticle.format}</span>
              <button
                type="button"
                className="icon-btn"
                aria-label="Close article"
                onClick={() => setActiveArticle(null)}
              >
                <X size={20} />
              </button>
            </div>

            <div className="modal-body">
              <h2 id="article-modal-title">{activeArticle.title}</h2>
              <p className="modal-excerpt">{activeArticle.excerpt}</p>

              {activeArticle.sections.map((section) => (
                <div key={section.heading} className="modal-section">
                  <h3>{section.heading}</h3>
                  <p>{section.body}</p>
                </div>
              ))}

              <div className="takeaways-box">
                <h4>Key Takeaways</h4>
                <ul>
                  {activeArticle.takeaways.map((point) => (
                    <li key={point}>
                      <CheckCircle2 size={17} aria-hidden="true" />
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
                <ExternalLink size={17} aria-hidden="true" />
              </a>
            </div>
          </div>
        </div>
      )}
    </section>
  );
}
