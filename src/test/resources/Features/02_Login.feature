Feature: User Login Functionality

Scenario: Login with valid credentials
Given User should be on login page
When User enters valid credentials 
And User clicks on Login button
Then User should be redirected on MyAccount page

Scenario: Login with invalid email
Given User should be on login page
When User enters invalid email and valid password
And User clicks on Login button
Then User should see invalid email validation message

Scenario: Login with invalid password
Given User should be on login page
When User enters valid email and invalid password
And User clicks on Login button
Then User should see invalid password validation message

Scenario: Login with invalid Credentials
Given User should be on login page
When User enters invalid credentials
And User clicks on Login button
Then User should see invalid credentials validation message

Scenario: Login with blank Credentials
Given User should be on login page
When User enters blank credentials
And User clicks on Login button
Then User should see blank credentials validation message

Scenario: Login with blank Email
Given User should be on login page
When User enters blank Email and valid password
And User clicks on Login button
Then User should see blank Email validation message

Scenario: Login with blank Password
Given User should be on login page
When User enters valid Email and blank password
And User clicks on Login button
Then User should see blank password validation message

