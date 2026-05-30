# Grupi18_knk26
## Zhvilimi i sitemit interaktiv per prezantimin e rezultateve te futbollit

## Përshkrimi i Projektit

**Football Results System** është një aplikacion desktop i zhvilluar për lëndën **Komunikimi Njeri-Kompjuter (KNK)**. Projekti është ndërtuar me **JavaFX** dhe ka për qëllim menaxhimin dhe shfaqjen e rezultateve të futbollit në mënyrë të thjeshtë, të qartë dhe të përshtatshme për përdoruesin.

Aplikacioni mundëson menaxhimin e ligave, ekipeve, lojtarëve, ndeshjeve dhe tabelës së renditjes. Gjithashtu përfshin funksionalitete si login/register, dashboard me statistika, lokalizim në dy gjuhë, dizajn të përshtatshëm për përdorues dhe ndarje të qartë të logjikës së projektit në shtresa.

---

## Qëllimi i Projektit

Qëllimi kryesor i këtij projekti është krijimi i një sistemi interaktiv ku përdoruesi mund të shohë dhe menaxhojë të dhëna rreth futbollit. Projekti fokusohet jo vetëm në funksionalitet, por edhe në eksperiencën e përdoruesit, duke përdorur parimet e KNK-së si:

* ndërfaqe e kuptueshme;
* navigim i thjeshtë;
* forma të qarta për futjen e të dhënave;
* mesazhe informuese për përdoruesin;
* dizajn i organizuar;
* qasje më e mirë për përdorues të ndryshëm.

---

## Teknologjitë e Përdorura

Projekti është zhvilluar duke përdorur këto teknologji:

* **Java**
* **JavaFX**
* **FXML**
* **CSS**
* **Maven**
* **SQLite / MySQL**
* **JDBC**
* **BCrypt për enkriptimin e fjalëkalimeve**
* **Scene Builder**
* **IntelliJ IDEA**

---

## Funksionalitetet Kryesore

Sistemi përfshin këto funksionalitete:

* Regjistrimi i përdoruesve
* Kyçja në sistem
* Dalja nga sistemi
* Menaxhimi i ligave
* Menaxhimi i ekipeve
* Menaxhimi i lojtarëve
* Menaxhimi i ndeshjeve
* Shfaqja e rezultateve
* Shfaqja e tabelës së renditjes
* Dashboard me statistika
* Grafikë për paraqitje vizuale të të dhënave
* Lokalizim në dy gjuhë
* Role të përdoruesve, si admin dhe user
* Kontroll i qasjes në disa pjesë të sistemit
* Validim i të dhënave
* Mesazhe paralajmëruese dhe informuese


## Arkitektura e Projektit

Projekti është ndarë në disa shtresa:

### 1. Models

Këto klasa përfaqësojnë objektet kryesore të sistemit, si `User`, `Team`, `League`, `Match` dhe `Standing`.

### 2. DTO

DTO përdoret për bartjen e të dhënave ndërmjet shtresave të ndryshme të aplikacionit. Kjo ndihmon që të mos përdoren direkt modelet në çdo pjesë të sistemit.

### 3. Mappers

Mapper-at përdoren për konvertimin e të dhënave nga databaza në objekte Java dhe anasjelltas. Për shembull, `UserMapper` e kthen një rresht nga `ResultSet` në objekt `User`.

### 4. Repository

Repository është shtresa që komunikon direkt me databazën. Këtu përdoren query SQL, `PreparedStatement` dhe lidhja me databazën.

### 5. Services

Service përmban logjikën kryesore të aplikacionit. Për shembull, kontrollon nëse login është valid, nëse të dhënat janë të sakta, dhe thërret repository për ruajtje ose lexim të të dhënave.

### 6. Controllers

Controller-at lidhen me FXML files dhe kontrollojnë veprimet që ndodhin në ndërfaqe, si klikimi i butonave, mbushja e tabelave dhe shfaqja e mesazheve.

---

## Databaza

Projekti përdor databazë për ruajtjen e të dhënave. Tabelat kryesore të projektit janë:

* `users`
* `leagues`
* `teams`
* `players`
* `matches`
* `standings`

Shembull i tabelës `users`:

```sql
CREATE TABLE users (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    username TEXT NOT NULL UNIQUE,
    email TEXT NOT NULL UNIQUE,
    password TEXT NOT NULL,
    role TEXT NOT NULL DEFAULT 'USER'
);
```

Shembull i tabelës `leagues`:

```sql
CREATE TABLE leagues (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    name TEXT NOT NULL,
    country TEXT NOT NULL,
    season TEXT NOT NULL
);
```

Databaza përdoret për të ruajtur informatat që futen nga përdoruesi dhe për t’i shfaqur ato në aplikacion.

---

## Login dhe Register

Sistemi ka funksionalitet për regjistrim dhe kyçje të përdoruesve.

Gjatë regjistrimit, përdoruesi jep të dhënat e tij dhe fjalëkalimi ruhet në mënyrë më të sigurt duke përdorur hashing. Gjatë kyçjes, sistemi kontrollon nëse email/username dhe password janë të sakta.

Pas kyçjes, përdoruesi dërgohet në faqen kryesore të aplikacionit. Nëse përdoruesi është admin, ai mund të ketë qasje në funksionalitete shtesë për menaxhim.

---

## Roli i Adminit dhe Userit

Sistemi mund të përdorë role për të dalluar përdoruesit.

### Admin

Admini mund të ketë qasje në funksionalitete si:

* shtimi i të dhënave;
* ndryshimi i të dhënave;
* fshirja e të dhënave;
* menaxhimi i ligave, ekipeve, lojtarëve dhe ndeshjeve.

### User

Useri i zakonshëm mund të shohë të dhënat, rezultatet, tabelat dhe statistikat, por nuk ka qasje në të gjitha funksionet administrative.

---

## Përdorimi i JavaFX dhe FXML

Ndërfaqja e aplikacionit është ndërtuar me JavaFX dhe FXML. FXML përdoret për ndërtimin e pamjes vizuale, ndërsa controller-at përdoren për logjikën që ndodh pas veprimeve të përdoruesit.

Kjo ndarje e bën projektin më të organizuar, sepse dizajni dhe logjika nuk janë të përziera në një vend.

---

## Dizajni dhe Përvoja e Përdoruesit

Dizajni i aplikacionit është krijuar që të jetë i thjeshtë dhe i kuptueshëm. Janë përdorur ngjyra, hapësira, butona dhe tabela në mënyrë që përdoruesi ta kuptojë lehtë se çfarë duhet të bëjë.

Elementet kryesore të dizajnit janë:

* forma të qarta për login dhe register;
* tabela për shfaqjen e të dhënave;
* butona për shtim, ndryshim dhe fshirje;
* mesazhe informuese;
* menu dhe navigim i thjeshtë;
* dizajn i njëtrajtshëm në të gjitha faqet.

---

## Lokalizimi

Projekti përfshin lokalizim në dy gjuhë. Kjo do të thotë që disa tekste të aplikacionit mund të shfaqen në gjuhë të ndryshme, për shembull në shqip dhe anglisht.

Kjo është e rëndësishme sepse e bën aplikacionin më të përshtatshëm për përdorues të ndryshëm.

---

## Validimi i të Dhënave

Në projekt është përdorur validimi i të dhënave për të parandaluar futjen e informatave të pasakta. Për shembull:

* fushat nuk duhet të jenë bosh;
* email duhet të ketë format të saktë;
* password duhet të jetë i vlefshëm;
* të dhënat numerike duhet të jenë në format të saktë;
* përdoruesi duhet të marrë mesazh nëse diçka nuk është në rregull.

---

## Si të Ekzekutohet Projekti

Për ta ekzekutuar projektin duhet të ndiqen këta hapa:

1. Hap projektin në IntelliJ IDEA.
2. Sigurohu që Java dhe Maven janë të instaluara.
3. Kontrollo që dependencies në `pom.xml` janë të sakta.
4. Krijo databazën duke përdorur file `schema.sql`.
5. Kontrollo konfigurimin e databazës në `DatabaseConnection.java`.
6. Ekzekuto klasën `Main.java`.

Komanda përmes Maven:

```bash
mvn clean javafx:run
```

---

## Dependencies Kryesore

Në `pom.xml` përdoren dependencies për:

* JavaFX Controls
* JavaFX FXML
* SQLite JDBC
* MySQL Connector
* BCrypt

Këto libraries ndihmojnë aplikacionin që të lidhet me databazën, të ndërtojë ndërfaqen grafike dhe të menaxhojë sigurinë e fjalëkalimeve.

---

## Problemet e Zgjidhura Gjatë Zhvillimit

Gjatë zhvillimit të projektit janë hasur dhe zgjidhur disa probleme, si:

* konfigurimi i `module-info.java`;
* hapja e controller-ave nga FXML;
* lidhja me databazën;
* krijimi i strukturës së projektit;
* ndarja e projektit në repository, service, mapper dhe controller;
* problemet me path të FXML dhe CSS;
* menaxhimi i roleve;
* ruajtja dhe leximi i të dhënave nga databaza.

---

## Punuar nga

Projekti është punuar nga grupi:

* Blendina Sadiku
* Blinera Berisha
* Dion Rexhepi
* Drini Piraj
* Eda Krasniqi
* Elira Bytyqi

---

## Përfundim

Football Results System është një projekt desktop i zhvilluar për lëndën KNK, i cili kombinon JavaFX, databazë, FXML, CSS dhe strukturë të organizuar të kodit. Projekti demonstron përdorimin e koncepteve të rëndësishme si ndarja në shtresa, puna me databazë, validimi i të dhënave, autentikimi i përdoruesve dhe krijimi i një ndërfaqeje të përshtatshme për përdoruesin.

Ky projekt mund të zgjerohet edhe më shumë në të ardhmen duke shtuar funksionalitete si njoftime, statistika më të avancuara, raportime, eksportim të të dhënave dhe dizajn edhe më interaktiv.
