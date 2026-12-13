Mini IMDb – Movie Catalog App

1. Opis projekta
Mini IMDb je Android aplikacija namijenjena pregledavanju filmskog kataloga. 
Razvijena je u programskom jeziku Java koristeći Android Studio.

Aplikacija omogućava korisnicima pregled filmova, osnovnih informacija, ocjena i glumačke postave.

2. Korištene tehnologije
- Java
- Android Studio
- XML
-Android SDK
- RecyclerView
- SharedPreferences

3. Funkcionalnosti aplikacije

- Popis filmova:Prikaz najmanje 20 filmova s posterima, nazivima, žanrovima i ocjenama.
- Detalji filma:Prikaz postera, naziva, žanra, ocjene i opisa filma.
- Glumci:Prikaz fotografija i imena glumaca.
- Ocjenjivanje:Korisnik može ocijeniti film pomoću RatingBar komponente. Ocjena se pohranjuje lokalno.
- Pretraživanje:Omogućeno je pretraživanje filmova prema nazivu.
- Favoriti:Korisnik može označiti film kao omiljeni ili ga ukloniti iz favorita. Odabir se pohranjuje lokalno.

4. Struktura projekta

- adapters -adapteri za prikaz filmova i glumaca.
- data - podaci o filmovima.
- models - klase Movie i Actor.
- res/layout - XML datoteke korisničkog interfejsa.
- res/drawable - posteri filmova i fotografije glumaca.
- MainActivity - početni zaslon.
- movieDetailsActivity - zaslon s detaljima filma.

5. Pokretanje projekta

1. Instalirati Android Studio.
2. Preuzeti ili klonirati repozitorij s GitHuba.
3. Otvoriti projekat u Android Studiju.
4. Sačekati završetak Gradle Sync procesa.
5. Pokrenuti aplikaciju na Android emulatoru ili Android uređaju.

6. Pohrana podataka

Podaci o filmovima i glumcima definirani su lokalno u Java klasama. Korisničke ocjene i odabrani favoriti pohranjuju se pomoću SharedPreferences.

7. Dizajn aplikacije

Aplikacija koristi tamnu temu s crnom pozadinom, bijelim tekstom i zlatnim detaljima.

8. Autor

Student: Marinela Džido

Predmet:Razvoj mobilnih aplikacija

Projekt: Mini IMDb