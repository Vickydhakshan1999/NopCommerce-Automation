Feature: Search functionality

Scenario Outline: Search product
Given user is on home page 
When user enters product "<product>" in Search box
And click search button
Then search results should be displayed

Examples:
|product|
|laptop|
|phone|