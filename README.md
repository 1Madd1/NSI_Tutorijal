# NSI_Tutorijal

## Opis projekta

Ovaj projekat služi za demonstraciju primene AI tehnika promptovanja u programiranju, kao i za prikaz razlika između
različitih tehnika promptovanja i razlika između njihove loše i dobre primene.

U okviru projekta koristićemo 5 glavnih tehnika AI promptovanja:

1. Promptovanje zasnovano na ograničenjima (Constraint-based Prompting)
2. Promptovanje zasnovano na ulozi (Role Prompting)
3. Promptovanje pomoću primera (Few-Shot Prompting)
4. Promptovanje sa prethodnim planiranjem (Plan-first Prompting)
5. Iterativno promptovanje (Iterative Prompting)

Za svaku od navedenih tehnika biće kreiran po jedan par promptova. Prvi primer će predstavljati loše promptovanje
(promptovi bez dovoljno konteksta, sa nejasnim ciljem, bez precizno definisanih ograničenja, dvosmisleni i slično),
dok će drugi primer predstavljati dobro promptovanje (pružanje konteksta, jasno definisanje cilja, ograničenja, graničnih slučajeva,
konkretnog programskog jezika i slično).

Nakon kreiranja svih promptova, dobijeni odgovori će biti zabeleženi i testirani kako bi se prikazale razlike i/ili sličnosti u rezultatima.

> [!IMPORTANT]
> Svaki put kada započinjemo testiranje novog primera promptovanja, potrebno je otvoriti novi razgovor sa ChatGPT-om
> kako ne bi došlo do uticaja prethodnih razgovora i njihovog konteksta na dobijene rezultate.

## Tehnologije

- Java
- Maven
- Python
- Veštačka inteligencija (AI)

## Preduslovi

- JDK 21 (ili verzija Jave koju koristi projekat)
- Maven
- Python
- ChatGPT (besplatna verzija, putem veb-pregledača)

## Instalacija

1. Klonirati repozitorijum:

   ```bash
   git clone https://github.com/1Madd1/NSI_Tutorijal.git
   ```

2. Otvoriti projekat u IntelliJ IDEA razvojnom okruženju.

3. Izgraditi projekat pomoću Maven-a.

## Korišćenje

- Što se tiče pokretanje ove aplikacije, potrebno je da otvorite novi prozor na web pregledaču u incognito mode (radi da ne pamti prethodne razgovore),
izaberite prompt koji želite da počnete od (npr. prompt 2), odradite prvo loše promptovanje (ako ne znate kako, ispratite dokumentaciju za navedeni prompt),
onda dobro promptovanje gde se pravilno koristi navedena tehnika.

- Kada završite oba načina promptovanja, morate opet da otvorite novi prozor u incognito mode za druge tehnike promptovanja.

> [!IMPORTANT]
> Nije garantovano da će te dobiti isti rezultat promptova kod ChatGPT-a kao u dokumentaciji pošto rezultat promptova varira od osobe do osobe,
> a i sam ChatGPT ima mogućnost da halucinira neki put.
> TopCited Does ChatGPT Give the Same Answer Every Time: How Often Do ChatGPT Answers Change? Are ChatGPT Citations Consistent?
> https://topcited.ai/blog/chatgpt-same-answer-every-time-primer (link ka TopCited blogu o razlici rezultata istih promptova)