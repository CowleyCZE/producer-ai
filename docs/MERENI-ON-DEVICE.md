# Měření výkonu on-device inference (PRO-02)

Stav: měřicí kód je připravený, **skutečné měření vyžaduje Android
zařízení s modelem** – to je blokátor, výsledky zatím neexistují a
nesmí se odhadovat.

## Co se měří

Instrumentační test
`android/app/src/androidTest/java/com/producer/ai/app/InferenceBenchmarkTest.kt`:

- čas inicializace modelu (`LyricsEditorService.initialize()`, MediaPipe
  `gemma-it-2b-int4.tflite` z assets),
- doba odezvy analýzy pro pevný vzorový text (5 opakování, medián),
- stav baterie před/po sérii (BatteryManager, %) a model zařízení.

Test se přeskočí (Assume), když model v assets chybí, takže běžné CI
bez modelu nepadá.

## Postup měření na zařízení

1. Vložit model `gemma-it-2b-int4.tflite` do `android/app/src/main/assets/`
   (necommitovat – velký soubor, licence modelu).
2. Připojit zařízení (arm64), nabít nad 80 %, vypnout úsporný režim,
   nechat vychladnout.
3. Spustit:
   `./gradlew connectedDebugAndroidTest -Pandroid.testInstrumentationRunnerArguments.class=com.producer.ai.app.InferenceBenchmarkTest`
   (z adresáře `android/`).
4. Výstup `BENCHMARK ...` z logcatu zapsat sem do tabulky níže včetně
   zařízení, verze Androidu a teploty/okolností.
5. Spotřebu při souvislém používání změřit zvlášť: 15 minut opakované
   analýzy, pokles baterie v %; ideálně přes Battery Historian.

## Výsledky

| Datum | Zařízení | Android | Inicializace | Medián odezvy | Baterie před/po | Poznámka |
|---|---|---|---|---|---|---|
| – | zatím neměřeno | | | | | čeká na zařízení s modelem |
