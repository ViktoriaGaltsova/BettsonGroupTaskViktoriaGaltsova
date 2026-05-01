Feature: Api in Petstore

@regression
Scenario: Add a new pet to the store
Given I have a pet payload with:
| id   | name | status    |
| 5566 | Rex  | available |
When I send a POST request to "/pet"
Then the response should have code 200
  And the response body should contain:
| id   | name | status    |
| 5566 | Rex  | available |

  @regression
  Scenario: Add a pet with invalid id
    Given I have a pet payload with:
      | id   | name  | status  |
      | abc  | Ruby  | available |
    When I send a POST request to "/pet"
    Then the response should have code 400

  @regression
  Scenario: Add a pet with missing name
    Given I have a pet payload with:
      | id   | name | status    |
      | 5567 |      | available |
    When I send a POST request to "/pet"
      # Known issue: Petstore API does not validate required fields
      # Expected 400 but API returns 200 - API bug
    Then the response should have code 400

  @regression
  Scenario: Update an existing pet
    Given a pet with id 5566 exists in the store
    When I update the pet with:
      | id   | name | status    |
      | 5566 | Ruby | available |
    And I send a PUT request to "/pet"
    Then the response should have code 200
    And the response body should contain:
      | id   | name | status    |
      | 5566 | Ruby | available |

  @regression
  Scenario: Delete an existing pet
    Given a pet with id 5566 exists in the store
    When I send a DELETE request to "/pet/5566"
    Then the response should have code 200

  @regression
  Scenario: Delete a pet that does not exist
    When I send a DELETE request to "/pet/99999"
    Then the response should have code 404

  @regression
  Scenario: Delete a pet with invalid id
    When I send a DELETE request to "/pet/abc"
    Then the response should have code 404