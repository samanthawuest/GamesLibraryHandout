# Testbericht GamesLibrary Backend
Datum: 8.12.2026, Name: Catherine Frank, Rolle: Dev, Team: Samantha & Catherine, Commit: 0cc8938

### Umfang
Was wurde getested?
- Die GET Endpunkte der Controller-Schicht und alle übrigen Tests. Die Service der controller wurden gemocked.

Was wurde nicht getested?
- POST, PUT und DELETE Endpunkte, Frontend, Datenbank.

### Ergebnisse der tests:

| id | Testfall                                                                                                                  | Erwartet                              | Ergebnis |
|---|---------------------------------------------------------------------------------------------------------------------------|---------------------------------------|----------|
| 1 | GameControllerTest: sollZweiSpieleLiefernWennListeGefüllt                                                                 | 200 & Einträge, erster Titel „Silksong“ | bestanden |
| 2 | GameControllerTest: sollTrefferLiefernWennSucheNachSilksong                                                               | 200 & 1 Treffer „Silksong“            | bestanden |
| 3 | GameControllerTest: soll404LiefernWennIdUnbekannt                                                                         | 404 & Feld message                    | bestanden |
| 4 | GameApiIntegrationTest (4), GameServiceTest (9), GameBadgesTest (2), TitleNormalizerTest (6), BackendApplicationTests (1) | steht in den respektiven Testklassen. | 22 von 22 bestanden |

### Bekannte probleme die behoben werden müssen:
| id | Beschreibung | Schweregrad | Komponente |
|----|--------------|-------------|------------|
| D1 | GET /api/games/search ohne Parameter title liefert 500 statt 400. GlobalExceptionHandler fängt Exception.class und behandelt Spring-400-Fehler als Serverfehler (per Probe-Test reproduziert) | mittel | GlobalExceptionHandler |

### Zahlen die die Tests ergeben haben:
- Testabdeckung: 227/409 Instruktionen = 55% Gesamt 
  - GameController: 11/41 Instruktionen = 27%
- Durchlaufquote: 25/25 geplante Tests durchgeführt = 100%
- Erfolgsquote: 25/25 durchgeführte Tests bestanden = 100%
- Fehlerdichte: 1 Problem(Defekt)/134 Zeilen × 1000 = 7,5 pro 1000 Zeilen

### Empfehlung
Nicht freigeben. Tests sind noch nicht gut genug bzw. haben ein Problem aufgezeigt. Statuscode 500 statt 400 ist offen und wird von nichts getestet. Heisst die 100% Erfolgsquote bringt da nicht viel. Zusätzlich sind viele wichtige weitere Aspekte wie POST, DELETE und co. des Controllers noch ungetestet.
