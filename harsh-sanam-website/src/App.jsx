import { useEffect, useState } from 'react';
import { MotionConfig, motion, useScroll, useSpring } from 'framer-motion';
import { Navbar } from './components/Navbar.jsx';
import { Hero } from './components/Hero.jsx';
import { About } from './components/About.jsx';
import { InterestsLedger } from './components/InterestsLedger.jsx';
import { KaliWorkstation } from './components/KaliWorkstation.jsx';
import { DigitalForensics } from './components/DigitalForensics.jsx';
import { ThreatIntelligence } from './components/ThreatIntelligence.jsx';
import { DarkWebResearch } from './components/DarkWebResearch.jsx';
import { Portfolio } from './components/Portfolio.jsx';
import { SocialSection } from './components/SocialSection.jsx';
import { ContactSection } from './components/ContactSection.jsx';
import { Footer } from './components/Footer.jsx';

export default function App() {
  const { scrollYProgress } = useScroll();
  const smoothProgress = useSpring(scrollYProgress, { stiffness: 180, damping: 28 });
  const [pointer, setPointer] = useState({ x: 50, y: 20, active: false });

  useEffect(() => {
    const canHover = window.matchMedia('(pointer: fine)').matches;
    if (!canHover) return undefined;

    const handleMove = (event) => {
      setPointer({
        x: (event.clientX / window.innerWidth) * 100,
        y: (event.clientY / window.innerHeight) * 100,
        active: true,
      });
    };

    const handleLeave = () => {
      setPointer((prev) => ({ ...prev, active: false }));
    };

    window.addEventListener('pointermove', handleMove, { passive: true });
    document.addEventListener('pointerleave', handleLeave);
    return () => {
      window.removeEventListener('pointermove', handleMove);
      document.removeEventListener('pointerleave', handleLeave);
    };
  }, []);

  return (
    <MotionConfig reducedMotion="user">
      <div className="bg-grid-layer" aria-hidden="true" />
      <div
        className="cursor-spotlight"
        aria-hidden="true"
        style={{
          opacity: pointer.active ? 1 : 0,
          background: `radial-gradient(560px circle at ${pointer.x}% ${pointer.y}%, rgba(101, 70, 245, 0.085), transparent 60%)`,
        }}
      />

      {/* Subtle initial top reveal line */}
      <motion.div
        className="boot-line"
        aria-hidden="true"
        initial={{ scaleX: 0, width: '100%', opacity: 1 }}
        animate={{ scaleX: 1, opacity: 0 }}
        transition={{ duration: 0.9, ease: [0.22, 1, 0.36, 1] }}
      />

      {/* Continuous scroll rail */}
      <motion.div className="scroll-rail" style={{ scaleX: smoothProgress }} aria-hidden="true" />

      <div className="app-shell">
        <Navbar />
        <main>
          <Hero />
          <About />
          <InterestsLedger />
          <KaliWorkstation />
          <DigitalForensics />
          <ThreatIntelligence />
          <DarkWebResearch />
          <Portfolio />
          <SocialSection />
          <ContactSection />
        </main>
        <Footer />
      </div>
    </MotionConfig>
  );
}
