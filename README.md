# Sistem Bancar - Aplicație de gestionare a clienților și conturilor bancare

## Descriere
Această aplicație reprezintă un sistem bancar simplu care permite gestionarea clienților, conturilor bancare, cardurilor de debit și de credit. Utilizatorii pot să se înregistreze, să se autentifice și să efectueze diverse operațiuni bancare, cum ar fi vizualizarea soldului, efectuarea de retrageri, depuneri și plăți cu carduri.

## Funcționalități disponibile
În cadrul aplicației, utilizatorii pot efectua următoarele acțiuni/interogări:

1. **Autentificare** - Permite unui client să se autentifice în sistem folosind CNP-ul și parola.
2. **Înregistrare** - Permite unui utilizator să își creeze un cont nou în sistem cu informațiile personale, cont bancar, card debit și card credit.
3. **Vizualizare cont** - Permite unui client autentificat să vizualizeze detaliile contului său (IBAN, sold).
4. **Retragere** - Permite unui client să retragă o sumă din contul său bancar.
5. **Depunere** - Permite unui client să depună o sumă în contul său bancar.
6. **Plată cu card de debit** - Permite unui client să efectueze o plată folosind cardul de debit asociat contului său.
7. **Plată cu card de credit** - Permite unui client să efectueze o plată folosind cardul de credit asociat contului său.
8. **Afisare clienti** - Permite administratorului pe baza unei parole să afișeze toți clienții.
9. **Deschidere depozit** - Permite unui client autentificat să își deschidă un depozit.
10. **Afisare depozite** - Permite unui client autentificat să își vizualizeze depozitele deschise.

## Tipuri de obiecte
În cadrul aplicației sunt folosite următoarele tipuri de obiecte:

1. **Persoana** - Clasa care conține datele principale ale unui client(nume, cnp, adresă, telefon, mail).
2. **Clienti** - Reprezintă informațiile de conectare ale unui client (parolă), lista de conturi, cât și datele din cadrul clasei Persoana(nume, cnp, adresă, telefon, mail).
3. **ContBancar** - Reprezintă un cont bancar al unui client, cu detalii precum IBAN și soldul curent.
4. **CardDebit** - Reprezintă un card de debit asociat unui cont bancar.
5. **CardCredit** - Reprezintă un card de credit asociat unui cont bancar.
6. **Card** - Clasă abstractă ce stă la baza claselor CardDebit și CardCredit. Conține atribute comune precum numărul cardului și data de expirare.
7. **Depozit** - Reprezintă un produs bancar prin care clientul poate economisi o sumă de bani pentru o perioadă fixă, cu o dobândă anuală specificată. La finalul perioadei, clientul poate obține suma investită plus dobânda acumulată.
8. **SchimbValutar** - Clasă care permite conversia între diferite monede (de exemplu RON, EUR, USD). 


## Bază de date utilizată

- **Tip**: MySQL
- **Versiune**: MySQL Enterprise 9.3.0
- **Workbench**: MySQL Workbench 8.0

## Scripturile SQL pentru crearea tabelelor
    CREATE TABLE clienti (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nume VARCHAR(100) NOT NULL,
    cnp VARCHAR(20) UNIQUE NOT NULL,
    adresa VARCHAR(200),
    telefon VARCHAR(20),
    email VARCHAR(100),
    parola VARCHAR(100)
    );
    
    CREATE TABLE conturi_bancare (
    id INT AUTO_INCREMENT PRIMARY KEY,
    id_client INT NOT NULL,clienti
    iban VARCHAR(30) UNIQUE NOT NULL,
    sold DOUBLE NOT NULL,
    FOREIGN KEY (id_client) REFERENCES clienti(id) ON DELETE CASCADE
    );
    
    CREATE TABLE carduri (
    id INT AUTO_INCREMENT PRIMARY KEY,
    id_client INT NOT NULL,
    tip ENUM('debit', 'credit') NOT NULL,
    numar_card VARCHAR(20) UNIQUE NOT NULL,
    data_expirare VARCHAR(10) NOT NULL,
    limita_credit DOUBLE DEFAULT 0,
    sold_credit DOUBLE DEFAULT 0,
    id_cont INT DEFAULT NULL,
    FOREIGN KEY (id_client) REFERENCES clienti(id) ON DELETE CASCADE,
    FOREIGN KEY (id_cont) REFERENCES conturi_bancare(id) ON DELETE SET NULL
    );
    
    CREATE TABLE depozite (
    id INT AUTO_INCREMENT PRIMARY KEY,
    id_client INT NOT NULL,
    suma DOUBLE NOT NULL,
    dobanda_anuala DOUBLE NOT NULL,
    perioada_luni INT NOT NULL,
    data_crearii DATE NOT NULL,
    FOREIGN KEY (id_client) REFERENCES clienti(id) ON DELETE CASCADE
    );

## Structura meniului
Meniul principal constă în 4 funcționalități principale: autentificare, înregistrare, vizualizarea clienților și administrarea bazei de date. După înregistrare sau autentificare, fiecare client beneficiază de anumite servicii care sunt în total 9.
În cadrul funcționalității de administrare a bazei de date, adminul poate insera manual informatii în baza de date.

! Momentan în baza de date sunt doar 2 clienți, dintre care doar unul are ambele tipuri de carduri și un depozit. Pentru al doilea client(bogdan), se pot popula datele cu ajutorul următorului script SQL:

    INSERT INTO conturi_bancare (id_client, iban, sold)
    VALUES (2, 'RO123456', 1000);
    
    INSERT INTO carduri (id_client, tip, numar_card, data_expirare, limita_credit, sold_credit, id_cont)
    VALUES (2, 'credit', '1234-5678', '12/28', 3000, 200, NULL);
    
    INSERT INTO carduri (id_client, tip, numar_card, data_expirare, limita_credit, sold_credit, id_cont)
    VALUES (2, 'debit', '9876-5432', '11/27', 0, 0, 2);
    
    INSERT INTO depozite (id_client, suma, dobanda_anuala, perioada_luni, data_crearii)
    VALUES (2, 5000, 5, 12, CURDATE());