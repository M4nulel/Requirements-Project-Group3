Feature: Customer account management
  Background:
    Given these five people want to register
      | name      | email                 |
      | Anna Kern | anna.kern@example.com |
      | Luca Graf | luca.graf@example.com |
      | Mira Lang | mira.lang@example.com |
      | Emil Wolf | emil.wolf@example.com |
      | Sara Berg | sara.berg@example.com |

  @US-16
  Scenario: Each registration creates a personal account with zero balance
    When all five people register with their name and email
    Then each person has their own account with a zero balance

  @US-22
  Scenario: Owner sees the details of all registered customers
    Given all five people register with their name and email
    When the owner lists all customers
    Then the list contains exactly the five names and emails