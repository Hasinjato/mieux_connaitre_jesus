import {
  BookOpen,
  Bookmark,
  BookmarkCheck,
  HeartHandshake,
  Sunrise,
  WifiOff,
  type LucideIcon,
} from 'lucide-react';
import { Reveal, SectionHeading } from './ui';
import { FEATURES } from '../data';

const ICONS: Record<string, LucideIcon> = {
  BookOpen,
  Sunrise,
  HeartHandshake,
  Bookmark,
  BookmarkCheck,
  WifiOff,
};

export default function Features() {
  return (
    <section id="fonctionnalites" className="py-20 md:py-28">
      <div className="max-w-6xl mx-auto px-4 sm:px-6">
        <Reveal>
          <SectionHeading
            eyebrow="Fonctionnalités"
            title="Tout ce qu’il faut pour grandir dans la foi"
            subtitle="Un compagnon spirituel complet, pensé pour être simple, apaisant et toujours à portée de main."
          />
        </Reveal>

        <div className="grid sm:grid-cols-2 lg:grid-cols-3 gap-5">
          {FEATURES.map((feature, i) => {
            const Icon = ICONS[feature.icon] ?? BookOpen;
            return (
              <Reveal key={feature.title} delay={i * 80}>
                <div className="group h-full rounded-2xl border border-white/8 bg-night-900/70 p-7 transition-all duration-300 hover:border-gold-500/40 hover:bg-night-800 hover:-translate-y-1 hover:shadow-xl hover:shadow-black/30">
                  <div className="flex items-center justify-center w-12 h-12 rounded-xl bg-gold-500/12 border border-gold-500/25 text-gold-400 mb-5 transition-colors group-hover:bg-gold-500/20">
                    <Icon className="w-6 h-6" />
                  </div>
                  <h3 className="font-display text-xl font-semibold text-parchment mb-2">
                    {feature.title}
                  </h3>
                  <p className="text-sm text-parchment/60 leading-relaxed">{feature.description}</p>
                </div>
              </Reveal>
            );
          })}
        </div>
      </div>
    </section>
  );
}
