package ro.hapifyme.tests.ui;

import com.codeborne.selenide.Configuration;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;

import static com.codeborne.selenide.Selenide.closeWebDriver;

/** Clasa de baza pentru testele UI: Chrome local (headless in CI, cu -Dselenide.headless=true). */
public abstract class BaseUiTest {

    @BeforeClass(alwaysRun = true)
    public void configureSelenide() {
        Configuration.baseUrl = "https://apps.qualiadept.eu/hapifyme";
        Configuration.browser = "chrome";
        Configuration.browserSize = "1920x1080";
        Configuration.timeout = 6000;
    }

    @AfterMethod(alwaysRun = true)
    public void closeBrowser() {
        closeWebDriver();
    }
}
