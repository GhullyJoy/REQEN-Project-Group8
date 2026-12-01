Feature: Charging Point Management (EVSE)
  As a CPO or site operator
  I want to manage charging points per location and track their operational status
  So that charging bays are accurately represented across the network

  Background:
    Given the EV charging network is initialized with sample locations, charging points, and customers


  Scenario: Assign charging points to a location with valid count
    Given a location "Station 1 - Wien Mitte" exists
    When 3 charging points of types "AC", "AC", and "DC" with status "available" are assigned to "Station 1 - Wien Mitte"
    Then "Station 1 - Wien Mitte" has 3 charging points
    And the charging point count at "Station 1 - Wien Mitte" is between 2 and 5

  Scenario: Reject assigning more than 5 charging points to a single location
    Given a location "Station 2 - Linz Hauptbahnhof" already has 5 charging points
    When another charging point of type "DC" with status "available" is added to "Station 2 - Linz Hauptbahnhof"
    Then the assignment is rejected
    And "Station 2 - Linz Hauptbahnhof" still has 5 charging points

  Scenario Outline: Verify MVP sample network across 10 stations, 2-5 charging points per station, and 5 customers
    Given the sample network has 10 stations and 5 customers registered
    When I inspect location "<stationName>"
    Then it has <chargingPointCount> charging points
    And each charging point has a valid type in "AC" or "DC"
    And each charging point has a valid status in "available", "occupied", or "out of order"

    Examples:
      | stationName               | chargingPointCount |
      | Station 1 - Wien Mitte    | 2                  |
      | Station 2 - Graz Süd      | 3                  |
      | Station 3 - Linz West     | 4                  |
      | Station 4 - Salzburg Nord | 5                  |
      | Station 5 - Innsbruck Ost | 2                  |
      | Station 6 - Klagenfurt    | 3                  |
      | Station 7 - Villach       | 4                  |
      | Station 8 - Bregenz       | 5                  |
      | Station 9 - St. Pölten    | 2                  |
      | Station 10 - Eisenstadt   | 4                  |


  Scenario: Change charging point status from available to occupied
    Given a charging point "EVSE-101" at "Station 1 - Wien Mitte" has status "available"
    When the status of "EVSE-101" is updated to "occupied"
    Then the status of "EVSE-101" is "occupied"

  Scenario: Mark charging point as out of order
    Given a charging point "EVSE-201" at "Station 2 - Graz Süd" has status "available"
    When the status of "EVSE-201" is updated to "out of order"
    Then the status of "EVSE-201" is "out of order"