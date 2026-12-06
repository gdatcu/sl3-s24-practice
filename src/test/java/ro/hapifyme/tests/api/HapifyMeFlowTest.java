package ro.hapifyme.tests.api;

import org.testng.annotations.Test;
import ro.hapifyme.tests.TestAccount;

import java.util.Map;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.not;
import static org.hamcrest.Matchers.emptyOrNullString;
import static ro.hapifyme.tests.TestAccount.api;

/**
 * Curs 24, 4.2: fluxul E2E Register -> Login -> /auth/me, generat cu AI din comentarii
 * si corectat dupa Human Review (vezi ai-raw/HapifyMeFlowTest.java pentru varianta AI).
 */
public class HapifyMeFlowTest {

    @Test(description = "Register -> Login -> /auth/me -> close-account")
    public void testUserLifecycle() {
        // 1. Date de test
        String email = TestAccount.uniqueEmail();
        String password=[REDACTED_PASSWORD]

        // 2. Register
        given().spec(api())
                .body(Map.of("first_name", "AI", "last_name", "Bot", "email", email, "password", password))
            .when()
                .post("/auth/register")
            .then()
                .statusCode(201);

        // 3. Login
        String jwtToken = given().spec(api())
                .body(Map.of("log_email", email, "log_password", password))
            .when()
                .post("/auth/login")
            .then()
                .statusCode(200)
                .body("data.token", not(emptyOrNullString()))
                .extract().path("data.token");

        try {
            // 4. Profilul utilizatorului logat
            given().spec(api())
                    .header("Authorization", "Bearer " + jwtToken)
                .when()
                    .get("/auth/me")
                .then()
                    .statusCode(200)
                    .body("data.user.email", equalTo(email));
        } finally {
            // 5. Curatenie - ruleaza chiar daca pasul 4 pica
            given().spec(api())
                    .header("Authorization", "Bearer " + jwtToken)
                .when()
                    .post("/users/close-account")
                .then()
                    .statusCode(200);
        }
    }
}
