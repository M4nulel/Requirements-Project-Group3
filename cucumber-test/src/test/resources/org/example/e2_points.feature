Feature: Charging point management
  @US-07
  Scenario: Owner equips ten stations with two to five points each
    Given an empty point inventory
    When the owner installs these points at their stations
      | station | AC             | DC        |
      | Nord    | N01            | N02       |
      | Sued    | S01,S03        | S02       |
      | West    | W01,W03        | W02,W04   |
      | Ost     | O01,O03,O05    | O02,O04   |
      | Mitte   | M01            | M02       |
      | Park    | P01,P03        | P02       |
      | Markt   | K01,K03        | K02,K04   |
      | Campus  | C01,C03,C05    | C02,C04   |
      | Hafen   | H01            | H02       |
      | Wald    | L01,L03        | L02       |
    Then all 33 points belong to the specified stations with the stated modes

  @US-09
  Scenario: Owner marks a point out of order and returns it to service
    Given a station with points "P1" and "P2"
    When the owner sets "P1" to "OUT_OF_ORDER"
    Then "P1" shows "OUT_OF_ORDER" and "P2" shows "AVAILABLE"
    When the owner sets "P1" to "AVAILABLE"
    Then "P1" shows "AVAILABLE" and "P2" shows "AVAILABLE"

  @US-10
  Scenario: Owner removes one point from a station
    Given a station with points "P1" and "P2"
    When the owner removes point "P1"
    Then the station has only point "P2"