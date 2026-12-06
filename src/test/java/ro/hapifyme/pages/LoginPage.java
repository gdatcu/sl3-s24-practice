package ro.hapifyme.pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;

/**
 * Page Object (Selenide) pentru formularul de login de pe /login_register.php.
 * Selectorii au fost verificati in DevTools (F12) - nu inventati de AI.
 */
public class LoginPage {

    private final SelenideElement emailInput = $("#emailId");
    private final SelenideElement passwordInput = $("#passwordId");
    private final SelenideElement loginButton = $("input[name='login_button']");
    private final SelenideElement errorMessage = $("#log_inv");

    public LoginPage openPage() {
        open("/login_register.php");
        return this;
    }

    public void loginAs(String email, String password) {
        emailInput.setValue(email);
        passwordInput.setValue(password);
        loginButton.click();
    }

    /** Textul erorii, sau "" daca nu exista. (getText() direct ar astepta 4 secunde si ar pica.) */
    public String errorMessage() {
        return errorMessage.exists() ? errorMessage.getText() : "";
    }
}
