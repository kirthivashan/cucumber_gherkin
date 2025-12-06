Feature: Search a product in amazon home page

Scenario Outline: Search a product in amazon home page and retrieve the first product and assert it 

Given Launch the browser and launch the url
When User enters the "<product>" to be searched
Then The "<product>" to be displayed 
Then Assert the name of the product 

Examples:

  |product   |
  |watch     |
  |shoe      |
  |laptop    |