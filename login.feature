Feature: LoginActon

  Scenario: Successful login Functionality
    Given User is on Home Page
    When User Navigate to LogIn Page
    And User enters username and password
    Then Message displayed Login Successfully
