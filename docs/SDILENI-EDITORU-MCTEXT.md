# Sdílení editoru s MCText – posouzení (PRO-03)

Datum: 26. 12. 2026. Oba projekty jsou pozastavené; tohle je analýza
bez zápisu do kódu, rozhodnutí je zapsané v README obou repozitářů.

## Porovnání

| | producer-ai | MCText |
|---|---|---|
| Model práce | editor po řádcích, 3 varianty (`balanced`/`flow`/`rhyme`), výběr per řádek | analýza celého textu: žánr, slabá místa, vylepšení, Suno formát a metatagy |
| AI vrstva | `features/editor/lyricsAi.ts` (~1300 řádků), více poskytovatelů (Gemini, OpenAI, OpenRouter, Groq, Ollama) + on-device MediaPipe na Androidu | `src/services/geminiService.ts`, jen Gemini, cache odpovědí |
| Stav | MVP duben 2026, testy (Vitest) pro core flow, Android shell | prototyp léto 2025, testy doplněné auditem (falešný Gemini klient) |
| Stack | React 19, TS, Vite, Tailwind 4, Capacitor | React 18, TS, Vite, Tailwind 3 |

Společné je téma (české rapové texty) a část promptů/person, ne datový
model: řádkový editor s variantami vs. celotextová analýza se Suno
výstupem jsou různé produkty. Sdílený balíček by dnes znamenal
abstrakci nad dvěma pozastavenými kódovými základnami – náklad bez
užitku.

## Rozhodnutí

- **Neslučovat a nesdílet kód**, dokud je aspoň jeden projekt pozastavený.
- Pokud se editor textů někdy oživí, základem je **producer-ai**
  (novější, testovaný, více poskytovatelů); z MCText se případně
  přenese jen Suno formátování a generování metatagů jako funkce navíc.
- MCText zůstává samostatný pozastavený prototyp; jeho Gemini služba se
  dál neudržuje nad rámec hygieny.
