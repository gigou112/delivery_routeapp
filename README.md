# Delivery Route App - Trivia Android editie

Deze repo bevat nu twee varianten:

- `index.html`: een simpele web-trivia game.
- `android_app/`: een Android trivia app (Kotlin) met meerdere functies.

## Android trivia functies

De Android versie bevat meerdere trivia-modi en gameplay functies:

- Categorie-filter (Aardrijkskunde, Wetenschap, Geschiedenis)
- Moeilijkheid-filter (Makkelijk, Gemiddeld, Moeilijk)
- Timed mode (15 seconden per vraag)
- 50/50 hulpmiddel (één keer per ronde)
- Skip vraag (één keer per ronde)
- Streak bonus (vanaf 3 juiste antwoorden krijg je extra punten)
- Lokale highscore met `SharedPreferences`

## Bestanden

Belangrijkste bestanden voor de Android app:

- `android_app/MainActivity.kt`
- `android_app/TriviaEngine.kt`
- `android_app/TriviaRepository.kt`
- `android_app/TriviaQuestion.kt`
- `android_app/res/layout/activity_main.xml`
- `android_app/res/AndroidManifest.xml`

## Web versie starten

```bash
python3 -m http.server 8000
```

Ga naar `http://localhost:8000`.
