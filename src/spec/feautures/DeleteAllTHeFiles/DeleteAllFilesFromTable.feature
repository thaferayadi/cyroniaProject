Feature: Delete all the type of files
  I want to delete all the files that i want

  Background: Delete files
    Given I am on the login page
    When I enter username "ayadiahmed275@gmail.com"
    And I enter password "thaferayadi@123T"
    And I click the login button
    Then I should see "ahmed ayadi"
    When i choose the type of our testsorgznization
    And i click on the boutton seconnecter
    Then i will find on the dashboard the word "Bienvenue"
    When i click to the session files

  @DeletePicture
  Scenario: Delete one picture
    When i click on the bouton Basket
    And i click to delete what i want of picture
    And i click on the boutton delete
    Then i find a toast of succes "deleted successfully"

 # @DeleteAllPictures
 # Scenario: Delete all pictures
   # When i click on the bouton Basket
    #And i select all the pictures
    #And i click on the boutton delete
    #Then i find a toast of succes "deleted successfully"
