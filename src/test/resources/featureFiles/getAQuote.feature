Feature: Get A Quote functionality on Bamboo Insurance

  Scenario: Navigate to Get A Quote page
   Given I navigate to the Bamboo Insurance homepage
    When I click on the Get a Quote button
    Then I should be on the Get a Quote page containing the URL "get-started"

  Scenario: Submit form without entering any value in the form and validate the error message
  Given I navigate to the Bamboo Insurance homepage
    When I click on the Get a Quote button
    And I click on consumer
    And I click on Auto and continue
    And click on continue without the inputs
    Then I should see an error message "There was a problem with your submission. Errors have been highlighted above"
    
   