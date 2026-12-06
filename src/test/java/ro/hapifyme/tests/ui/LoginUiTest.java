package ro.hapifyme.tests.ui;

import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import ro.hapifyme.pages.LoginPage;
import ro.hapifyme.tests.TestAccount;

import static com.codeborne.selenide.Selenide.webdriver;
import static com.codeborne.selenide.WebDriverConditions.urlContaining;

/** Curs 24, 1.4: LoginPage (Selenide) folosit intr-un test negativ si unul pozitiv. */
public class LoginUiTest extends BaseUiTest {

    private TestAccount account;

    @BeforeClass(alwaysRun = true)
    public void createAccount() {
        account = TestAccount.create();      // cont nou, prin API
    }

    @AfterClass(alwaysRun = true)
    public void closeAccount() {
        if (account != null) account.close(); // curatenie
    }

    @Test(description = "Login cu un cont inexistent afiseaza eroarea")
    public void loginWithUnknownUserShowsError() {
        LoginPage page = new LoginPage().openPage();
        page.loginAs("nu.exista.s24@example.com", "Parola-Gresita-123");
        Assert.assertEquals(page.errorMessage(), "Email or password was incorrect");
    }

    @Test(description = "Login reusit duce la pagina principala (index.php)")
    public void loginWithValidUserOpensHome() {
        new LoginPage().openPage().loginAs(account.email, account.password);
        webdriver().shouldHave(urlContaining("index.php"));
    }
}
