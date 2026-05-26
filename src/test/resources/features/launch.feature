Feature: Launch Grafana

  Scenario: Open Grafana and open Harry Potter dashboard
    Given I open the Grafana demo
    When I search for "Harry Potter"
    And I open the Harry Potter dashboard
    Then I should see the Hogwarts Staff Characters heading
