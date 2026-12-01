Feature: Charging stations

  Scenario: The system contains 10 stations
    Given the station network is initialized
    Then there should be 10 stations

  Scenario: Every station has a unique address
    Given the station network is initialized
    Then all station addresses should be unique

  Scenario: Customer selects a station
    Given the station network is initialized
    When the customer selects station 3
    Then the selected station should be "Wien Sued"
