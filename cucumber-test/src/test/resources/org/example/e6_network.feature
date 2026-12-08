Feature: Network status
  Background:
    Given the network view contains Nord and Sued with tariffs and points

  @US-30
  Scenario: Owner sees the complete network status list
    When the owner requests the network status
    Then the network overview contains exactly
      | Nord N01 AC AVAILABLE 40/2    |
      | Nord N02 DC OUT_OF_ORDER 60/4 |
      | Sued S01 AC AVAILABLE 42/2    |
      | Sued S02 DC AVAILABLE 62/4    |
      | Sued S03 AC AVAILABLE 42/2    |

  @US-32
  Scenario: Customer sees modes, availability and prices before choosing
    When a customer requests the network status
    Then the network overview contains exactly
      | Nord N01 AC AVAILABLE 40/2    |
      | Nord N02 DC OUT_OF_ORDER 60/4 |
      | Sued S01 AC AVAILABLE 42/2    |
      | Sued S02 DC AVAILABLE 62/4    |
      | Sued S03 AC AVAILABLE 42/2    |
