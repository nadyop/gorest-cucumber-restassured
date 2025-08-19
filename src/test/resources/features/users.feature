@Regression
Feature: GoRest User API Testing

  @Test1
  Scenario: Create a new employee entry
    Given I have a valid access token
    When I create a new user with name "nadyap", gender "female", email "nadyap@gmail.com", status "active"
    Then the response should return a numeric id

  @Test2
  Scenario: Verify status of first user
    Given I have a valid access token
    When I fetch the list of users
    Then the status of the first user should be either "active" or "inactive"
