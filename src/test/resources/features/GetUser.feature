
Feature: Get User API

  As an API tester
  I want to retrieve user information
  So that I can verify the API response

  Scenario: Verify details of an existing user
    Given the ReqRes API is configured
    When I send a GET request for user 2
    Then the response status code should be 200
    And the user's first name should be "Janet"
