import {
  siKalilinux,
  siLinux,
  siPython,
  siGithub,
  siWireshark,
  siTorbrowser,
  siInstagram,
  siYoutube,
  siGnubash,
  siOwasp,
  siBurpsuite,
} from 'simple-icons';
import { Linkedin, Terminal, Network } from 'lucide-react';

const ICON_MAP = {
  kalilinux: siKalilinux,
  linux: siLinux,
  python: siPython,
  github: siGithub,
  wireshark: siWireshark,
  torbrowser: siTorbrowser,
  instagram: siInstagram,
  youtube: siYoutube,
  gnubash: siGnubash,
  owasp: siOwasp,
  burpsuite: siBurpsuite,
};

export function SimpleBrandIcon({ name, size = 18, className = '', title }) {
  if (name === 'linkedin') {
    return <Linkedin size={size} className={className} aria-label={title || 'LinkedIn'} />;
  }
  if (name === 'terminal') {
    return <Terminal size={size} className={className} aria-label={title || 'Terminal'} />;
  }
  if (name === 'networking') {
    return <Network size={size} className={className} aria-label={title || 'Networking'} />;
  }

  const icon = ICON_MAP[name];
  if (!icon) return null;

  return (
    <svg
      role="img"
      viewBox="0 0 24 24"
      width={size}
      height={size}
      fill="currentColor"
      className={className}
      aria-label={title || icon.title}
    >
      <title>{title || icon.title}</title>
      <path d={icon.path} />
    </svg>
  );
}
