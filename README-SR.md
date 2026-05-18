# ⚽ Panini WC 2026 — Digitalni Album

Android aplikacija za praćenje Panini World Cup 2026 kolekcije sličica.

## 📱 O aplikaciji

Aplikacija omogućava korisnicima da digitalno prate svoju Panini WC 2026 kolekciju sličica, upravljaju duplikatima i koordiniraju razmenu sa prijateljima.

## ✨ Funkcionalnosti

- ✅ Praćenje posedovanih sličica za svih 48 timova
- 🔄 Upravljanje duplikatima
- ❌ Lista nedostajućih sličica
- 📤 Deljenje lista duplikata/nedostajućih putem poruka
- 🔍 Pretraga po imenu igrača ili kodu sličice
- 📊 Statistika popunjenosti albuma
- 🔐 Firebase autentifikacija sa kontrolom pristupa
- 📵 Potpuna offline funkcionalnost

## 🛠️ Tehnologije

- **Kotlin** — programski jezik
- **Jetpack Compose** — UI framework
- **Room Database** — lokalna baza podataka
- **Hilt** — dependency injection
- **Firebase Auth** — autentifikacija korisnika
- **Firebase Firestore** — kontrola pristupa i logovi
- **MVVM** — arhitekturalni pattern
- **Navigation Compose** — navigacija unutar aplikacije

## 🏗️ Arhitektura
app/
├── data/
│   ├── local/          # Room baza, DAO, entiteti
│   ├── repository/     # Repozitorijumi
│   └── seed/           # Punjenje baze
├── domain/
│   ├── model/          # Domain modeli
│   └── usecase/        # Use case-ovi
├── presentation/       # UI ekrani i ViewModeli
├── di/                 # Hilt moduli
└── util/               # Pomoćne klase

## 🔐 Autentifikacija

Aplikacija koristi Firebase Authentication i Firestore za kontrolu pristupa:
- Korisnici se prijavljuju sa email/lozinkom
- Admin kontroliše ko ima pristup aplikaciji
- Svaka prijava se loguje (email, uređaj, vreme)

## 📋 Podaci albuma

- **FWC sekcija** — 20 specijalnih sličica
- **Coca-Cola sekcija** — 12 specijalnih sličica
- **48 timova** u grupama A-L — po 18 sličica po timu

Ukupno: **~992 sličice**

## 🚀 Pokretanje projekta

1. Kloniraj repozitorijum
```bash
git clone https://github.com/TVOJE_KORISNICKO_IME/WorldCup2026-Panini-Album.git
```

2. Otvori u Android Studio

3. Dodaj sopstveni `google-services.json` iz Firebase konzole

4. Pokreni aplikaciju

> ⚠️ **Napomena:** `google-services.json` nije uključen iz sigurnosnih razloga. Potrebno je kreirati sopstveni Firebase projekat.

## 👨‍💻 Autor

**Aleksandar Radovanović**  
📧 radovanovica2003@gmail.com

## 📄 Licenca

Ovaj projekat je open source i dostupan pod [MIT licencom](LICENSE).