package ro.hapifyme.tests;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.Map;
import java.util.UUID;

import static org.hamcrest.Matchers.equalTo;

public class HapifyMeFlowTest {

    // Helper: generează un email unic pe domeniul example.com, de forma sl3.s24.<timestamp>@example.com
    private String generateUniqueEmail() {
        return "sl3.s24." + System.currentTimeMillis() + "@example.com";
    }

    @Test
    public void testUserLifecycle() {
        // 0. baseUri
        RestAssured.baseURI = "https://apps.qualiadept.eu/hapifyme/api/v1";

        // 1. Date de test
        String email = generateUniqueEmail();
        String password = "S24-" + UUID.randomUUID().toString().substring(0, 8) + "!A1";
        String firstName = "AI";
        String lastName = "Bot";

        // 2. Register
        RestAssured.given()
                .contentType(ContentType.JSON)
                .body(Map.of(
                        "first_name", firstName,
                        "last_name", lastName,
                        "email", email,
                        "password", password
                ))
                .when()
                .post("/auth/register")
                .then()
                .statusCode(201);

        // 3. Login
        Response loginResponse = RestAssured.given()
                .contentType(ContentType.JSON)
                .body(Map.of(
                        "log_email", email,
                        "log_password", password
                ))
                .when()
                .post("/auth/login")
                .then()
                .statusCode(200)
                .extract()
                .response();

        String jwtToken = loginResponse.jsonPath().getString("data.token");
        Assert.assertNotNull(jwtToken, "JWT token should not be null");
        Assert.assertFalse(jwtToken.isEmpty(), "JWT token should not be empty");

        // 4. Verify authenticated user
        RestAssured.given()
                .header("Authorization", "Bearer " + jwtToken)
                .when()
                .get("/auth/me")
                .then()
                .statusCode(200)
                .body("data.user.email", equalTo(email));

        // 5. Cleanup: close account
        RestAssured.given()
                .header("Authorization", "Bearer " + jwtToken)
                .when()
                .post("/users/close-account")
                .then()
                .statusCode(200);
    }
}
