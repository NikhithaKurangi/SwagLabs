#Author: your.email@your.domain.com
#Keywords Summary :
#Feature: List of scenarios.
#Scenario: Business rule through list of steps with arguments.
#Given: Some precondition step
#When: Some key actions
#Then: To observe outcomes or validation
#And,But: To enumerate more Given,When,Then steps
#Scenario Outline: List of steps for data-driven as an Examples and <placeholder>
#Examples: Container for s table
#Background: List of steps run before each of the scenarios
#""" (Doc Strings)
#| (Data Tables)
#@ (Tags/Labels):To group Scenarios
#<> (placeholder)
#""
## (Comments)

Feature: SwagLabs Flow

Scenario: Purchasing a product in Swag Labs
Given I launch the browser and navigate to the Login page of Swag Labs
When i login into swaglabs
And add product to cart and click on cart
And click on checkout button 
And enter details in checkout page, click continue and finish buttons
And order should be placed successfully, click on home page button and navigate to products page
Then Log out 