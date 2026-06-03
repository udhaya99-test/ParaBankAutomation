Feature: ParaBank Registration and Login

Scenario: Create account and login successfully

Given User is on ParaBank registration page
When User registers a new account
And User logs in with the created account
Then User should see account balance