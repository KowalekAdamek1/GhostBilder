# GhostBuilder — Paczka pod GitHub Actions

## Jak zbudować gotowy `.jar`
1. Wrzuć zawartość tego ZIP-a do swojego repozytorium GitHub z modem GhostBuilder (nadpisując/dodając pliki w `src/` oraz `.github/`).
2. Wejdź w zakładkę **Actions** na GitHubie — workflow **Build GhostBuilder JAR** odpali się automatycznie.
3. Po zakończeniu pobierz gotowy plik `.jar` z sekcji **Artifacts** -> `ghostbuilder-jar`.

## Co zawiera paczka
- `ModConfig.java` — przełączniki dla Easy Place, Shulker Extract i Auto-ESC
- `SchematicManager.java` — kolejka bloków schematu
- `InventoryHelper.java` — szukanie i wybieranie itemów z ekwipunku / shulkera
- `ShulkerExtractor.java` — wyjmowanie z shulkera, weryfikacja podniesienia i automatyczne ESC przy błędzie
- `ModernBuilderScreen.java` — ciemne GUI z przyciskami
- `.github/workflows/build-jar.yml` — automatyczny build `./gradlew remapJar`
