
Feature: This file contains different types of Cucumber BDD style test scenarios

  Scenario: Create new student with student details
    Given the following student details:
      | Field         | Value                                                                 |
      | id            | 1                                                                     |
      | firstName     | Jermaine                                                              |
      | lastName      | Rempel                                                                 |
      | country       | Myanmar                                                               |
      | courses       | Bachelor of Law, Bachelor of Nursing, Associate Degree in Information Systems |
      | admissionDate | Wed Aug 18 08:05:23 PKT 1999                                          |
      | address       | Apt. 982 0193 Adolph Ville, Rodriguezmouth, WY 98774-9393              |
      | city          | Lake Michalechester                                                   |
      | mobile        | 1-317-785-6827 x0384                                                   |
      | description   | Nobis adipisci occaecati quas commodi ratione vel.                    |
      | programme     | Master of Architectural Technology                                    |
      | age           | 28                                                                    |
      | email         | juan.welch@gmail.com                                                  |

    When I make a POST request
    Then I verify response status code as 201
    And I make a GET request to validate created student data
    Then I again verify response status code as 200