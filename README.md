# BAISM-CW-3

Aplikacja Android (Kotlin, Jetpack Compose) rozmawiająca z Rick & Morty API
(https://rickandmortyapi.com/) — ćwiczenie BAISM, zadanie 3.

## Funkcje
- **Lista postaci** — `GET /api/character` (LazyColumn).
- **Postać po ID** — `GET /api/character/{id}` (pole na ID + karta z danymi).

## Struktura
- `data/ApiService.kt` — 2 endpointy Retrofit.
- `data/Network.kt` — Retrofit + OkHttp, **przełącznik certificate pinningu**.
- `data/Models.kt` — modele odpowiedzi.
- `ui/MainScreen.kt`, `ui/MainViewModel.kt` — UI Compose + logika.
- `res/xml/network_security_config.xml` — NSC (user CA w debug).

## Odwzorowanie kroków sprawozdania
- **Kroki 2-3 (bez zaufania do user CA):** w `network_security_config.xml` zostaw
  samo `base-config` (system) — zakomentuj `debug-overrides`. mitmproxy nie
  odszyfruje ruchu.
- **Kroki 4-5 (user CA w debug):** `debug-overrides` z `certificates src="user"`
  (domyślnie włączone). mitmproxy przechwytuje i modyfikuje ruch.
- **Kroki 6-8 (pinning):** w `Network.kt` ustaw `ENABLE_PINNING = true` i wpisz
  `PIN` uzyskany openssl-em. Pinning odrzuca certyfikat mitmproxy.

## Lokalnie
```bash
./gradlew assembleDebug
```
