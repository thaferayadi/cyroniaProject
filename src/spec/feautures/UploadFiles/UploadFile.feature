Feature: upload all the type of files

  Background: Valid creation
    Given I am on the login page
    When I enter username "ayadiahmed275@gmail.com"
    And I enter password "thaferayadi@123T"
    And I click the login button
    Then I should see "ahmed ayadi"
    When i choose the type of our testsorgznization
    And i click on the boutton seconnecter
    Then i will find on the dashboard the word "Bienvenue"
    @UploadPicture
    Scenario: we need to upload all the types of files
    When i click to the session files
    And i click to the boutton ajouter nouveau
    And i click to upload files
    And i click to my device
    And i choose the files 
    Then i should see the uploaded file "tiger.jpg"
    