Feature: Create User API

Scenario: Create a new user successfully 
 Given the ReqRes API is configured
 When I create a user with name "Pranjal" and job "QA Engineer"
 Then the response status code should be 201
 And the created user's name should be "Pranjal"