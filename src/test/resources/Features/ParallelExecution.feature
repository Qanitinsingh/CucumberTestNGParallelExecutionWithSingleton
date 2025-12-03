Feature: Parallel scenario demo

  @chrome
  Scenario: Open qaautomationlabs and verify title
    Given I open website "https://testing.qaautomationlabs.com/index.php"
    Then Title contains "Home | QA Automation Labs"

  @firefox
  Scenario: Open qaautomationlabs and click on logo
    Given I open website "https://testing.qaautomationlabs.com/index.php"
    Then I click on logo
