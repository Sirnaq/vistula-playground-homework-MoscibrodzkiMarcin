Feature: Login
  Scenario: Admin user successful Login
    Given I open login page
    When I enter login "administrator@testarena.pl"
    And I enter password "sumXQQ72$L"
    And I click login button
    Then I am logged in
    And  I wait 5 seconds
   Scenario: Admin user unsuccessful login without credentials
     Given I open login page
     And I click login button
     And  I wait 3 seconds
     Then I am not logged in