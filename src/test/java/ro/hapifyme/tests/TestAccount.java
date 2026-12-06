package ro.hapifyme.tests;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;

import java.util.Map;
import java.util.UUID;

import static io.restassured.RestAssured.given;

/**
 * Cont de test "de unica folosinta": creat prin API, inchis la final (POST /users/close-account).
 * Nu avem credentiale in cod si nu lasam conturi active dupa rulare.
 */
public final class TestAccount {

    public static final String API_URL = "https://apps.qualiadept.eu/hapifyme/api/v1";

    public final String email;
    public final String password;
    public final String token;

    private TestAccount(String email, String password, String token) {
        this.email = email;
        this.password = password;
        this.token = token;
    }

    public static RequestSpecification api() {
        return new RequestSpecBuilder()
                .setBaseUri(API_URL)
                .setContentType(ContentType.JSON)
                .build();
    }

    public static String uniqueEmail() {
        return "sl3.s24." + UUID.randomUUID().toString().substring(0, 8) + "@example.com";
    }

    /** Parola respecta si regula UI (minim 8, litera mare/mica, cifra, caracter special), si regula API (minim 5). */
    public static String randomPassword() {
        return "S24-" + UUID.randomUUID().toString().substring(0, 8) + "!A1";
    }

    public static TestAccount create() {
        String email = uniqueEmail();
        String password=[REDACTED_PASSWORD]
        String token = given().spec(api())
                .body(Map.of("first_name", "AI", "last_name", "Bot", "email", email, "password", password))
            .when()
                .post("/auth/register")
            .then()
                .statusCode(201)
                .extract().path("data.token");
        return new TestAccount(email, password, token);
    }

    public void close() {
        given().spec(api())
                .header("Authorization", "Bearer " + token)
            .when()
                .post("/users/close-account")
            .then()
                .statusCode(200);
    }
}
