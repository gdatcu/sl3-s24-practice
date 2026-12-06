# SL3 – Sesiunea 24: AI Coding Assistant & Refactoring (hapifyMe)

Proiect Maven (Java 21) pentru **Curs 24 – Material auxiliar**: Page Objects **Selenide**
(aceleași pe care le folosim în Sesiunea 25 cu Healenium) și teste API **REST Assured**,
generate cu un asistent AI din comentarii și corectate după **Human Review**.

## Structura

```
sl3-s24-practice/
├── pom.xml
├── ai-raw/                         codul generat de AI, NECORECTAT (vezi ai-raw/README.md)
└── src/test/java/ro/hapifyme/
    ├── pages/
    │   ├── LoginPage.java          1.4 – Page Object din comentariu (CDD)
    │   └── RegisterPage.java       1.8 – soluția activității
    └── tests/
        ├── TestAccount.java        cont de unică folosință: creat prin API, închis la final
        ├── ui/
        │   ├── BaseUiTest.java
        │   ├── LoginUiTest.java
        │   └── RegisterUiTest.java
        └── api/
            ├── HapifyMeFlowTest.java       4.2 – E2E Register → Login → /auth/me
            ├── RegisterTestRefactored.java 2.7 – soluția „Vânătoarea de greșeli”
            └── ProfileTestRefactored.java  3.7 – soluția „test legacy”
```

## Fără credențiale în cod

Testele care au nevoie de un cont își creează unul prin `POST /auth/register` (email unic pe
`example.com`, parolă generată) și îl închid la final cu `POST /users/close-account`.
Nu există secrete de configurat.

## Rulare

```bash
mvn clean test                          # Chrome local, cu fereastră
mvn clean test -Dselenide.headless=true # fără fereastră (ca în CI)
```

## GitHub Actions

- `tests` – testele corectate; trebuie să fie verzi.
- `ai-raw` – rulează codul AI necorectat; pică intenționat (`continue-on-error`) și arată de ce
  „Trust, but Verify” nu e o figură de stil.
