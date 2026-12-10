Feature: User Registration of Toolshop

 Scenario: Verify registration with valid data
 	Given User is on the registration page
    When User enters all mandatory registration details
    And User clicks on Registration button
    Then User should be redirected to Login page

  Scenario: Verify registration with blank first name
  Given User is on the registration page
   When User enters registration details with blank first name
   And User clicks on Registration button
    Then First name validation message should be displayed

  Scenario: Verify registration with blank last name
    Given User is on the registration page
    When User enters registration details with blank last name
    And User clicks on Registration button
    Then Last name validation message should be displayed

  Scenario: User enters registration details with blank DOB
   Given User is on the registration page
   When User enters registration details with blank DOB
   And User clicks on Registration button
   Then DOB validation message should be displayed
    
    
   Scenario: User enters registration details with blank Email
   Given User is on the registration page
   When User enters registration details with blank Email
   And User clicks on Registration button
   Then Email validation message should be displayed
   
   
   Scenario: User enters registration details with blank Phoneno
   Given User is on the registration page
   When User enters registration details with blank Phoneno
   And User clicks on Registration button
   Then Phoneno validation message should be displayed
   
   Scenario: User enters registration details with blank mandetory fields
   Given User is on the registration page
   When User enters registration details with blank mandetory fields
   And User clicks on Registration button
   Then User should not be redirected to Login page
   
   Scenario: User enters registration details with invalid Email
   Given User is on the registration page
   When User enters registration details with invalid Email
   And User clicks on Registration button
   Then Invalidemail validation message should be displayed
 