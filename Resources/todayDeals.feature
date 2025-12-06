Feature: Amazon Deals Page

Scenario: To verify the Today deals of the product page # resources/amazon1.feature:3
  Given launch the browser and launch the amazon url
  Then Assert the title and url of the page
  When The user clicks on Today deals
  Then Assert the page contains deals
  When Click on the first item on the Today deals
  Then Assert the product name of the item clicked
  When User comes back to deals page
  Then Click on the second item in today deals
  Then Assert the name of the product clicked