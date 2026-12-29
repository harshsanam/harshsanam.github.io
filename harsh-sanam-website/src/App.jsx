import { Navbar } from './components/Navbar.jsx';
import { Hero } from './components/Hero.jsx';
import { About } from './components/About.jsx';
import { FocusAreas } from './components/FocusAreas.jsx';
import { Portfolio } from './components/Portfolio.jsx';
import { SocialSection } from './components/SocialSection.jsx';
import { ContactSection } from './components/ContactSection.jsx';
import { Footer } from './components/Footer.jsx';

export default function App() {
  return (
    <>
      <Navbar />
      <main>
        <Hero />
        <About />
        <FocusAreas />
        <Portfolio />
        <SocialSection />
        <ContactSection />
      </main>
      <Footer />
    </>
  );
}
