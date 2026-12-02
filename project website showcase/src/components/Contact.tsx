import { useState, type FormEvent } from 'react';
import { Mail, Send } from 'lucide-react';
import { Reveal, SectionHeading } from './ui';
import { CONTACT_EMAIL } from '../data';

export default function Contact() {
  const [name, setName] = useState('');
  const [email, setEmail] = useState('');
  const [message, setMessage] = useState('');

  const mailto = (e: FormEvent) => {
    e.preventDefault();
    const subject = `Message de ${name || 'un visiteur du site'}`;
    const body = `${message}\n\n—\nEnvoyé par : ${name}\nAdresse de réponse : ${email}`;
    window.location.href = `mailto:${CONTACT_EMAIL}?subject=${encodeURIComponent(
      subject
    )}&body=${encodeURIComponent(body)}`;
  };

  const inputClass =
    'w-full rounded-xl border border-white/10 bg-night-950/70 px-4 py-3 text-sm text-parchment placeholder:text-parchment/35 outline-none transition-colors focus:border-gold-500/60 focus:ring-1 focus:ring-gold-500/40';

  return (
    <section id="contact" className="py-20 md:py-28 bg-night-900/50">
      <div className="max-w-2xl mx-auto px-4 sm:px-6">
        <Reveal>
          <SectionHeading
            eyebrow="Contact"
            title="Écrivez-nous"
            subtitle="Une question, une suggestion ou une remarque sur l’application ? Envoyez-nous un message, nous serons heureux de vous lire."
          />
        </Reveal>

        <Reveal delay={100}>
          <form
            onSubmit={mailto}
            className="rounded-3xl border border-white/8 bg-night-900/70 p-7 md:p-9 space-y-5"
          >
            <div className="grid sm:grid-cols-2 gap-5">
              <div>
                <label htmlFor="contact-name" className="mb-2 block text-sm font-medium text-parchment/80">
                  Votre nom
                </label>
                <input
                  id="contact-name"
                  type="text"
                  required
                  value={name}
                  onChange={(e) => setName(e.target.value)}
                  placeholder="Marie Dupont"
                  className={inputClass}
                />
              </div>
              <div>
                <label htmlFor="contact-email" className="mb-2 block text-sm font-medium text-parchment/80">
                  Votre adresse e-mail
                </label>
                <input
                  id="contact-email"
                  type="email"
                  required
                  value={email}
                  onChange={(e) => setEmail(e.target.value)}
                  placeholder="marie@exemple.fr"
                  className={inputClass}
                />
              </div>
            </div>
            <div>
              <label htmlFor="contact-message" className="mb-2 block text-sm font-medium text-parchment/80">
                Votre message
              </label>
              <textarea
                id="contact-message"
                required
                rows={6}
                value={message}
                onChange={(e) => setMessage(e.target.value)}
                placeholder="Bonjour, je souhaiterais vous faire part d’une suggestion…"
                className={`${inputClass} resize-none`}
              />
            </div>
            <button
              type="submit"
              className="w-full inline-flex items-center justify-center gap-2.5 rounded-full bg-gold-500 px-8 py-4 font-semibold text-night-950 shadow-lg shadow-gold-500/20 hover:bg-gold-400 transition-colors"
            >
              <Send className="w-4 h-4" />
              Envoyer le message
            </button>
            <p className="flex items-center justify-center gap-2 text-xs text-parchment/45">
              <Mail className="w-3.5 h-3.5" />
              Votre messagerie s’ouvrira pour envoyer le message à {CONTACT_EMAIL}
            </p>
          </form>
        </Reveal>
      </div>
    </section>
  );
}
