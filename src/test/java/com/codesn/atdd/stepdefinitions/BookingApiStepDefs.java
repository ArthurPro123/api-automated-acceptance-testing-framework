package com.codesn.atdd.stepdefinitions;

import io.cucumber.java.en.*;
import io.restassured.response.Response;
import org.junit.jupiter.api.Tag;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.codesn.requests.BookingApi;
import com.codesn.payloads.Booking;
import com.codesn.payloads.BookingDates;
import com.codesn.payloads.BookingResponse;

import com.codesn.payloads.Auth;
import com.codesn.requests.AuthApi;

import java.time.LocalDate;


// Need those for setup():
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;


public class BookingApiStepDefs {

    private Response response;
    private BookingResponse createdBooking;
    private String authToken;
    private Booking bookingPayload;


    @Given("the booking service is available")
    public void setup() throws Exception {

        String url = BookingApi.bookingApiUrl;

        HttpClient client = HttpClient.newBuilder()
            .connectTimeout(Duration.ofSeconds(5))
            .build();

        HttpRequest request = HttpRequest.newBuilder()
            .uri(URI.create(url))
            .timeout(Duration.ofSeconds(10))
            .GET()
            .build();

        HttpResponse<Void> response =
            client.send(request, HttpResponse.BodyHandlers.discarding());

        assertEquals(200, response.statusCode(),
            "Booking service is not reachable at " + url);
    }



    @Given("I have valid authentication credentials")
    public void authenticate() {

        Auth authPayload = new Auth("admin", "password123");
        Response authResponse = AuthApi.postAuth(authPayload);

        assertEquals(200, authResponse.getStatusCode(),
                "Auth endpoint did not accept the credentials");

        this.authToken = authResponse.jsonPath().getString("token");
    }

    @Given("I have booking details")
    public void prepareBookingDetails() {
        BookingDates dates = new BookingDates(
            LocalDate.of(2028, 1, 1),
            LocalDate.of(2028, 1, 3)
        );

        this.bookingPayload = new Booking(
            "Mark",
            "Twain",
            "user@mail.com",
            "0544-04-05-05",
            120,
            true,
            dates,
            "Breakfast"
        );

    }

    @Given("I have created a booking")
    public void createBooking() {
        createNewBooking();
    }

    @When("I request all booking IDs")
    public void getBookingIds() {
        response = BookingApi.getBookingIds();
    }

    @When("I create a new booking")
    public void createNewBooking() {
        prepareBookingDetails();
        this.response = BookingApi.postBooking(bookingPayload);
        createdBooking = response.as(BookingResponse.class);
    }

    @When("I delete the booking with valid authentication")
    public void deleteBooking() {
        response = BookingApi.deleteBooking(createdBooking.getBookingId(), authToken);
    }

    @Then("the response status code should be {int}")
    public void verifyStatusCode(int expectedStatusCode) {
        assertEquals(expectedStatusCode, response.getStatusCode());
    }
}

