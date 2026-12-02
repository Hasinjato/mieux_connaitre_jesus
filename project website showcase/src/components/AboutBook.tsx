import { BookOpen, ExternalLink, FileText } from 'lucide-react';
import { Reveal, SectionHeading } from './ui';
import { BOOK_COVER_URL, BOOK_PDF_URL, BOOK_SOURCE } from '../data';

export default function AboutBook() {
  return (
    <section id="livre" className="bg-night-900/50 py-20 md:py-28">
      <div className="mx-auto grid max-w-6xl items-center gap-12 px-4 sm:px-6 md:grid-cols-[0.85fr_1.15fr]">
        <Reveal>
          <div className="grid grid-cols-[minmax(130px,0.7fr)_minmax(0,1.3fr)] items-center gap-6 sm:gap-8">
            <a
              href={BOOK_PDF_URL}
              target="_blank"
              rel="noreferrer"
              className="group relative block overflow-hidden rounded-xl border border-gold-500/35 bg-night-800 shadow-2xl shadow-black/30 transition hover:-translate-y-1 hover:border-gold-400/70"
            >
              <img
                src={BOOK_COVER_URL}
                referrerPolicy="no-referrer"
                alt="Couverture du livre Ouvrez le trésor d’Ellen G. White"
                loading="lazy"
                className="block aspect-[0.66] w-full object-cover transition duration-500 group-hover:scale-105"
              />
              <span className="absolute inset-x-2 bottom-2 rounded-full bg-night-950/85 px-2 py-1.5 text-center text-[10px] font-medium text-gold-300 opacity-0 backdrop-blur transition group-hover:opacity-100">
                Ouvrir le PDF
              </span>
            </a>
            <div>
              <p className="mb-4 text-xs font-semibold uppercase tracking-[0.25em] text-gold-400">
                La source du contenu
              </p>
              <h2 className="font-display text-4xl font-semibold leading-tight text-parchment md:text-5xl">
                « Ouvrez le trésor »
              </h2>
              <div className="ornament my-5 text-sm text-gold-500">
                <BookOpen className="inline-block h-4 w-4" />
              </div>
              <p className="leading-relaxed text-parchment/65">
                Le livre de dévotion d’Ellen G. White qui nourrit les 365 méditations de
                l’application, aussi connu sous le titre anglais{' '}
                <em className="text-parchment/85">That I May Know Him</em>.
              </p>
            </div>
          </div>
        </Reveal>

        <Reveal delay={150}>
          <div>
            <p className="leading-relaxed text-parchment/65">
              Chaque lecture, du 1<sup>er</sup> janvier au 31 décembre, comprend la date, un titre,
              un verset biblique avec sa référence et le texte complet de la méditation. Le tout
              dans une interface française, apaisante et lisible, en mode clair comme sombre.
            </p>
            <p className="mt-4 text-sm italic text-parchment/45">{BOOK_SOURCE}</p>
            <div className="mt-6 flex flex-col gap-3 sm:flex-row">
              <a
                href={BOOK_PDF_URL}
                target="_blank"
                rel="noreferrer"
                className="inline-flex items-center justify-center gap-2 rounded-full bg-gold-500 px-5 py-3 text-sm font-semibold text-night-950 transition hover:bg-gold-400"
              >
                <FileText className="h-4 w-4" />
                Lire le PDF original
              </a>
              <a
                href="https://egwwritings.org/"
                target="_blank"
                rel="noreferrer"
                className="inline-flex items-center justify-center gap-2 rounded-full border border-gold-500/40 px-5 py-3 text-sm font-medium text-gold-300 transition hover:bg-gold-500/10"
              >
                Découvrir la source
                <ExternalLink className="h-4 w-4" />
              </a>
            </div>
          </div>
        </Reveal>
      </div>
    </section>
  );
}
