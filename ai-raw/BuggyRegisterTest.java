package ro.hapifyme.airaw;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

// Codul "generat de AI" din activitatea 2.6 (Vanatoarea de greseli), neschimbat.
public class BuggyRegisterTest {

    @Test
    public void testRegister() {
        String p = "Secret123!";

        Response res = RestAssured.given()
            .baseUri("https://apps.qualiadept.eu/hapifyme/api/v1")
            .body("{\"email\": \"test@example.com\", \"password\": \"" + p + "\"}")
            .post("/auth/register");

        if (res.isValid()) {
            System.out.println("Success");
        }

        Assert.assertEquals(res.getStatusCode(), 200);
    }
}
