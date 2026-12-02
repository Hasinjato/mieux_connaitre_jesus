import { useState } from 'react';
import { ChevronDown, Mail } from 'lucide-react';
import { Reveal, SectionHeading } from './ui';
import { FAQ, ISSUES_URL } from '../data';

export default function Faq() {
  const [openIndex, setOpenIndex] = useState<number | null>(0);

  return (
    <section id="questions" className="py-20 md:py-28">
      <div className="max-w-3xl mx-auto px-4 sm:px-6">
        <Reveal>
          <SectionHeading
            eyebrow="Questions fréquentes"
            title="Tout ce qu’il faut savoir"
          />
        </Reveal>

        <div className="space-y-3">
          {FAQ.map((item, i) => {
            const open = openIndex === i;
            return (
              <Reveal key={item.question} delay={i * 60}>
                <div
                  className={`rounded-2xl border transition-colors ${
                    open
                      ? 'border-gold-500/40 bg-night-800'
                      : 'border-white/8 bg-night-900/60 hover:border-white/20'
                  }`}
                >
                  <button
                    onClick={() => setOpenIndex(open ? null : i)}
                    className="w-full flex items-center justify-between gap-4 px-6 py-5 text-left"
                    aria-expanded={open}
                  >
                    <span className="font-medium text-parchment">{item.question}</span>
                    <ChevronDown
                      className={`w-5 h-5 text-gold-400 shrink-0 transition-transform duration-300 ${
                        open ? 'rotate-180' : ''
                      }`}
                    />
                  </button>
                  <div
                    className={`grid transition-all duration-300 ease-out ${
                      open ? 'grid-rows-[1fr] opacity-100' : 'grid-rows-[0fr] opacity-0'
                    }`}
                  >
                    <div className="overflow-hidden">
                      <p className="px-6 pb-5 text-sm text-parchment/65 leading-relaxed">
                        {item.answer}
                      </p>
                    </div>
                  </div>
                </div>
              </Reveal>
            );
          })}
        </div>

        <Reveal delay={150}>
          <div className="mt-12 rounded-2xl border border-white/8 bg-night-900/60 p-8 text-center">
            <Mail className="w-8 h-8 text-gold-400 mx-auto mb-4" />
            <h3 className="font-display text-2xl font-semibold text-parchment">
              Vous ne trouvez pas votre réponse ?
            </h3>
            <p className="mt-2 text-sm text-parchment/60 max-w-md mx-auto">
              Écrivez-nous directement via le formulaire de contact, ou ouvrez une discussion sur
              la page GitHub du projet.
            </p>
            <div className="mt-6 flex flex-col sm:flex-row items-center justify-center gap-3">
              <a
                href="#contact"
                className="inline-flex items-center gap-2 rounded-full bg-gold-500 px-6 py-3 text-sm font-semibold text-night-950 hover:bg-gold-400 transition-colors"
              >
                Nous écrire
              </a>
              <a
                href={ISSUES_URL}
                target="_blank"
                rel="noreferrer"
                className="inline-flex items-center gap-2 rounded-full border border-gold-500/40 px-6 py-3 text-sm font-semibold text-gold-300 hover:bg-gold-500/10 transition-colors"
              >
                Ouvrir une discussion sur GitHub
              </a>
            </div>
          </div>
        </Reveal>
      </div>
    </section>
  );
}
