# Testing Concept
Our testing strategy covers the main editor logic and helper methods. Test cases will be implemented as unit tests where
possible. User interaction will be tested by manual testing. Following classes are not covered by unit testing:

- DTOs: All classes in the Data Transfer Objects Package only contain data. Therefore they will not be tested

For all other classes, the following tests have been defined so far.

## Ui Model
| TestNr.:     | 1                                                                                                    |
|--------------|------------------------------------------------------------------------------------------------------|
| Component:   | UiModel                                                                                              |
| Kind:        | Unit                                                                                                 |
| Description: | Company Search should throw an error when provided with an Illegal Argument.                         |
| Setup:       | <ol><li>Instantiate a new instance of `UiModel`</li><li>Call `getCompanySearch` using null</li></ol> |
| Expected:    | Expect the to throw an `IllegalArgumentException`                                                    |
| Passed:      |                                                                                                      |
| Responsible: |                                                                                                      |
| Notes:       |                                                                                                      |

| TestNr.:     | 2                                                                                                                                                                 |
|--------------|-------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| Component:   | UiModel                                                                                                                                                           |
| Kind:        | Unit                                                                                                                                                              |
| Description: | Company Search should return the same as the mocked return is from the crawler.                                                                                   |
| Setup:       | <ol><li>Mock the return of `CompanyInformationCrawler.getCompanySearch`</li><li>Instantiate a new instance of `UiModel`</li><li>Call `getCompanySearch`</li></ol> |
| Expected:    | Should return the same Object which was used in the mock.                                                                                                         |
| Passed:      |                                                                                                                                                                   |
| Responsible: |                                                                                                                                                                   |
| Notes:       |                                                                                                                                                                   |

| TestNr.:     | 3                                                                                                  |
|--------------|----------------------------------------------------------------------------------------------------|
| Component:   | UiModel                                                                                            |
| Kind:        | Unit                                                                                               |
| Description: | Get Company KPIs should throw an error when provided with an Illegal Argument.                     |
| Setup:       | <ol><li>Instantiate a new instance of `UiModel`</li><li>Call `getCompanyKPIs` using null</li></ol> |
| Expected:    | Expect the to throw an `IllegalArgumentException`                                                  |
| Passed:      |                                                                                                    |
| Responsible: |                                                                                                    |
| Notes:       |                                                                                                    |

| TestNr.:     | 4                                                                                                                                                             |
|--------------|---------------------------------------------------------------------------------------------------------------------------------------------------------------|
| Component:   | UiModel                                                                                                                                                       |
| Kind:        | Unit                                                                                                                                                          |
| Description: | Get Company KPIs should return the same as the mocked return is from the crawler.                                                                             |
| Setup:       | <ol><li>Mock the return of `CompanyInformationCrawler.getCompanyKPIs`</li><li>Instantiate a new instance of `UiModel`</li><li>Call `getCompanyKPIs`</li></ol> |
| Expected:    | Should return the same Object which was used in the mock.                                                                                                     |
| Passed:      |                                                                                                                                                               |
| Responsible: |                                                                                                                                                               |
| Notes:       |                                                                                                                                                               |

| TestNr.:     | 5                                                                                                 |
|--------------|---------------------------------------------------------------------------------------------------|
| Component:   | UiModel                                                                                           |
| Kind:        | Unit                                                                                              |
| Description: | Get Quote Short should throw an error when provided with an Illegal Argument.                     |
| Setup:       | <ol><li>Instantiate a new instance of `UiModel`</li><li>Call `getQuoteShort` using null</li></ol> |
| Expected:    | Expect the to throw an `IllegalArgumentException`                                                 |
| Passed:      |                                                                                                   |
| Responsible: |                                                                                                   |
| Notes:       |                                                                                                   |

| TestNr.:     | 6                                                                                                                                                           |
|--------------|-------------------------------------------------------------------------------------------------------------------------------------------------------------|
| Component:   | UiModel                                                                                                                                                     |
| Kind:        | Unit                                                                                                                                                        |
| Description: | Get Quote Short should return the same as the mocked return is from the crawler.                                                                            |
| Setup:       | <ol><li>Mock the return of `CompanyInformationCrawler.getQuoteShort`</li><li>Instantiate a new instance of `UiModel`</li><li>Call `getQuoteShort`</li></ol> |
| Expected:    | Should return the same Object which was used in the mock.                                                                                                   |
| Passed:      |                                                                                                                                                             |
| Responsible: |                                                                                                                                                             |
| Notes:       |                                                                                                                                                             |

## CompanyInformationCrawler
| TestNr.:     | 7                                                                                                                      |
|--------------|------------------------------------------------------------------------------------------------------------------------|
| Component:   | CompanyInformationCrawler                                                                                              |
| Kind:        | Unit                                                                                                                   |
| Description: | Search Company should throw an error when provided with an Illegal Argument.                                           |
| Setup:       | <ol><li>Instantiate a new instance of `CompanyInformationCrawler`</li><li>Call `getCompanySearch` using null</li></ol> |
| Expected:    | Expect the to throw an `IllegalArgumentException`                                                                      |
| Passed:      |                                                                                                                        |
| Responsible: |                                                                                                                        |
| Notes:       |                                                                                                                        |

| TestNr.:     | 8                                                                                                                    |
|--------------|----------------------------------------------------------------------------------------------------------------------|
| Component:   | CompanyInformationCrawler                                                                                            |
| Kind:        | Unit                                                                                                                 |
| Description: | Get Company KPIs should throw an error when provided with an Illegal Argument.                                       |
| Setup:       | <ol><li>Instantiate a new instance of `CompanyInformationCrawler`</li><li>Call `getCompanyKPIs` using null</li></ol> |
| Expected:    | Expect the to throw an `IllegalArgumentException`                                                                    |
| Passed:      |                                                                                                                      |
| Responsible: |                                                                                                                      |
| Notes:       |                                                                                                                      |

## QuoteDataCrawler
| TestNr.:     | 9                                                                                                                   |
|--------------|---------------------------------------------------------------------------------------------------------------------|
| Component:   | QuoteDataCrawler                                                                                                    |
| Kind:        | Unit                                                                                                                |
| Description: | Search Company should throw an error when provided with an Illegal Argument.                                        |
| Setup:       | <ol><li>Instantiate a new instance of `CompanyInformationCrawler`</li><li>Call `getQuoteShort` using null</li></ol> |
| Expected:    | Expect the to throw an `IllegalArgumentException`                                                                   |
| Passed:      |                                                                                                                     |
| Responsible: |                                                                                                                     |
| Notes:       |                                                                                                                     |

## Strategy
| TestNr.:     | 10                                                                                                                                                         |
|--------------|------------------------------------------------------------------------------------------------------------------------------------------------------------|
| Component:   | Strategy                                                                                                                                                   |
| Kind:        | Unit                                                                                                                                                       |
| Description: | Strategy should recommend buying shares                                                                                                                    |
| Setup:       | <ol><li>Instantiate a new instance of `MainStrategy`</li><li>Instantiate a good set of KPIs</li><li>Call `calculateResult` using the set of KPIs</li></ol> |
| Expected:    | The company should be recommended                                                                                                                          |
| Passed:      |                                                                                                                                                            |
| Responsible: |                                                                                                                                                            |
| Notes:       |                                                                                                                                                            |

| TestNr.:     | 11                                                                                                                                                             |
|--------------|----------------------------------------------------------------------------------------------------------------------------------------------------------------|
| Component:   | Strategy                                                                                                                                                       |
| Kind:        | Unit                                                                                                                                                           |
| Description: | Strategy should not recommend buying shares                                                                                                                    |
| Setup:       | <ol><li>Instantiate a new instance of `MainStrategy`</li><li>Instantiate a negative set of KPIs</li><li>Call `calculateResult` using the set of KPIs</li></ol> |
| Expected:    | The company should not be recommended                                                                                                                          |
| Passed:      |                                                                                                                                                                |
| Responsible: |                                                                                                                                                                |
| Notes:       |                                                                                                                                                                |

## Manual
| TestNr.:     | 12                                                                                                                                                                                                                                                                                                                                                                  |
|--------------|---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| Component:   | -                                                                                                                                                                                                                                                                                                                                                                   |
| Kind:        | Manual                                                                                                                                                                                                                                                                                                                                                              |
| Description: | Test entire application                                                                                                                                                                                                                                                                                                                                             |
| Setup:       | <ol><li>Start application</li><li>Enter symbol of a publicly trated company</li><li>Compare the KPIs against the current KPIs listed online (some slight deviation is expected)</li><li>Check the algorithms recommendation</li><li>Enter a new symbol of another publicly trated company</li><li>Compare the KPIs against the current KPIs listed online</li></ol> |
| Expected:    | Expectations inline. Validate with multiple companies                                                                                                                                                                                                                                                                                                               |
| Passed:      |                                                                                                                                                                                                                                                                                                                                                                     |
| Responsible: |                                                                                                                                                                                                                                                                                                                                                                     |
| Notes:       |  
