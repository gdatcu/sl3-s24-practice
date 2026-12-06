package ro.hapifyme.pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;

public class LoginPage {

    private final SelenideElement emailInput = $("#emailId");
    private final SelenideElement passwordInput = $("#passwordId");
    private final SelenideElement loginButton = $("input[name='login_button']");
    private final SelenideElement errorMessage = $("#log_inv");

    public void openPage() {
        open("/login_register.php");
    }

    public void loginAs(String email, String parola) {
        emailInput.setValue(email);
        passwordInput.setValue(parola);
        loginButton.click();
    }

    public String errorMessage() {
        return errorMessage.getText();
    }
}
