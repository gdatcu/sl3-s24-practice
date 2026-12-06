package ro.hapifyme.airaw;

// Wrapper adaugat de noi: AI-ul a raspuns doar cu metoda (copiata mai jos neschimbata).
import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

public class AiRefactoredProfileTest {

    @Test
    public void shouldReturnAuthenticatedUserDetails() {

        String token = "eyJ0eXAiOiJKV1QiLCJhb..."; // Token copied from Postman

        Response response = RestAssured
                .given()
                    .header("Authorization", "Bearer " + token)
                .when()
                    .get("https://apps.qualiadept.eu/hapifyme/api/v1/auth/me");

        Assert.assertEquals(
                response.getStatusCode(),
                200,
                "Expected HTTP status code 200"
        );

        Assert.assertNotNull(
                response.asString(),
                "Response body should not be null"
        );
    }
}
