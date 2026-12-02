# Project memory

## Product intent & audience

- Showcase/landing website for a Kotlin Android app named **Mieux Connaître Jésus** (spiritual/biblical study app).
- Primary goal: present the app professionally and drive APK downloads via GitHub Releases.
- Audience: French-speaking Christian users interested in daily Bible study, meditation, prayer, and verses.
- Source repo: `github.com/Hasinjato/mieux_connaitre_jesus`. Download links target `/releases`.

## Brand personality & voice

- French-language site throughout.
- Tone: serene, elegant, spiritual, trustworthy — not flashy.

## Visual design & UX direction

- Dark theme with golden accents; CSS gradients and textures for backgrounds.
- Lucide React icons used throughout.
- **Hero**: now displays a real app screenshot (not CSS mockup); CTA button "Télécharger pour Android" uses a dedicated Android icon (not phone icon).
- **Screenshot gallery**: new section showcasing 13 real app screenshots with fullscreen lightbox, arrow navigation, and keyboard close support.
- Sections: Hero (real screenshot + Android-icon CTA), Screenshot gallery (13 real captures), Features (6 cards), Installation (3 steps), Testimonials (3), FAQ + Contact (GitHub link).
- Fully responsive; scroll-in appearance animations.

## Decisions, constraints & rationale

- Real screenshots now available: 13 captures extracted from a `.tar.gz` archive originally saved as `.md` (`.md` suffix removed, then decompressed). Intermediate archive file deleted after extraction.
- Screenshots are stored as public image assets and displayed prominently from the hero onward.
- No external UI/theme packages; Tailwind + Lucide only.
- Uses `@/` path alias for imports; vite-react framework.
- Download/source links hardcoded to GitHub repo/releases URL.

## Open questions & assumptions

- Repo visibility: is it intentionally private, or should it be made public for download links to resolve?
- Real app features: feature card descriptions are still inferred from app name/screenshots — may need verification against actual app functionality.
- Testimonials: currently fabricated; need real user quotes or removal.
- Language scope: site is French only; is an English or Malagasy version needed?
- APK hosting: will downloads come from GitHub Releases or another host?

I've updated the memory to reflect:
- The hero button now uses an Android icon instead of a phone icon
- 13 real screenshots were extracted from the archive and are now stored as public image assets
- A new screenshot gallery section was added with fullscreen lightbox navigation
- The hero now uses a real app screenshot instead of the CSS mockup
- The intermediate archive file was deleted after extraction
- Removed the resolved open questions about screenshots (no longer placeholders)