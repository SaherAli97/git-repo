package booking.saher.api;

import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.greaterThan;

public class BookingApiTest {

    private static final String BASE_URI = "https://restful-booker.herokuapp.com";

    @Test
    public void getAllBookingsReturnsNonEmptyList() {
        given()
                .baseUri(BASE_URI)
                .when()
                .get("/booking")
                .then()
                .statusCode(200)
                .body("size()", greaterThan(0));
    }
}


