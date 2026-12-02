import { Download, FileCheck2, Smartphone, Sparkles } from 'lucide-react';
import { Reveal, SectionHeading } from './ui';
import { DOWNLOAD_URL, GITHUB_REPO, STEPS } from '../data';

const STEP_ICONS = [Download, FileCheck2, Sparkles];

export default function HowToGet() {
  return (
    <section id="installation" className="py-20 md:py-28 relative overflow-hidden">
      <div className="absolute inset-0 pointer-events-none">
        <div className="absolute top-0 left-1/2 -translate-x-1/2 w-[50rem] h-72 bg-gold-500/8 blur-[110px] rounded-full" />
      </div>

      <div className="relative max-w-6xl mx-auto px-4 sm:px-6">
        <Reveal>
          <SectionHeading
            eyebrow="Installation"
            title="Trois étapes pour commencer"
            subtitle="L’application se télécharge directement depuis GitHub. Aucun compte, aucune inscription — installez et ouvrez."
          />
        </Reveal>

        <div className="grid md:grid-cols-3 gap-6">
          {STEPS.map((step, i) => {
            const Icon = STEP_ICONS[i] ?? Download;
            return (
              <Reveal key={step.number} delay={i * 120}>
                <div className="relative h-full rounded-2xl border border-white/8 bg-gradient-to-b from-night-900/80 to-night-900/40 p-8 text-center">
                  <span className="absolute top-5 right-6 font-display text-4xl font-semibold text-gold-500/25">
                    {step.number}
                  </span>
                  <div className="flex items-center justify-center w-14 h-14 mx-auto rounded-full bg-gold-500/12 border border-gold-500/30 text-gold-400 mb-6">
                    <Icon className="w-6 h-6" />
                  </div>
                  <h3 className="font-display text-xl font-semibold text-parchment mb-3">
                    {step.title}
                  </h3>
                  <p className="text-sm text-parchment/60 leading-relaxed">{step.description}</p>
                </div>
              </Reveal>
            );
          })}
        </div>

        <Reveal delay={200}>
          <div className="mt-14 rounded-3xl border border-gold-500/25 bg-gradient-to-r from-night-800 via-night-900 to-night-800 p-8 md:p-12 flex flex-col md:flex-row items-center justify-between gap-8">
            <div className="text-center md:text-left">
              <h3 className="font-display text-2xl md:text-3xl font-semibold text-parchment">
                Prêt à commencer votre parcours ?
              </h3>
              <p className="mt-2 text-parchment/60 max-w-md">
                Téléchargez la dernière version de l’application depuis la page officielle du
                projet.
              </p>
              <a
                href={GITHUB_REPO}
                target="_blank"
                rel="noreferrer"
                className="mt-3 inline-block text-sm text-gold-400 hover:text-gold-300 underline underline-offset-4 decoration-gold-500/40"
              >
                Voir le code source du projet sur GitHub
              </a>
            </div>
            <a
              href={DOWNLOAD_URL}
              target="_blank"
              rel="noreferrer"
              className="inline-flex items-center gap-3 rounded-full bg-gold-500 px-8 py-4 font-semibold text-night-950 shadow-xl shadow-gold-500/25 hover:bg-gold-400 transition-colors whitespace-nowrap"
            >
              <Smartphone className="w-5 h-5" />
              Obtenir l’application
            </a>
          </div>
        </Reveal>
      </div>
    </section>
  );
}
