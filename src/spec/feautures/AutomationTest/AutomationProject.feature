Feature: Create automation test with valid, empty, and duplicate cases

  Background: Valid creation
    Given I am on the login page
    When I enter username "ayadiahmed275@gmail.com"
    And I enter password "thaferayadi@123T"
    And I click the login button
    Then I should see "ahmed ayadi"

  @CreateAutomationTests
  Scenario: Create automation with valid info
    When i pick the type of our testsorgznization
    And i click to the boutton se connecter to the dashboard
    Then i find in the dashboard the word "Bienvenue"

    When i click to the session Project
    And i click to the button create automation
    And i add all the valid information of that popup
    Then i should see the success message "Projet créé avec succès"

    When i click to the button online to see if the automation test
    Then i should see the expected automationTest "bug"
