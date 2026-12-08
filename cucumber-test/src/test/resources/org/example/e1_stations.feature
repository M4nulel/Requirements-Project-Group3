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

  @US-04
  Scenario: Owner reads Nord station details
    Given the network view contains Nord and Sued with tariffs and points
    When the owner opens details for "Nord"
    Then the station details are
      | Nord at Nordweg 1                    |
      | AC 40/2 and DC 60/4                  |
      | N01 AC AVAILABLE                     |
      | N02 DC OUT_OF_ORDER                  |
