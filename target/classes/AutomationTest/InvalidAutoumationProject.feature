Feature: Create automation test with valid, empty, and duplicate cases

  Background: Valid creation
    Given I am on the login page
    When I enter username "ayadiahmed275@gmail.com"
    And I enter password "thaferayadi@123T"
    And I click the login button
    Then I should see "ahmed ayadi"

  @CreateInvalidAutomationTests
  Scenario Outline: Create automation with valid info, empty name, or duplicate
    When i choose the type of our testsorgznization
    And i click on the boutton seconnecter
    Then i will find on the dashboard the word "Bienvenue"

    When i click on the Project
    And i click on button createautomation
    And i write the name "<username>"
    And i create all the information
    Then i need to see the error message "<expectedResult>"

    Examples:
      | username | expectedResult     |
      |          | Nom est requis     |
      | bug      | Un projet portant  |
