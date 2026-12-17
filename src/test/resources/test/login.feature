Feature: Get all students

  As an API user
  I want to retrieve all students
  So that I can verify the students API

  @smoke
  Scenario: Successfully retrieve all students
    Given the Students API is available
    When I send a GET request to retrieve all students
    Then the response status code should be 200
    And the response should contain a list of students
