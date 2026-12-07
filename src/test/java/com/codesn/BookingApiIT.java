package com.codesn.checks;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

import io.restassured.response.Response;

import com.codesn.requests.BookingApi;



public class BookingApiIT {

  @Test
  public void getBookingIdsReturns200() {
      Response response = BookingApi.getBookingIds();
      assertEquals(200, response.getStatusCode());
  }

}
