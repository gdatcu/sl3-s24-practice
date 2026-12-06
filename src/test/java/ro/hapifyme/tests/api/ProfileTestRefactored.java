package ro.hapifyme.tests.api;

import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import ro.hapifyme.tests.TestAccount;

import static io.restassured.RestAssured.given;
import static ro.hapifyme.tests.TestAccount.api;

/**
 * Solutia activitatii 3.6 ("test legacy"). Diferenta fata de varianta AI:
 * token-ul NU mai este copiat din Postman, ci obtinut la fiecare rulare.
 */
public class ProfileTestRefactored {

    private TestAccount account;

    @BeforeClass(alwaysRun = true)
    public void createAccount() {
        account = TestAccount.create();
    }

    @AfterClass(alwaysRun = true)
    public void closeAccount() {
        if (account != null) account.close();
    }

    /**
     * Verifica profilul utilizatorului autentificat (GET /auth/me).
     * Token-ul vine din contul creat in {@link #createAccount()}, deci nu expira intre rulari.
     */
    @Test(description = "GET /auth/me cu token valid intoarce profilul contului")
    public void shouldReturnAuthenticatedUserProfile() {
        Response profileResponse = given().spec(api())
                .header("Authorization", "Bearer " + account.token)
            .when()
                .get("/auth/me");

        Assert.assertEquals(profileResponse.getStatusCode(), 200, "Status code incorect!");
        Assert.assertEquals(profileResponse.jsonPath().getString("data.user.email"), account.email,
                "Profilul nu apartine contului logat!");
    }
}
