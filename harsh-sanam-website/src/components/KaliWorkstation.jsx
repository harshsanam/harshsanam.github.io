import { useEffect, useRef, useState } from 'react';
import { motion } from 'framer-motion';
import { CornerDownLeft } from 'lucide-react';
import { TERMINAL_COMMANDS, WORKSTATION_STACK } from '../data/identity.js';
import { SimpleBrandIcon } from './Icons.jsx';

const INITIAL_HISTORY = [
  { cmd: 'whoami', lines: TERMINAL_COMMANDS.whoami },
  { cmd: 'interests', lines: TERMINAL_COMMANDS.interests },
  { cmd: 'location', lines: TERMINAL_COMMANDS.location },
];

const PRESET_BUTTONS = ['whoami', 'interests', 'location', 'stack', 'socials', 'help', 'clear'];

export function KaliWorkstation() {
  const [history, setHistory] = useState(INITIAL_HISTORY);
  const [input, setInput] = useState('');
  const [activeCmd, setActiveCmd] = useState('location');
  const viewportRef = useRef(null);

  useEffect(() => {
    const el = viewportRef.current;
    if (el) {
      el.scrollTop = el.scrollHeight;
    }
  }, [history]);

  const runCommand = (rawCmd) => {
    const cmd = rawCmd.trim().toLowerCase();
    if (!cmd) return;
    setActiveCmd(cmd);

    if (cmd === 'clear') {
      setHistory([]);
      setInput('');
      return;
    }

    const lines = TERMINAL_COMMANDS[cmd] || [
      `command not found in visual demo: ${cmd}`,
      'Type "help" to list supported presentation commands.',
    ];

    setHistory((prev) => [...prev.slice(-7), { cmd, lines }]);
    setInput('');
  };

  const handleSubmit = (event) => {
    event.preventDefault();
    runCommand(input);
  };

  return (
    <section id="workstation" className="section section-purple-wash">
      <div className="container">
        <motion.div
          className="section-head"
          initial={{ opacity: 0, y: 18 }}
          whileInView={{ opacity: 1, y: 0 }}
          viewport={{ once: true, amount: 0.25 }}
          transition={{ duration: 0.5 }}
        >
          <div className="section-meta">
            <span className="idx">03</span>
            <span className="rule" />
            <span>Kali Linux &amp; Technology</span>
          </div>
          <h2 className="section-title">Workstation Environment</h2>
          <p className="section-lead">
            Visual interface inspired by a Kali Linux research terminal, paired with the environments, languages, and security concepts explored in Harsh Sanam’s educational work.
          </p>
        </motion.div>

        <div className="workstation-grid">
          <motion.div
            initial={{ opacity: 0, y: 18 }}
            whileInView={{ opacity: 1, y: 0 }}
            viewport={{ once: true, amount: 0.2 }}
            transition={{ duration: 0.5 }}
          >
            <div className="kali-window" aria-label="Interactive visual terminal presentation">
              <div className="kali-titlebar">
                <div className="kali-brand-pill">
                  <SimpleBrandIcon name="kalilinux" size={16} />
                  <span>harsh-sanam@kali: ~</span>
                </div>
                <div className="window-controls" aria-hidden="true">
                  <span />
                  <span />
                  <span />
                </div>
              </div>

              <div className="kali-presets" role="group" aria-label="Preset terminal commands">
                {PRESET_BUTTONS.map((cmd) => (
                  <button
                    key={cmd}
                    type="button"
                    className={`preset-cmd ${activeCmd === cmd ? 'active' : ''}`}
                    onClick={() => runCommand(cmd)}
                  >
                    $ {cmd}
                  </button>
                ))}
              </div>

              <div className="kali-viewport" ref={viewportRef}>
                {history.length === 0 ? (
                  <div className="term-output">Viewport cleared. Select a preset or type &quot;help&quot;.</div>
                ) : (
                  history.map((entry, idx) => (
                    <motion.div
                      key={`${entry.cmd}-${idx}`}
                      className="term-block"
                      initial={{ opacity: 0, y: 4 }}
                      animate={{ opacity: 1, y: 0 }}
                      transition={{ duration: 0.2 }}
                    >
                      <div className="term-cmd-line">
                        <span className="term-ps1">┌──(harsh㉿kali)-[~] └─$</span>
                        <span>{entry.cmd}</span>
                      </div>
                      <div className="term-output">{entry.lines.join('\n')}</div>
                    </motion.div>
                  ))
                )}
              </div>

              <form className="kali-input-row" onSubmit={handleSubmit}>
                <span className="term-ps1">$</span>
                <input
                  type="text"
                  value={input}
                  onChange={(e) => setInput(e.target.value)}
                  className="kali-input"
                  placeholder="Try whoami, interests, location, stack, help..."
                  aria-label="Visual terminal command input"
                  autoComplete="off"
                  spellCheck="false"
                />
                <button
                  type="submit"
                  className="icon-square"
                  aria-label="Run visual command"
                  style={{ width: 32, height: 32 }}
                >
                  <CornerDownLeft size={14} />
                </button>
              </form>
            </div>
            <p className="kali-disclaimer">
              // Visual presentation only — executes static display responses; does not perform real scans or claim vendor affiliations.
            </p>
          </motion.div>

          <motion.aside
            className="stack-panel"
            initial={{ opacity: 0, y: 18 }}
            whileInView={{ opacity: 1, y: 0 }}
            viewport={{ once: true, amount: 0.2 }}
            transition={{ duration: 0.5, delay: 0.08 }}
          >
            <div className="stack-panel-head">
              <span>TOOLING &amp; CONCEPTS</span>
              <SimpleBrandIcon name="terminal" size={16} />
            </div>

            <div className="stack-grid">
              {WORKSTATION_STACK.map((tool) => (
                <div key={tool.name} className="stack-tile">
                  <SimpleBrandIcon name={tool.icon} size={20} title={tool.name} />
                  <div>
                    <span className="stack-name">{tool.name}</span>
                    <span className="stack-role">{tool.role}</span>
                  </div>
                </div>
              ))}
            </div>
          </motion.aside>
        </div>
      </div>
    </section>
  );
}
