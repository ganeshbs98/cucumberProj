@reg
Feature: Feature to test Login Functionality
  Background:
    Given User should navigated to the application
    And user clicks on the login link

  Scenario: Check login is successfull using username and password
    And user enters  username as "ganeshbs.dev@gmail.com"
    And user enters  password as "@2Success"
    When User clicks the login button
    Then Login should be successfull and user should be navigated to the home page

#  Scenario:checking the Login with Invalid Credentails
#    Given User should navigated to the application
#    And user clicks on the login link
#    And user enters  username as "ganeshbs@gmail.com"
#    And user enters  password as "@WrongPassword"
#    When User clicks the login button
#    But Login should not be successfull and error message should be displayed