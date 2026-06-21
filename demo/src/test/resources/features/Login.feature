Feature: Login

Scenario: Valid Login

    Given User launches application
    When User enters username and password
    Then User should see homepage

Scenario: Valid Login creds 2

    Given User launches application
    When User enters username and password 2
    Then User should see homepage

Scenario: Valid Product and add to cart
    Given User launches application
    When User enters username and password 3
    Then User should see homepage
    Then Add product to cart
    Then Checkout the product