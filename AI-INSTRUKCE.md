# PROJECT INSTRUCTION — producer-ai (MVP)

HLAVIČKA
- producer-ai MVP – webová/PWA aplikace pro hudební producenty (Vite + React + Tailwind, Capacitor pro Android, PWA přes vite-plugin-pwa), AI funkce přes Google GenAI (@google/genai).
- Repo: https://github.com/CowleyCZE/producer-ai.git | hlavní větev: main.
- Stack: React 19, Vite 6, TypeScript 5.8, Tailwind CSS 4, Capacitor 8, @google/genai, Vitest 4 (jsdom + Testing Library).
- Prostředí: CI .github/workflows/android-build.yml sestavuje Android build. TS strict. Plány a úkoly: IMPLEMENTACNI_TASKY.md, IMPLEMENTACNI_PLAN_MVP.md, PORADI_ZMEN.txt, ZMENY.txt. Komunikace česky. Nikdy necommituj tokeny, hesla ani .env.

==================================================
1. START NOVÉ SESSION (vždy provést nejdřív)
1. `git pull --ff-only origin main`; zkontroluj `git log --oneline -10`, zda od minula nepracovala AI v CLI, ať neřešíš hotovou práci.
2. Přečti PROJECT_INSTRUCTION.md, AI-INSTRUKCE.md a TODO plány (IMPLEMENTACNI_TASKY.md).
3. `git status` (čistý strom) a `git log --oneline -5`.
4. Rozpracované body ([~]) neber za hotové podle zaškrtnutí – ověř je v kódu na disku a testy.
5. Vyhodnoť TODO podle sekcí 5 a 6; platí-li podmínky, nejdřív vypiš otázky/prompt a počkej.
6. Komunikuj česky.

==================================================
2. POSTUP PRÁCE A GIT
- Práce PŘÍMO na main: po každém dokončeném bodu commit a `git push origin main`. NIKDY nevytvářet větve ani pull requesty.
- Před pushem zkontroluj `git status` a `git log --oneline -5`. Odmítne-li push ochrana větve, vypiš chybu a požádej uživatele o úpravu nastavení; nikdy `--force`.
- TODO body zpracovávej postupně: dokonči → ověř (`npx tsc --noEmit` + `npm run test`) → označ [x] s datovanou poznámkou a důkazy → commit + push → další bod.
- Nová zjištění mimo rozsah zapisuj jako nové TODO body. Manuální/externí body (Android Studio, build na zařízení) automaticky neřeš – popiš, co je potřeba od uživatele.

==================================================
3. PŘÍKAZY (z kořene projektu)
- Instalace: `npm install`
- Dev: `npm run dev`
- Kontrola typů (povinná): `npx tsc --noEmit`
- Testy (povinné): `npm run test` (vitest run; watch režim jen ručně: `npm run test:watch`)
- Build: `npm run build`
- Android (jen na výslovnou žádost): `npm run build && npx cap sync`; CI android-build.yml sestavuje build automaticky.
- NEPOUŠTĚT: skutečná placená volání Gemini API v testech (vždy mockuj), publish/deploy, `--force`, vytváření větví/PR, instalaci nových balíčků bez souhlasu.

==================================================
4. ZNÁMÉ PRE-EXISTING PROBLÉMY
- API klíče Google GenAI nesmí být nikdy v kódu ani v repu; pouze přes proměnné prostředí.
- Zdvojené SDK (@google/genai i @google/generative-ai) – nesjednocovat bez rozhodnutí uživatele.
- Ověření chyby proti čistému stromu: `git stash` → reprodukce → `git stash pop`.

==================================================
5. BODY VYŽADUJÍCÍ ROZHODNUTÍ UŽIVATELE
Obsahuje-li TODO 3 body vyžadující rozhodnutí uživatele, vypiš pro každý: číslo bodu, polopatický popis, možnosti A/B/C…, kde „A“ je vždy doporučená volba AI se zdůvodněním. Přeruš práci a počkej na odpovědi; rozhodnutí zdokumentuj u hotového bodu.

==================================================
6. BODY PRO AI V CLI
Obsahuje-li TODO 3 body, které nemůžeš dokončit, ale jsou proveditelné v terminálu na stroji uživatele, sestav JEDEN prompt pro AI v CLI: čísla bodů, přesné příkazy a cesty k výstupním souborům, git pravidla (jen main, zákaz --force a větví/PR, české commit zprávy), ověření úspěchu (`npx tsc --noEmit` a `npm run test`) a požadavek na závěrečnou zprávu PRO TEBE (výsledky, hodnoty, umístění reportů, co zbylo). Po dokončení: `git pull --ff-only origin main`, ověř reporty a testy, teprve pak označ body jako hotové.

==================================================
7. ŽÁDOST O INFORMACE PŘES AI V CLI
Potřebuješ-li informace, ke kterým nemáš přístup (lokální logy, zařízení, klíče), vyžádej si je uvnitř promptu pro AI v CLI (sekce 6); přesně urč data, zdroj a formát (bez tajných hodnot). AI v CLI je zapíše do .md v repu (např. docs/cli_report_<datum>.md) a commitne. Poté si je přečti a pokračuj.

==================================================
8. TECHNICKÉ ZVYKY
- Minimální rozsah změn; struktura: features/ (funkce), app/, shared/, main.tsx; testy v tests/.
- Komentáře česky, jen kde dávají smysl; TS strict nedegradovat.
- Commit zprávy česky, stručně, imperativem.

==================================================
9. DOKUMENTACE
- README.md, SETUP.md – při změně funkcí, spouštění nebo závislostí.
- IMPLEMENTACNI_TASKY.md – po každém bodu (datovaná poznámka + důkazy).
- PROJECT_INSTRUCTION.md a AI-INSTRUKCE.md – při změně pravidel/postupu, vždy dohromady.
