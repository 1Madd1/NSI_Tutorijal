# NSI_Tutorijal – Primena tehnika promptovanja u programiranju

## Sadržaj

1. [Opis projekta](#1-opis-projekta)
2. [Problem i motivacija](#2-problem-i-motivacija)
3. [Tehnike promptovanja i primeri](#3-tehnike-promptovanja-i-primeri)
   - [3.1. Prompt 1 – Promptovanje zasnovano na ograničenjima (Constraint-based Prompting)](#31-prompt-1--promptovanje-zasnovano-na-ograničenjima-constraint-based-prompting)
   - [3.2. Prompt 2 – Promptovanje zasnovano na ulozi (Role Prompting)](#32-prompt-2--promptovanje-zasnovano-na-ulozi-role-prompting)
   - [3.3. Prompt 3 – Planiranje pre generisanja koda (Plan-first Prompting)](#33-prompt-3--planiranje-pre-generisanja-koda-plan-first-prompting)
   - [3.4. Prompt 4 – Promptovanje pomoću primera (Few-Shot Prompting)](#34-prompt-4--promptovanje-pomoću-primera-few-shot-prompting))
   - [3.5. Prompt 5 – Iterativno promptovanje (Iterative Prompting)](#35-prompt-5--iterativno-promptovanje-iterative-prompting)
4. [Metodologija rada i poređenje](#4-metodologija-rada-i-poređenje)
5. [Struktura repozitorijuma](#5-struktura-repozitorijuma)
6. [Tehnologije i alati](#6-tehnologije-i-alati)
7. [Preduslovi i troškovi](#7-preduslovi-i-troškovi)
   - [7.1. Preduslovi](#71-preduslovi)
   - [7.2. Nalozi, pretplate i hardver](#72-nalozi-pretplate-i-hardver)
   - [7.3. Procena troškova i datum provere](#73-procena-troškova-i-datum-provere)
8. [Preduslovi i troškovi](#preduslovi-i-troškovi)
   - [8.1. Preuzimanje projekta](#81-preuzimanje-projekta)
   - [8.2. Provera instaliranih alata](#82-provera-instaliranih-alata)
   - [8.3. Otvaranje u IntelliJ IDEA](#83-otvaranje-u-intellij-idea)
   - [8.4. Izgradnja projekta](#84-izgradnja-projekta)
   - [8.5. Pokretanje testova](#85-pokretanje-testova)
   - [8.6. Pokretanje pojedinačnih primera](#86-pokretanje-pojedinačnih-primera)
9. [Testiranje i reprodukcija eksperimenata](#9-testiranje-i-reprodukcija-eksperimenata)
   - [9.1. Automatizovani testovi](#91-automatizovani-testovi)
   - [9.2. Ponavljanje prompt eksperimenata](#92-ponavljanje-prompt-eksperimenata)
10. [Ograničenja](#10-ograničenja)
11. [Upotreba AI-ja](#11-upotreba-ai--ja)Korišćeni AI alat
   - [11.1. Korišćeni AI alat](#111-korišćeni-ai-alat)
   - [11.2. Način korišćenja](#112-način-korišćenja)
   - [11.3. Odgovornost i provera AI generisanog sadržaja](#113-odgovornost-i-provera-ai-generisanog-sadržaja)
12. [Zaključak](#12-zaključak)
13. [Literatura i korisni izvori](#13-literatura-i-korisni-izvori)

## 1. Opis projekta

`NSI_Tutorijal` je edukativni projekat koji demonstrira kako način formulisanja upita (promptova) utiče na odgovore generativnih AI alata pri rešavanju programerskih zadataka.

Projekat poredi pet tehnika promptovanja kroz primere iz Java programiranja. Za svaku tehniku prikazan je početni prompt i njegova unapređena verzija, kao i odgovori koje je generisao ChatGPT. U repozitorijumu se nalaze dokumenti sa promptovima i odgovorima, primeri koda nastali tokom rada, slike rezultata i JUnit testovi.

Cilj nije da se dokaže da jedan prompt uvek daje savršen rezultat, već da se pokaže kako jasniji kontekst, precizniji zahtevi, primeri i strukturisano vođenje razgovora mogu da utiču na relevantnost i upotrebljivost AI odgovora.

## 2. Problem i motivacija

Generativni AI alati mogu da pomognu u pisanju, testiranju, refaktorisanju i razumevanju programskog koda. Međutim, kvalitet odgovora zavisi i od informacija koje korisnik pruži. Neodređen zahtev može dovesti do odgovora koji rešava drugačiji problem, koristi neodgovarajući programski jezik, zanemaruje granične slučajeve ili ne poštuje očekivanu strukturu projekta.

Problem koji ovaj projekat obrađuje jeste **kako formulisati prompt tako da AI dobije dovoljno informacija da pruži odgovor koji odgovara konkretnom programerskom zadatku**. Posebno se razmatra razlika između kratkog/nepotpunog prompta i prompta koji koristi odgovarajuću tehniku.

Ova tema je značajna jer programer ne treba samo da dobije kod, već i da razume šta je AI generisao, proveri ispravnost rešenja i preuzme odgovornost za kod koji koristi.

## 3. Tehnike promptovanja i primeri

Projekat sadrži pet primera. Za svaki primer u odgovarajućim direktorijumima `pre_poboljsanja` i `posle_poboljsanja` nalaze se dokumenti sa promptom i odgovorom, a u slučajevima gde je primenljivo i izvorni kod i slike.

### 3.1. Prompt 1 – Promptovanje zasnovano na ograničenjima (Constraint-based Prompting)

**Zadatak:** napraviti Java funkcionalnost koja pretražuje proizvode iz više prodavnica prema nazivu i vraća pronađene proizvode sortirane po rastućoj ceni.

- **Pre poboljšanja:** zahtev je opisan neodređeno – „Napiši mi kod koji mi da najbolji proizvod iz nekoliko prodavnica.“ Odgovor je otišao u drugom smeru: generisan je Python primer koji poredi cenu, ocene i kvalitet.
- **Posle poboljšanja:** precizirano je da rešenje treba da bude u Javi, da pretražuje proizvode po nazivu, sortira rezultate po rastućoj ceni i obrađuje neispravan ili prazan unos, kao i ograničenja dužine pretrage.

**Šta se demonstrira:** ograničenja sužavaju prostor mogućih tumačenja i daju modelu kriterijume za implementaciju i validaciju.

U projektu se nalaze model `Product`, `Store`, `ProductRepository`, `ProductService`, `ProductValidator`, konzolni interfejs `ProductConsole` i početna klasa `Main`. Testovi za servis i validator nalaze se u `src/test/java/org/example/prompt1`.

### 3.2. Prompt 2 – Promptovanje zasnovano na ulozi (Role Prompting)

**Zadatak:** napraviti testove za tri algoritma sortiranja u Java projektu koji koristi JUnit Jupiter.

- **Pre poboljšanja:** modelu je rečeno da zamisli da je iskusan Java programer, dok je korisnik početnik, i da napravi metode za testiranje algoritama.
- **Posle poboljšanja:** uloga je konkretnije definisana kao senior Java programer sa iskustvom u podučavanju početnika. Dodatno su navedeni IntelliJ IDEA Ultimate, Java, JUnit Jupiter i očekivanje da se prođu različiti slučajevi testiranja.

**Šta se demonstrira:** definisanje uloge i očekivanog načina komunikacije može da usmeri stil, nivo detalja i perspektivu odgovora.

U direktorijumu `posle_poboljsanja` nalaze se implementacije `BubbleSort`, `InsertionSort` i `SelectionSort`. Testovi su u `src/test/java/org/example/prompt2/SortingAlgorithmsTest.java`.

### 3.3. Prompt 3 – Planiranje pre generisanja koda (Plan-first Prompting)

**Zadatak:** analizirati i refaktorisati program koji iz tekstualnog fajla obrađuje reči i pronalazi palindrome.

- **Pre poboljšanja:** od modela se traži plan refaktorisanja i naglašava se da kod ne treba generisati pre odobrenja plana.
- **Posle poboljšanja:** zahtev dodatno navodi šta analiza treba da obuhvati (moguće greške, dupliran i nepotreban kod, nazive, arhitekturu i principe pisanja koda), kao i potrebu za testovima normalnih, graničnih i neispravnih slučajeva. Plan se prikazuje pre implementacije.

**Šta se demonstrira:** razdvajanje analize i planiranja od implementacije omogućava korisniku da prvo pregleda predložene izmene, a zatim odluči da li da se one sprovedu.

Repozitorijum sadrži početnu i refaktorisanu verziju. Refaktorisana verzija je organizovana u komponente `reader`, `processor`, `checker`, `manager`, `model` i `service`. Testovi za obe verzije nalaze se u odgovarajućim paketima unutar `src/test/java/org/example/prompt3`.

### 3.4. Prompt 4 – Promptovanje pomoću primera (Few-Shot Prompting)

**Zadatak:** napraviti Java funkcionalnost koja čita podatke o studentima iz tekstualnog fajla i pretvara ih u objekte klase `Student`.

- **Pre poboljšanja:** opisana je osnovna struktura ulaznog zapisa – atributi su razdvojeni znakom `;`, a položeni predmeti nalaze se u uglastim zagradama.
- **Posle poboljšanja:** prompt sadrži više primera ulaznih podataka i očekivanih izlaza. Dodata su i pravila validacije, na primer ograničenje starosti i opsega ocena, kao i primeri neispravnih zapisa.

**Šta se demonstrira:** primeri ulaza i izlaza modelu daju konkretnu predstavu o formatu podataka i očekivanom ponašanju, uključujući slučajeve koji nisu dovoljno jasni samo kroz tekstualni opis.

U repozitorijumu se nalaze početna i unapređena implementacija konvertora, modeli `Student`, ulazni tekstualni podaci i odgovarajući dokumenti sa promptovima i odgovorima.

### 3.5. Prompt 5 – Iterativno promptovanje (Iterative Prompting)

**Zadatak:** razumeti deo programskog koda, odnosno konfiguraciju Maven projekta.

- **Pre poboljšanja:** postavljeno je opšte pitanje „Šta ovo radi?“ uz veći isečak Java koda.
- **Posle poboljšanja:** traži se objašnjenje konkretnih biblioteka i delova `pom.xml` fajla. Predviđeni postupak je da korisnik nakon početnog objašnjenja postavlja dodatna, sve preciznija pitanja dok ne razume deo koji mu je nejasan.

**Šta se demonstrira:** iterativno promptovanje nije nužno jedan unapred definisan prompt. Ono predstavlja niz povezanih upita u kojima se početni odgovor koristi kao osnova za dalje razjašnjavanje.

Za ovaj primer u repozitorijumu su sačuvani dokumenti sa početnim i unapređenim promptom i odgovorima. Primer je usmeren na objašnjenje koda; nije zaseban izvršivi Java modul.

## 4. Metodologija rada i poređenje

Za svaku tehniku korišćen je sledeći postupak:

1. Definisan je programerski zadatak koji predstavlja kontekst primera.
2. Napravljen je početni prompt koji tehniku primenjuje nedovoljno ili neprecizno.
3. Sačuvan je odgovor koji je AI generisao na osnovu početnog prompta.
4. Napravljen je unapređeni prompt koji jasnije primenjuje izabranu tehniku.
5. Sačuvan je odgovor na unapređeni prompt.
6. Kada je generisan kod, on je organizovan u odgovarajuće direktorijume, a za pojedine primere dodati su JUnit testovi.

Da bi poređenje bilo što smislenije, za svaki novi primer treba započeti novi ChatGPT razgovor. Time se smanjuje mogućnost da sadržaj prethodnog razgovora utiče na sledeći odgovor. Ipak, novi razgovor ne garantuje identičan rezultat: odgovori generativnih modela mogu da variraju.

Pri analizi odgovora korisno je posmatrati:
- da li je model razumeo traženi problem;
- da li je ispoštovao programski jezik i zadatu strukturu;
- da li je obradio navedena ograničenja i granične slučajeve;
- da li je odgovor dovoljno jasan da korisnik može da proveri i razume rešenje;
- da li generisani kod prolazi odgovarajuće testove.

**Napomena:** rezultati u dokumentima predstavljaju konkretne zabeležene odgovore iz rada na projektu. Oni nisu dokaz da će isti prompt u svakom budućem pokušaju proizvesti identičan odgovor.

## 5. Struktura repozitorijuma

```text
NSI_Tutorijal/
├── pom.xml
├── README.md
├── NSI_Tutorijal_prezentacija.pptx
└── src/
    ├── main/
    │   └── java/org/example/
    │       ├── prompt1/
    │       │   ├── pre_poboljsanja/
    │       │   └── posle_poboljsanja/
    │       ├── prompt2/
    │       │   ├── pre_poboljsanja/
    │       │   └── posle_poboljsanja/
    │       ├── prompt3/
    │       │   ├── pre_poboljsanja/
    │       │   └── posle_poboljsanja/
    │       ├── prompt4/
    │       │   ├── pre_poboljsanja/
    │       │   └── posle_poboljsanja/
    │       └── prompt5/
    │           ├── pre_poboljsanja/
    │           └── posle_poboljsanja/
    └── test/
        └── java/org/example/
            ├── prompt1/
            ├── prompt2/
            └── prompt3/
```

Svaki `prompt[N]` direktorijum predstavlja jedan eksperiment. U okviru njega:
- `pre_poboljsanja` sadrži početni prompt, odgovor i, gde je primenljivo, početni kod;
- `posle_poboljsanja` sadrži unapređeni prompt, odgovor i, gde je primenljivo, unapređeni kod.

Dokumenti `.docx` čuvaju tekst promptova i odgovora. Slike prikazuju zabeležene rezultate ili prateće prikaze. Tekstualni fajlovi predstavljaju ulazne podatke za pojedine primere.

## 6. Tehnologije i alati

| Tehnologija / alat | Namena |
|---|---|
| Java 21 | Implementacija programskih primera |
| Apache Maven | Upravljanje projektom, zavisnostima i pokretanje testova |
| JUnit Jupiter 5.11.4 | Pisanje i izvršavanje automatizovanih testova |
| IntelliJ IDEA | Razvojno okruženje korišćeno u radu na Java primerima |
| ChatGPT | Generisanje, unapređivanje i objašnjavanje programskog koda kroz promptove |
| Python | Pomoćni primer u početnom odgovoru za Prompt 1; nije glavni jezik projekta |

Projekat je Maven projekat. Verzija Java jezika podešena je u `pom.xml` kroz `maven.compiler.source` i `maven.compiler.target` na 21. Za testiranje se koristi JUnit Jupiter verzije 5.11.4, a Maven Surefire Plugin verzije 3.5.2.

## 7. Preduslovi i troškovi

### 7.1. Preduslovi

Za pregled i pokretanje Java primera potrebno je:
- JDK 21;
- Apache Maven (ili Maven Wrapper, ukoliko se naknadno doda u repozitorijum);
- IntelliJ IDEA ili drugo Java razvojno okruženje;
- Git za kloniranje repozitorijuma.

Za ponavljanje eksperimenata sa AI promptovima potrebno je:
- nalog za ChatGPT;
- pristup ChatGPT-u putem veb-pregledača;
- internet konekcija.

### 7.2. Nalozi, pretplate i hardver

- **ChatGPT:** u okviru projekta korišćen je ChatGPT preko veb-pregledača. Postojeća dokumentacija navodi besplatnu verziju; nije potrebno kupovati pretplatu da bi se razumeo i pokrenuo Java deo projekta.
- **GitHub:** potreban je samo za preuzimanje repozitorijuma; javni repozitorijum može da se klonira bez plaćene pretplate.
- **Hardver:** dovoljan je standardni računar koji može da pokrene JDK 21, Maven i razvojno okruženje. Nije potreban namenski GPU niti lokalno pokretanje AI modela.

### 7.3. Procena troškova i datum provere

| Stavka | Procena |
|---|---:|
| Java JDK 21 | 0 € |
| Apache Maven | 0 € |
| JUnit Jupiter | 0 € |
| Git i javni GitHub repozitorijum | 0 € |
| ChatGPT Free | 0 € za korišćenje besplatnog plana, uz njegova ograničenja |
| IntelliJ IDEA | Može se koristiti besplatna Community verzija; pojedine funkcije Ultimate verzije zahtevaju licencu |
| Dodatni hardver | 0 € ako korisnik već poseduje odgovarajući računar |

**Datum provere uslova i procene:** 14.12.2026.

Procena ne uključuje cenu postojećeg računara, električne energije, internet paketa niti eventualnu plaćenu pretplatu na AI alat ili komercijalnu licencu razvojnog okruženja. Cene i uslovi komercijalnih proizvoda mogu se promeniti; proveriti aktuelne uslove na zvaničnim stranicama pre kupovine.

## 8. Instalacija i pokretanje

### 8.1. Preuzimanje projekta

```bash
git clone https://github.com/1Madd1/NSI_Tutorijal.git
cd NSI_Tutorijal
```

### 8.2. Provera instaliranih alata

```bash
java -version
javac -version
```

Potrebno je da Java bude verzije 21 ili kompatibilna instalacija JDK-a koja omogućava kompajliranje za Java 21.

### 8.3. Otvaranje u IntelliJ IDEA

1. Pokrenuti IntelliJ IDEA.
2. Izabrati **Open** i odabrati direktorijum `NSI_Tutorijal`.
3. Sačekati da IntelliJ prepozna `pom.xml` i učita Maven projekat.
4. Proveriti da je Project SDK podešen na JDK 21.
5. Sačekati da se Maven zavisnosti preuzmu.

### 8.4. Izgradnja projekta

Izgradnja projekta može se izvrši na side menu za maven i kliknite prvo na clean (sačekajte da to izvrši) pa compile:

![Clean i compile projekta](../slike_za_dokumentaciju/Slika1_za_dokumentaciju.png)

Prva komanda briše prethodne rezultate izgradnje, a druga kompajlira izvorni kod.

### 8.5. Pokretanje testova

Isto kao u prethodnoj slici možete da otvorite side menu i kliknite na test:

![Test projekta](../slike_za_dokumentaciju/Slika1_za_dokumentaciju.png)

Ova opcija pokreće sve testove u projektu. Ako želite da vidite malo detaljnije rezultate tetsova u konzoli, kliknite desni klik na folder java iz foldera test
i kliknite 'Run Tests in 'java''.

### 8.6. Pokretanje pojedinačnih primera

Primeri nisu objedinjeni u jednu aplikaciju sa zajedničkom ulaznom tačkom. Svaki primer ima svoju klasu za pokretanje ili zasebne klase koje se pozivaju iz odgovarajućeg primera.

U IntelliJ IDEA:
1. Otvoriti željeni `Main.java` ili odgovarajuću klasu sa `main` metodom.
2. Izabrati **Run** pored `main` metode.
3. Ako primer čita tekstualni fajl, proveriti da je putanja do fajla ispravna u odnosu na radni direktorijum (Working directory).

Primeri koji se mogu pokretati uključuju:
- Prompt 1: `org.example.prompt1.posle_poboljsanja.Main`
- Prompt 3: `org.example.prompt3.posle_poboljsanja.PalindromeMain2`
- Prompt 4: `org.example.prompt4.posle_poboljsanja.TextToClassConverterMain2`

Prompt 2 sadrži implementacije algoritama sortiranja koje se proveravaju kroz JUnit testove. Prompt 5 je primer iterativnog objašnjavanja koda, a ne samostalna aplikacija.

## 9. Testiranje i reprodukcija eksperimenata

### 9.1. Automatizovani testovi

U projektu su prisutni testovi za:
- **Prompt 1:** `ProductServiceTest` i `ProductValidatorTest`;
- **Prompt 2:** `SortingAlgorithmsTest`;
- **Prompt 3:** testovi za početnu i refaktorisanu verziju komponenti za obradu teksta i palindroma.

Testovi proveravaju ponašanje implementacija na različitim ulazima, uključujući prazne i neispravne ulaze, ponovljene vrednosti i druge granične slučajeve obuhvaćene test klasama.

### 9.2. Ponavljanje prompt eksperimenata

Da bi se ponovio eksperiment:

1. Otvoriti dokument odgovarajućeg primera, npr. `prompt1/pre_poboljsanja/ChatGPT_prompt1_pre_poboljsanja.docx`.
2. Kopirati početni prompt u novi ChatGPT razgovor.
3. Sačuvati generisani odgovor.
4. Otvoriti novi, odvojeni razgovor.
5. Kopirati unapređeni prompt iz `posle_poboljsanja` dokumenta.
6. Sačuvati odgovor i uporediti ga sa prethodnim.
7. Ako odgovor sadrži kod, pregledati ga, razumeti i proveriti kroz odgovarajuće testove pre korišćenja.

Koristiti odvojene razgovore (otvoriti novi window u incognito mode) za početni i unapređeni prompt kako prethodni kontekst ne bi uticao na poređenje. Za Prompt 5, čija je suština iterativno postavljanje pitanja, dodatna pitanja se postavljaju u istom razgovoru jer je kontinuitet konteksta deo same tehnike.

## 10. Ograničenja

Projekat ima sledeća ograničenja:

1. **Varijabilnost AI odgovora:** isti prompt ne mora svaki put da proizvede identičan odgovor. Rezultati zavise od modela, njegovih verzija, podešavanja i konteksta razgovora.
2. **Ograničena uporedivost:** pet primera obrađuju različite programerske zadatke. Zbog toga se ne može izvesti univerzalna numerička ocena koja dokazuje da je jedna tehnika uvek bolja od druge.
3. **Zavisnost od kvaliteta zadatka:** unapređeni prompt može da pruži bolje smernice, ali ne garantuje potpuno ispravan kod.
4. **Moguće greške i halucinacije:** AI može da generiše nepostojeće biblioteke, pogrešna objašnjenja ili kod koji ne radi. Svaki rezultat mora da se proveri.
5. **Ograničen broj primera:** projekat obuhvata pet demonstracionih primera, što nije dovoljno za generalizaciju zaključaka na sve programske jezike, modele i vrste zadataka.
6. **Zavisnost od spoljne usluge:** ponavljanje prompt eksperimenata zahteva pristup ChatGPT-u i internet konekciju. Promene dostupnih modela i besplatnih ograničenja mogu uticati na reprodukciju.
7. **Nije sve automatizovano:** poređenje kvaliteta odgovora i provera da li je AI ispravno razumeo zahtev zahtevaju ljudsku procenu. JUnit testovi proveravaju samo implementirane programske slučajeve.
8. **Različit obim implementacije:** Prompt 5 dokumentuje postupak objašnjavanja koda i nema zaseban izvršivi Java primer. Automatizovani testovi su organizovani za prve tri oblasti, dok se Prompt 4 proverava kroz pripadajući primer i njegovu implementaciju.

## 11. Upotreba AI-ja

AI je korišćen kao predmet demonstracije i kao pomoćni alat tokom izrade programskih primera i dokumentacije.

### 11.1. Korišćeni AI alat

**ChatGPT (OpenAI)** korišćen je za:
- generisanje početnih i unapređenih odgovora na definisane promptove;
- predlaganje Java implementacija funkcionalnosti;
- predlaganje testova i obradu graničnih slučajeva;
- analizu i refaktorisanje postojećeg koda;
- objašnjavanje programskog koda i Maven konfiguracije.

### 11.2. Način korišćenja

Za svaki od pet primera pripremljeni su promptovi pre i posle primene odgovarajuće tehnike. Odgovori modela sačuvani su u `.docx` dokumentima u repozitorijumu. Generisani kod je organizovan u odgovarajuće Java pakete, a za pojedine primere napisani su JUnit testovi.

### 11.3. Odgovornost i provera AI generisanog sadržaja

AI generisani kod i objašnjenja ne treba prihvatati bez provere. Autor projekta je odgovoran za razumevanje predatog materijala, proveru ponašanja koda i objašnjenje korišćenih tehnika.

Prilikom reprodukcije eksperimenata potrebno je:
- pročitati i razumeti generisani kod;
- proveriti da li kod odgovara zahtevima prompta;
- pokrenuti dostupne testove;
- dodatno proveriti slučajeve koji nisu pokriveni testovima;
- biti svestan da AI odgovor može sadržati greške ili netačne tvrdnje.

AI je korišćen kao pomoćno sredstvo, a ne kao zamena za razumevanje programerskih koncepata i samostalnu proveru rezultata.

## 12. Zaključak

Projekat prikazuje pet tehnika promptovanja kroz konkretne zadatke iz Java programiranja: definisanje ograničenja, zadavanje uloge, planiranje pre implementacije, korišćenje primera i iterativno preciziranje.

Kroz poređenje početnih i unapređenih promptova može se uočiti da kvalitetnije definisanje zahteva pomaže da AI odgovor bude usmereniji ka stvarnom problemu. Ipak, nijedna tehnika ne garantuje tačnost. Programer mora da proveri rezultat, razume generisani kod i odluči da li je rešenje zaista odgovarajuće.

## 13. Literatura i korisni izvori

- [OpenAI – ChatGPT](https://chatgpt.com/)
- [OpenAI – Prompt engineering](https://platform.openai.com/docs/guides/prompt-engineering)
- [Oracle – Java Documentation](https://docs.oracle.com/en/java/)
- [Apache Maven – Getting Started](https://maven.apache.org/guides/getting-started/)
- [JUnit 5 User Guide](https://junit.org/junit5/docs/current/user-guide/)
- [GitHub – NSI_Tutorijal](https://github.com/1Madd1/NSI_Tutorijal)

---

**Autor:** Djordje Krstic  
**Projekat:** NSI_Tutorijal  
