package features;

Feature: Scan Protocol Testing

  Scenario: Validate start location for series 1
    Given a "Scan" Session using "Squish_CopySeries" protocol
    When the user sets up startlocation to "S300"
    Then the startlocation should be "300"

  Scenario: Validate end location for series 1
    Given a "Scan" Session using "Squish_CopySeries" protocol
    When the user sets up endlocation to "S0"
    Then the endlocation should be "0"

  Scenario: Validate start location for series 2
    Given a "Scan" Session using "Squish_CopySeries" protocol
    When the user sets up startlocation to "S400"
    Then the startlocation should be "400"

  Scenario: Validate end location for series 2
    Given a "Scan" Session using "Squish_CopySeries" protocol
    When the user sets up endlocation to "S100"
    Then the endlocation should be "100"

  Scenario: Validate end location for series 2 with I100
    Given a "Scan" Session using "Squish_CopySeries" protocol
    When the user sets up endlocation to "I100"
    Then the endlocation should be ""

  Scenario: Validate start location for series 4
    Given a "Scan" Session using "Squish_CopySeries" protocol
    When the user sets up startlocation to "S80"
    Then the startlocation should be "80"

  Scenario: Validate end location for series 4 with I127.375
    Given a "Scan" Session using "Squish_CopySeries" protocol
    When the user sets up endlocation to "I127.375"
    Then the endlocation should be ""

  Scenario: Validate start location for series 4 with S60
    Given a "Scan" Session using "Squish_CopySeries" protocol
    When the user sets up startlocation to "S60"
    Then the startlocation should be ""

  Scenario: Validate end location for series 4 with I147.375
    Given a "Scan" Session using "Squish_CopySeries" protocol
    When the user sets up endlocation to "I147.375"
    Then the endlocation should be ""

  Scenario: Validate DFOV for series 4 with dfov enabled
    Given a "Scan" Session using "Squish_CopySeries" protocol
    When the user sets up dfov to "30"
    Then the dfov should be "30"

  Scenario: Validate DFOV for series 4 with dfov disabled
    Given a "Scan" Session using "Squish_CopySeries" protocol
    When the user sets up dfov to "35"
    Then the dfov should be ""

  Scenario: Validate AP Center for series 4 with apcenter enabled
    Given a "Scan" Session using "Squish_CopySeries" protocol
    When the user sets up apcenter to "A10"
    Then the apcenter should be "10"

  Scenario: Validate AP Center for series 4 with apcenter disabled
    Given a "Scan" Session using "Squish_CopySeries" protocol
    When the user sets up apcenter to "A5"
    Then the apcenter should be ""

  Scenario: Validate RL Center for series 4 with rlcenter enabled
    Given a "Scan" Session using "Squish_CopySeries" protocol
    When the user sets up rlcenter to "R10"
    Then the rlcenter should be "10"

  Scenario: Validate RL Center for series 4 with rlcenter disabled
    Given a "Scan" Session using "Squish_CopySeries" protocol
    When the user sets up rlcenter to "R5"
    Then the rlcenter should be ""

  Scenario: Validate Scan Interval for series 4 with scaninterval enabled
    Given a "Scan" Session using "Squish_CopySeries" protocol
    When the user sets up scaninterval to "42"
    Then the scaninterval should be "42"

  Scenario: Validate Scan Interval for series 4 with scaninterval disabled
    Given a "Scan" Session using "Squish_CopySeries" protocol
    When the user sets up scaninterval to "45"
    Then the scaninterval should be ""

  Scenario: Validate Requested Start for series 4 with requestedstart enabled
    Given a "Scan" Session using "Squish_CopySeries" protocol
    When the user sets up requestedstart to "I55.313"
    Then the requestedstart should be "-55.313"