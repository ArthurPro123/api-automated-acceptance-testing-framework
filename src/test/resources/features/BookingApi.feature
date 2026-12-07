Feature: Booking API
  As a client of the booking service
  I want to interact with the booking API
  So that I can manage bookings

  Background:
    Given the booking service is available
    And I have valid authentication credentials

  @smoke @regression @SLO
  Scenario: Get booking IDs
    When I request all booking IDs
    Then the response status code should be 200

  @smoke @regression
  Scenario: Create a new booking
    Given I have booking details
    When I create a new booking
    # Then the response status code should be 201
    Then the response status code should be 200

  # @smoke @regression
  # Scenario: Delete a booking
    # Given I have created a booking
    # When I delete the booking with valid authentication
    # Then the response status code should be 202

