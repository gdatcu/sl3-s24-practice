package ro.hapifyme.tests.ui;

import org.testng.Assert;
import org.testng.annotations.Test;
import ro.hapifyme.pages.RegisterPage;

/**
 * Solutia activitatii 1.8 (RegisterPage). Emailurile difera intentionat:
 * aplicatia raspunde "Emails don't match." si NU se creeaza niciun cont.
 */
public class RegisterUiTest extends BaseUiTest {

    @Test(description = "Emailuri diferite: formularul afiseaza eroarea")
    public void registerWithDifferentEmailsShowsError() {
        RegisterPage page = new RegisterPage().openPage();
        page.registerNewUser("Ana", "Pop", "sl3.s24.a@example.com", "sl3.s24.b@example.com", "Secret123!");
        Assert.assertEquals(page.emailMismatchError(), "Emails don't match.");
    }
}
