Feature: Add to Cart Functionality 

Scenario: Add Product to Cart 
 Given user on home page  
 When user searches for "laptop"
 And user select the first product 
 And user clicks add to cart 
 Then product be added to the cart