import { useEffect, useState } from 'react';
import { Download, Menu, Moon, Sun, X } from 'lucide-react';
import { CrossIcon } from './ui';
import { DOWNLOAD_URL, NAV_LINKS } from '../data';

type Theme = 'dark' | 'light';

function ThemeToggle() {
  const [theme, setTheme] = useState<Theme>(() => {
    if (typeof window === 'undefined') return 'dark';
    return window.localStorage.getItem('theme') === 'light' ? 'light' : 'dark';
  });

  useEffect(() => {
    document.documentElement.dataset.theme = theme;
    window.localStorage.setItem('theme', theme);
  }, [theme]);

  const isLight = theme === 'light';

  return (
    <button
      type="button"
      onClick={() => setTheme(isLight ? 'dark' : 'light')}
      aria-label={isLight ? 'Activer le mode sombre' : 'Activer le mode clair'}
      title={isLight ? 'Mode sombre' : 'Mode clair'}
      className="inline-flex h-10 w-10 items-center justify-center rounded-full border border-white/15 text-parchment transition hover:border-gold-400/60 hover:text-gold-300"
    >
      {isLight ? <Moon className="h-4 w-4" /> : <Sun className="h-4 w-4" />}
    </button>
  );
}

export default function Navbar() {
  const [scrolled, setScrolled] = useState(false);
  const [open, setOpen] = useState(false);

  useEffect(() => {
    const onScroll = () => setScrolled(window.scrollY > 24);
    onScroll();
    window.addEventListener('scroll', onScroll, { passive: true });
    return () => window.removeEventListener('scroll', onScroll);
  }, []);

  return (
    <header
      className={`fixed top-0 inset-x-0 z-50 transition-all duration-300 ${
        scrolled
          ? 'bg-night-950/90 backdrop-blur-md shadow-lg shadow-black/20'
          : 'bg-transparent'
      }`}
    >
      <nav className="max-w-6xl mx-auto flex items-center justify-between px-4 sm:px-6 h-16 md:h-20">
        <a href="#accueil" className="flex items-center gap-2.5 text-parchment">
          <span className="flex items-center justify-center w-9 h-9 rounded-full bg-gold-500/15 border border-gold-500/40 text-gold-400">
            <CrossIcon className="w-4 h-4" />
          </span>
          <span className="font-display text-lg font-semibold tracking-wide">
            Mieux Connaître Jésus
          </span>
        </a>

        <div className="hidden md:flex items-center gap-8">
          {NAV_LINKS.map((link) => (
            <a
              key={link.href}
              href={link.href}
              className="text-sm text-parchment/70 hover:text-gold-300 transition-colors"
            >
              {link.label}
            </a>
          ))}
          <ThemeToggle />
          <a
            href={DOWNLOAD_URL}
            target="_blank"
            rel="noreferrer"
            className="inline-flex items-center gap-2 rounded-full bg-gold-500 px-5 py-2.5 text-sm font-semibold text-night-950 hover:bg-gold-400 transition-colors shadow-lg shadow-gold-500/20"
          >
            <Download className="w-4 h-4" />
            Télécharger
          </a>
        </div>

        <button
          onClick={() => setOpen(!open)}
          className="md:hidden p-2 text-parchment"
          aria-label="Ouvrir le menu"
        >
          {open ? <X className="w-6 h-6" /> : <Menu className="w-6 h-6" />}
        </button>
      </nav>

      {open && (
        <div className="md:hidden bg-night-950/95 backdrop-blur-md border-t border-white/5">
          <div className="px-6 py-4 flex flex-col gap-1">
            <div className="flex items-center justify-between border-b border-white/5 py-3">
              <span className="text-sm text-parchment/70">Apparence</span>
              <ThemeToggle />
            </div>
            {NAV_LINKS.map((link) => (
              <a
                key={link.href}
                href={link.href}
                onClick={() => setOpen(false)}
                className="py-3 text-parchment/80 hover:text-gold-300 border-b border-white/5 transition-colors"
              >
                {link.label}
              </a>
            ))}
            <a
              href={DOWNLOAD_URL}
              target="_blank"
              rel="noreferrer"
              onClick={() => setOpen(false)}
              className="mt-4 inline-flex items-center justify-center gap-2 rounded-full bg-gold-500 px-5 py-3 text-sm font-semibold text-night-950"
            >
              <Download className="w-4 h-4" />
              Télécharger l’application
            </a>
          </div>
        </div>
      )}
    </header>
  );
}
