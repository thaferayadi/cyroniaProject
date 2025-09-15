@LoginTests
Feature: Login functionality
  This feature tests the login process with valid and invalid credentials for better readability and maintainability.

#Scenario for successful login
@ValidLogin
Scenario Outline: User logs in successfully
  Given I am on the login page
  When I enter username "<username>"
  And I enter password "<password>"
  And I click the login button
  Then I should see "<expectedResult>"

Examples:
    | username                    | password         | expectedResult |
    | ayadiahmed275@gmail.com     | thaferayadi@123T | ahmed ayadi    |

#Scenario for invalid login 
@InvalidLogin
Scenario Outline: User tries to login with invalid credentials
  Given I am on the login page
  When I enter username "<username>"
  And I enter password "<password>"
  And I click the login button
  Then I should see "<expectedResult>"

  Examples:
    | username                    | password         | expectedResult                        |
    |                             | thaferAyadi@123T | L'e-mail est requis                   |
    | ayadiahmed275@gmailcom      |                  | Le mot de passe est requis            |
    |ayadiahmed275@gmail.com      | karimayari       | Identifiants utilisateur invalides.   |
    |ayadiahmed275gmail.com       | karimayari       |Email invalide  |
    