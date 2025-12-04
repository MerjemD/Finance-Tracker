Ovo je jednostavna desktop aplikacija napravljena u Javi (Swing) sa MongoDB bazom podataka.
Cilj projekta je omogućiti korisniku da unosi, pregleda i organizuje svoje finansijske
transakcije, te da automatski vidi ukupne prihode, rashode i stanje.

## Šta aplikacija radi

- Unos prihoda i rashoda  
- Čuvanje unesenih podataka u MongoDB bazu  
- Prikaz svih transakcija u tabeli  
- Automatski izračun ukupnog prihoda, rashoda i trenutnog balansa  
- Mogućnost biranja kategorije transakcije  
- Validacija unosa (npr. iznos mora biti broj, opis ne može biti prazan)  
- Export podataka u fajl

---

## Korištenje aplikacije

1. Pokrenuti `Main.java` i otvori se GUI prozor.
2. Unijeti iznos, opis, tip transakcije i kategoriju.
3. Kliknuti **Dodavanje** i transakcija se sprema u bazu.
4. Sve unesene transakcije se prikazuju u tabeli.
5. Ukupni iznosi automatski se ažuriraju.
6. Pomoću dugmeta **Export** moguće je sačuvati podatke u fajlu na željenu lokaciju.

---

## Struktura projekta (ukratko)

- `Main.java` – pokreće aplikaciju  
- `FinanceTrackerForm.java` – GUI i logika aplikacije  
- `Transaction.java` – model jedne transakcije  
- `TransactionManager.java` – rad sa bazom   
- `MongoDBConnection.java` – konekcija na MongoDB

---

## Kako funkcionišu transakcije

Svaka transakcija sadrži:
- tip (prihod ili rashod)
- iznos
- opis
- kategoriju
- automatski generisan ID iz MongoDB baze

Kada se doda nova transakcija, ona se odmah:
- sprema u bazu
- prikazuje u tabeli
- uključuje u ukupne izračune

---

## Export funkcija

Export čuva:
- ukupan prihod
- ukupan rashod
- balans
- listu transakcija  
na lokaciji koju korisnik odabere preko File Choosera