# Review-Checkliste

Jede Frage wird mit Ja oder Nein beantwortet. Ein Nein ist ein Befund.

| Nr | Gruppe | Frage | Wo prüfen |
|---|---|---|---|
| 1 | Namen und Lesbarkeit | Sind die Variabel Namen ausformuliert? | Datei |
| 2 | Namen und Lesbarkeit | Werden unbekannte Zahlen als Konstante gespeichert? | SonarLint |
| 3 | Funktionen und Klassen | Hat die Methode mehr als 3 if Schlaufen? | SonarLint |
| 4 | Funktionen und Klassen | Werden zusammengehörende Parameter in Objekten geteilt? | SonarLint |
| 5 | Funktionen und Klassen | Wird code dupliziert? | Datei |
| 6 | Tests | Sind die erwarteten Ergebnisse in den Testnamen formuliert? | Datei |
| 7 | Tests | Werden alle Testfälle abgedeckt? | Datei/Test Coverage in IDEA |
| 8 | Tests | Ist der Ablauf der Testfälle nachvollziehbar? | Datei |
| 9 | Sicherheit und Konfiguration | Sind im Code hard coded Passwörter vorhanden? | Datei |
| 10 | Sicherheit und Konfiguration | Geben Logs kritische Daten oder Systemdaten preis? | Datei |
