import { useEffect, useState } from 'react';
import { ChevronLeft, ChevronRight, X } from 'lucide-react';
import { Reveal, SectionHeading } from './ui';
import { SCREENSHOTS } from '../data';

export default function Screenshots() {
  const [selectedIndex, setSelectedIndex] = useState<number | null>(null);

  useEffect(() => {
    if (selectedIndex === null) return;

    const onKeyDown = (event: KeyboardEvent) => {
      if (event.key === 'Escape') setSelectedIndex(null);
      if (event.key === 'ArrowLeft') {
        setSelectedIndex((current) => (current === null ? null : (current + SCREENSHOTS.length - 1) % SCREENSHOTS.length));
      }
      if (event.key === 'ArrowRight') {
        setSelectedIndex((current) => (current === null ? null : (current + 1) % SCREENSHOTS.length));
      }
    };

    document.body.style.overflow = 'hidden';
    window.addEventListener('keydown', onKeyDown);
    return () => {
      document.body.style.overflow = '';
      window.removeEventListener('keydown', onKeyDown);
    };
  }, [selectedIndex]);

  return (
    <section id="captures" className="relative overflow-hidden bg-night-900/60 py-20 md:py-28">
      <div className="absolute inset-0 pointer-events-none">
        <div className="absolute top-1/4 -left-48 h-96 w-96 rounded-full bg-gold-500/8 blur-[110px]" />
        <div className="absolute bottom-0 -right-40 h-96 w-96 rounded-full bg-night-600/40 blur-[110px]" />
      </div>

      <div className="relative mx-auto max-w-6xl px-4 sm:px-6">
        <Reveal>
          <SectionHeading
            eyebrow="L’application en images"
            title="Une expérience pensée pour la lecture"
            subtitle="Découvrez les écrans réels de Mieux Connaître Jésus : de la méditation du jour au calendrier, en passant par vos favoris et vos réglages personnels."
          />
        </Reveal>

        <Reveal delay={100}>
          <div className="mb-10 grid items-center gap-8 rounded-3xl border border-gold-500/25 bg-gradient-to-br from-night-800 to-night-950 p-5 shadow-2xl shadow-black/20 sm:p-8 md:grid-cols-[minmax(0,0.85fr)_minmax(260px,0.45fr)] md:p-10">
            <button
              type="button"
              onClick={() => setSelectedIndex(2)}
              className="group relative overflow-hidden rounded-2xl border border-white/10 bg-parchment/5 text-left focus:outline-none focus:ring-2 focus:ring-gold-400"
            >
              <img
                src={SCREENSHOTS[2].src}
                alt={SCREENSHOTS[2].alt}
                className="mx-auto block max-h-[620px] w-full object-contain transition duration-500 group-hover:scale-[1.02]"
              />
              <span className="absolute bottom-4 left-1/2 -translate-x-1/2 rounded-full bg-night-950/85 px-4 py-2 text-xs font-medium text-parchment opacity-0 backdrop-blur transition group-hover:opacity-100">
                Ouvrir en grand
              </span>
            </button>
            <div className="md:pl-4">
              <p className="text-xs font-semibold uppercase tracking-[0.25em] text-gold-400">
                L’écran d’accueil
              </p>
              <h3 className="mt-4 font-display text-3xl font-semibold leading-tight text-parchment sm:text-4xl">
                La Parole vous attend chaque jour
              </h3>
              <p className="mt-4 leading-relaxed text-parchment/65">
                Dès l’ouverture, retrouvez la méditation du jour, son verset biblique, un extrait
                de la réflexion et votre cheminement personnel. Une lecture claire, sans distraction.
              </p>
              <div className="mt-7 grid grid-cols-2 gap-3 text-sm">
                <div className="rounded-xl border border-white/8 bg-white/5 p-4">
                  <p className="font-display text-2xl font-semibold text-gold-300">365</p>
                  <p className="mt-1 text-parchment/55">lectures quotidiennes</p>
                </div>
                <div className="rounded-xl border border-white/8 bg-white/5 p-4">
                  <p className="font-display text-2xl font-semibold text-gold-300">0</p>
                  <p className="mt-1 text-parchment/55">compte nécessaire</p>
                </div>
              </div>
            </div>
          </div>
        </Reveal>

        <div className="grid grid-cols-2 gap-4 sm:grid-cols-3 lg:grid-cols-4">
          {SCREENSHOTS.map((screenshot, index) => (
            <Reveal key={screenshot.src} delay={(index % 4) * 60}>
              <button
                type="button"
                onClick={() => setSelectedIndex(index)}
                className="group relative w-full overflow-hidden rounded-2xl border border-white/10 bg-parchment/5 text-left shadow-lg shadow-black/10 transition duration-300 hover:-translate-y-1 hover:border-gold-500/50 hover:shadow-gold-500/10 focus:outline-none focus:ring-2 focus:ring-gold-400"
              >
                <img
                  src={screenshot.src}
                  alt={screenshot.alt}
                  loading="lazy"
                  className="block aspect-[1/1.8] w-full object-cover object-top transition duration-500 group-hover:scale-[1.03]"
                />
                <span className="absolute inset-x-0 bottom-0 bg-gradient-to-t from-night-950/95 via-night-950/70 to-transparent px-4 pb-4 pt-10 text-xs font-medium text-parchment">
                  {screenshot.label}
                </span>
              </button>
            </Reveal>
          ))}
        </div>
      </div>

      {selectedIndex !== null && (
        <div
          role="dialog"
          aria-modal="true"
          aria-label={SCREENSHOTS[selectedIndex].label}
          className="fixed inset-0 z-[60] flex items-center justify-center bg-night-950/95 p-4 backdrop-blur-sm"
          onClick={() => setSelectedIndex(null)}
        >
          <button
            type="button"
            onClick={() => setSelectedIndex(null)}
            aria-label="Fermer la capture"
            className="absolute right-4 top-4 z-10 rounded-full border border-white/15 bg-white/10 p-3 text-parchment transition hover:bg-white/20"
          >
            <X className="h-5 w-5" />
          </button>
          <button
            type="button"
            onClick={(event) => {
              event.stopPropagation();
              setSelectedIndex((selectedIndex + SCREENSHOTS.length - 1) % SCREENSHOTS.length);
            }}
            aria-label="Capture précédente"
            className="absolute left-3 top-1/2 z-10 -translate-y-1/2 rounded-full border border-white/15 bg-white/10 p-3 text-parchment transition hover:bg-white/20 sm:left-8"
          >
            <ChevronLeft className="h-6 w-6" />
          </button>
          <button
            type="button"
            onClick={(event) => {
              event.stopPropagation();
              setSelectedIndex((selectedIndex + 1) % SCREENSHOTS.length);
            }}
            aria-label="Capture suivante"
            className="absolute right-3 top-1/2 z-10 -translate-y-1/2 rounded-full border border-white/15 bg-white/10 p-3 text-parchment transition hover:bg-white/20 sm:right-8"
          >
            <ChevronRight className="h-6 w-6" />
          </button>
          <div className="flex h-full max-h-[92vh] max-w-4xl flex-col items-center" onClick={(event) => event.stopPropagation()}>
            <img
              src={SCREENSHOTS[selectedIndex].src}
              alt={SCREENSHOTS[selectedIndex].alt}
              className="min-h-0 max-h-[calc(92vh-48px)] max-w-full rounded-2xl object-contain shadow-2xl"
            />
            <p className="mt-3 text-center text-sm text-parchment/70">{SCREENSHOTS[selectedIndex].label}</p>
          </div>
        </div>
      )}
    </section>
  );
}
