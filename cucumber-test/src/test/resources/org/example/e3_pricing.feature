Feature: Station pricing
  # Order: AC energy, AC parking, DC energy, DC parking.
  # Energy in cents/kWh; parking in cents/minute.

  @US-12
  Scenario: Owner sets four tariffs for one station
    Given pricing stations Nord and Sued exist
    When the owner sets tariffs for "Nord" to 40, 2, 60, 4
    Then "Nord" charges 40, 2, 60, 4

  @US-13
  Scenario: Changing one tariff schedule leaves the other station unchanged
    Given pricing stations Nord and Sued exist
    And the owner sets tariffs for "Nord" to 40, 2, 60, 4
    And the owner sets tariffs for "Sued" to 42, 2, 62, 4
    When the owner changes tariffs for "Nord" to 45, 3, 65, 5
    Then "Nord" charges 45, 3, 65, 5
    And "Sued" charges 42, 2, 62, 4