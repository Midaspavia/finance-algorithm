# Finance Algorithm

A Java desktop app (JavaFX) that looks up a listed company, pulls its financial data from the Financial Modeling Prep API and calculates a recommendation based on several key figures. The rating strategies are modular.

## About this repository

Team project at ZHAW (module PM2, 2024). This is a cleaned-up copy for my portfolio: the API key was removed, and the commit history of the original repository is not included.

### My contribution (Midas Pavia Dominguez)

- Initial code structure of the application
- Data records for quotes and company figures, and the recommendation class
- Parts of the UI model and presenter

## Run

Requires Java 21 and a Financial Modeling Prep API key.

```bash
export FMP_API_KEY=your_key
./gradlew run
```

Enter a company name (e.g. Unilever) or a ticker symbol (e.g. AAPL).

**Note:** the app uses the `/api/v3` endpoints of Financial Modeling Prep from 2024. These are now legacy endpoints, so a newly created API key may not work without moving to the `/stable` API.

## Documentation

- [Class diagram](docs/ClassDiagramm.md)
- [Main strategy](docs/MainStrategy.md)
- [Test concept](docs/TestConcept.md)
