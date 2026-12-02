import Navbar from './components/Navbar';
import Hero from './components/Hero';
import Screenshots from './components/Screenshots';
import Features from './components/Features';
import AboutBook from './components/AboutBook';
import HowToGet from './components/HowToGet';
import Faq from './components/Faq';
import Contact from './components/Contact';
import Footer from './components/Footer';

export default function App() {
  return (
    <div className="min-h-screen bg-night-950 text-parchment">
      <Navbar />
      <main>
        <Hero />
        <Screenshots />
        <Features />
        <AboutBook />
        <HowToGet />
        <Faq />
        <Contact />
      </main>
      <Footer />
    </div>
  );
}
