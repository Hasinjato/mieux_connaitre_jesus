import { Bell, ShieldCheck, Star } from 'lucide-react';
import { AndroidIcon, CrossIcon } from './ui';
import { DOWNLOAD_URL, SCREENSHOTS } from '../data';

function RealAppPreview() {
  return (
    <div className="relative mx-auto w-64 sm:w-72 animate-float-slow">
      <div className="absolute -inset-8 rounded-full bg-gold-500/20 blur-3xl" />
      <div className="relative rounded-[2.5rem] border border-gold-500/35 bg-night-800 p-3 shadow-2xl shadow-black/50">
        <div className="overflow-hidden rounded-[2rem] bg-parchment">
          <img
            src={SCREENSHOTS[2].src}
            alt="Écran d’accueil réel de l’application Mieux Connaître Jésus"
            className="block aspect-[1/1.98] w-full object-cover object-top"
          />
        </div>
      </div>
      <div className="absolute -bottom-5 -left-5 rounded-2xl border border-gold-500/30 bg-night-900/95 px-4 py-3 shadow-xl backdrop-blur">
        <div className="flex items-center gap-2 text-xs font-medium text-parchment">
          <span className="flex h-7 w-7 items-center justify-center rounded-full bg-gold-500/15 text-gold-400">
            <Bell className="h-3.5 w-3.5" />
          </span>
          Votre méditation du jour
        </div>
      </div>
    </div>
  );
}

export default function Hero() {
  return (
    <section id="accueil" className="relative overflow-hidden pb-20 pt-28 md:pb-28 md:pt-40">
      <div className="pointer-events-none absolute inset-0">
        <div className="absolute -top-32 left-1/2 h-[30rem] w-[60rem] -translate-x-1/2 rounded-full bg-gold-500/10 blur-[120px]" />
        <div className="absolute -left-40 top-1/3 h-96 w-96 rounded-full bg-night-600/40 blur-[100px]" />
        <div className="absolute bottom-0 right-0 h-64 w-96 rounded-full bg-gold-600/10 blur-[100px]" />
      </div>

      <div className="relative mx-auto grid max-w-6xl items-center gap-14 px-4 sm:px-6 md:grid-cols-2">
        <div className="animate-fade-up text-center md:text-left">
          <p className="mb-6 inline-flex items-center gap-2 rounded-full border border-gold-500/30 bg-gold-500/10 px-4 py-1.5 text-xs font-medium tracking-wide text-gold-300">
            <CrossIcon className="h-3.5 w-3.5" />
            Application Android · Gratuite · Open source
          </p>
          <h1 className="font-display text-4xl font-semibold leading-[1.1] text-parchment sm:text-5xl md:text-6xl">
            Une méditation chaque jour pour{' '}
            <span className="bg-gradient-to-r from-gold-300 to-gold-500 bg-clip-text text-transparent">
              mieux connaître Jésus
            </span>
          </h1>
          <p className="mx-auto mt-6 max-w-lg text-lg leading-relaxed text-parchment/65 md:mx-0">
            Les 365 lectures du livre « Ouvrez le trésor » dans votre poche : verset du jour,
            rappel personnalisé, widget d’accueil et suivi de lecture. Entièrement hors ligne,
            sur votre téléphone Android.
          </p>
          <div className="mt-9 flex flex-col items-center justify-center gap-4 sm:flex-row md:justify-start">
            <a
              href={DOWNLOAD_URL}
              target="_blank"
              rel="noreferrer"
              className="inline-flex items-center gap-3 rounded-full bg-gold-500 px-8 py-4 font-semibold text-night-950 shadow-xl shadow-gold-500/25 transition-all hover:bg-gold-400 hover:shadow-gold-400/30"
            >
              <AndroidIcon className="h-5 w-5" />
              Télécharger pour Android
            </a>
            <a
              href="#captures"
              className="inline-flex items-center gap-2 rounded-full border border-parchment/20 px-8 py-4 font-medium text-parchment/80 transition-colors hover:border-gold-400/50 hover:text-gold-300"
            >
              Voir les captures réelles
            </a>
          </div>
          <div className="mt-10 flex flex-wrap items-center justify-center gap-x-8 gap-y-3 text-sm text-parchment/50 md:justify-start">
            <span className="flex items-center gap-2">
              <ShieldCheck className="h-4 w-4 text-gold-400" />
              Sans collecte de données
            </span>
            <span className="flex items-center gap-2">
              <Star className="h-4 w-4 text-gold-400" />
              Entièrement gratuite
            </span>
            <span className="flex items-center gap-2">
              <Bell className="h-4 w-4 text-gold-400" />
              Rappel quotidien
            </span>
          </div>
        </div>

        <div className="animate-fade-up" style={{ animationDelay: '200ms' }}>
          <RealAppPreview />
        </div>
      </div>
    </section>
  );
}
