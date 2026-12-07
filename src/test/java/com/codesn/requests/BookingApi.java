package com.codesn.requests;

import io.restassured.response.Response;
import static io.restassured.RestAssured.*;

import io.restassured.http.ContentType;
import com.codesn.payloads.Booking;

public class BookingApi extends BaseApi {

  // Declare the base URL:
  public static final String bookingApiUrl = baseApiUrl + "booking/";

  // Send the GET request:
  public static Response getBookingIds() {
      return given().get(bookingApiUrl);
  }

  // Get single booking by ID
  public static Response getBookingById(int id) {
      return given().get(bookingApiUrl + id);
  }

  public static Response postBooking(Booking payload) {
    return given()
             .contentType(ContentType.JSON)
             // .log().all()
             .body(payload)
             .when()
             .post(bookingApiUrl);
  }

  public static Response deleteBooking(int id, String tokenValue) {
    return given()
             .header("Cookie", "token=" + tokenValue)
             .delete(bookingApiUrl + Integer.toString(id));
  }

}
