package ro.hapifyme.tests.api;

import org.testng.annotations.Test;
import ro.hapifyme.tests.TestAccount;

import java.util.Map;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.notNullValue;
import static ro.hapifyme.tests.TestAccount.api;

/** Solutia activitatii 2.6 ("Vanatoarea de greseli"), verificata pe API-ul real. */
public class RegisterTestRefactored {

    @Test(description = "POST /auth/register cu date valide intoarce 201 si un token")
    public void registerNewUserReturns201() {
        String uniqueEmail = TestAccount.uniqueEmail();       // email unic: testul poate rula oricand
        String generatedPwd = TestAccount.randomPassword();  // nimic hardcodat

        String token = given().spec(api())                       // spec() seteaza si ContentType.JSON
                .body(Map.of(
                        "first_name", "Test",
                        "last_name", "User",
                        "email", uniqueEmail,
                        "password", generatedPwd))
            .when()
                .post("/auth/register")
            .then()
                .statusCode(201)                                  // conform OpenAPI, nu 200
                .body("data.user.email", equalTo(uniqueEmail))
                .body("data.token", notNullValue())
                .extract().path("data.token");

        // Curatenie: nu lasam conturi active dupa test
        given().spec(api()).header("Authorization", "Bearer " + token)
                .post("/users/close-account")
            .then().statusCode(200);
    }
}
