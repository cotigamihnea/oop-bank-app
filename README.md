## Proiect Java 

Acest proiect Java conține mai multe clase și funcționalități pentru gestionarea unei bănci.

## Descrierea Claselor și Funcționalităților

### `Account.java`

Această clasă reprezintă un cont bancar și conține informații despre IBAN, 
sold, monedă, tip de cont, rată a dobânzii, carduri asociate și tranzacții.

### `Alias.java`

Această clasă reprezintă un alias pentru un cont bancar și conține informații despre
IBAN-ul contului asociat și numele aliasului.

### `Bank.java`

Această clasă conține metode pentru gestionarea operațiunilor bancare, 
inclusiv procesarea comenzilor de la utilizatori și generarea de rapoarte,
cu ajutorul comenzilor.

### `commands`

Acest pachet conține clasele pentru gestionarea comenzilor utilizatorilor. 
Fiecare clasă conține metode pentru procesarea comenzilor specifice, 
folosind metode de tip `execute`.

- `AddCardCommand`: Adaugă un card nou pentru un utilizator.
- `AddFundsCommand`: Adaugă fonduri într-un cont bancar.
- `DeleteAccount`: Șterge un cont bancar.
- `DeleteCard`: Șterge un card bancar.
- `PayOnline`: Procesează o plată online.
- `SendMoney`: Trimite bani de la un cont la altul.
- `AddAlias`: Adaugă un alias pentru un cont bancar.
- `CheckCardStatus`: Verifică statusul unui card bancar.
- `SetMinimumBalance`: Setează un sold minim pentru un cont bancar.
- `SplitPayment`: Împarte o plată între mai multe conturi.
- `PrintReport`: Generează un raport pentru un cont bancar.
- `PrintSpendingReport`: Generează un raport de cheltuieli pentru un cont bancar.
- `PrintTransactions`: Generează un raport cu tranzacțiile pentru un cont bancar.
- `PrintUsers`: Generează un raport cu utilizatorii băncii.'
- `ChangeInterestRate`: Schimbă rata dobânzii pentru un cont bancar.
- `AddInterest`: Adaugă dobândă într-un cont bancar.
- `Receiver`: Implementarea fiecărei comenzi.
- `AcceptSplitPayment`: Acceptă o plată împărțită.
- `DeclineSplitPayment`: Refuză o plată împărțită.
- `AddNewBusinessAssociate`: Adaugă un nou asociat.
- `BusinessReport`: Generează un raport pentru un business.
- `UpgradePlan`: Upgradează planul unui cont.
- `WithdrawSavings`: Retrage bani dintr-un cont de economii.
- `SetMinimumBalance`: Setează un sold minim pentru un cont bancar.
### `Card.java`

Această clasă reprezintă un card bancar și conține informații despre numărul cardului,

### `Commerciants.java`

Această clasă reprezintă un comerciant și conține informații despre numele, adresa,
conturile asociate și tranzacțiile efectuate.

### `ExchangeRate.java`

Această clasă reprezintă o rată de schimb valutar și conține informații despre
valutele implicate, rata de schimb și data actualizării.

### `Invoker.java`

Această clasă reprezintă un invoker pentru comenzile utilizatorilor și conține
metode pentru adăugarea, executarea și ștergerea comenzilor.

### `Transactions.java`

Această clasă reprezintă o tranzacție bancară și conține informații despre IBAN-ul
contului sursă, IBAN-ul contului destinație, suma tranzacționată și data tranzacției.

### `Users.java`

Această clasă reprezintă un utilizator al băncii și conține informații despre nume,
prenume, adresa, numărul de telefon, adresa de email, conturile asociate și cardurile
asociate.

### `Business.java`

Această clasă reprezintă un cont de business și
conține informații despre IBAN, sold, monedă, tip de cont, rată a dobânzii, 
carduri asociate și tranzacții.

### `SplitPaymentDetails.java`

Această clasă reprezintă detaliile unei plăți împărțite și conține informații despre
IBAN-ul contului sursă, IBAN-urile conturilor destinație, suma tranzacționată și data tranzacției.

### `Worker.java`

Această clasă reprezintă un angajat al businessului și conține informații despre nume,
prenume, adresa, numărul de telefon, adresa de email, conturile asociate și cardurile
asociate.


### Design Patterns

In cadrul proiectului, am folosit peste 4 design patterns, printre care:
- Command
- Singleton
- Factory
- Builder
- ...

Proiect realizat de: 
### Cotigă Andrei Mihnea, 324CD