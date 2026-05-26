Feature: Dashboard filters

  Scenario: Open time range picker and select Last 1 hour
    Given I open the Grafana demo
    When I open the Harry Potter dashboard
    And I open the time range picker
    Then I select "Last 1 hour"
