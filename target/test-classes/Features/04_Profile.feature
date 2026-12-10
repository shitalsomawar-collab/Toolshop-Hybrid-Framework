Feature: Change profile password

Scenario: User should update the password successfully


Given user is on the login page
And User login with valid credentials
And User should be redirected on MyAccount page
And User clicks on profile page
And User should enter current password
And User should enter new password
And User should enter confirm new password
And clicks on change password
Then User should be redirected to Login page