Feature: Charging station management
  @US-01
  Scenario: Owner adds a station with its address
    Given an empty station directory
    When the owner adds "Nord" at "Nordweg 1"
    Then the address of "Nord" is "Nordweg 1"

  @US-03
  Scenario: Owner lists all ten stations
    Given the following stations exist
      | name   | address     |
      | Nord   | Nordweg 1   |
      | Sued   | Suedweg 2   |
      | West   | Westweg 3   |
      | Ost    | Ostweg 4    |
      | Mitte  | Ringweg 5   |
      | Park   | Parkweg 6   |
      | Markt  | Marktweg 7  |
      | Campus | Campusweg 8 |
      | Hafen  | Hafenweg 9  |
      | Wald   | Waldweg 10  |
    When the owner lists all stations
    Then all listed station names match the ten examples

  @US-05
  Scenario: Owner removes a closed station
    Given the following stations exist
      | name | address   |
      | Nord | Nordweg 1 |
      | Sued | Suedweg 2 |
    When the owner removes station "Nord"
    Then the directory contains only "Sued"
