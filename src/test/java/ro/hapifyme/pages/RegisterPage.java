package ro.hapifyme.pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;

/**
 * Page Object (Selenide) pentru formularul de inregistrare de pe /login_register.php.
 * Formularul este ascuns pana la click pe "Need an account? Register here!" (#signup).
 * Selectorii au fost verificati in DevTools (F12).
 */
public class RegisterPage {

    private final SelenideElement registerLink = $("#signup");
    private final SelenideElement firstName = $("input[name='reg_fname']");
    private final SelenideElement lastName = $("input[name='reg_lname']");
    private final SelenideElement email = $("input[name='reg_email']");
    private final SelenideElement emailConfirm = $("input[name='reg_email2']");
    private final SelenideElement passwordInput = $("#reg_password");
    private final SelenideElement passwordConfirm = $("#reg_password2");
    private final SelenideElement registerButton = $("input[name='register_button']");
    private final SelenideElement emailMismatchError = $("#em_match");

    public RegisterPage openPage() {
        open("/login_register.php");
        registerLink.click();
        return this;
    }

    public void registerNewUser(String first, String last, String mail, String mailConfirm, String pass) {
        firstName.setValue(first);
        lastName.setValue(last);
        email.setValue(mail);
        emailConfirm.setValue(mailConfirm);
        passwordInput.setValue(pass);
        passwordConfirm.setValue(pass);
        registerButton.click();
    }

    /** Textul erorii "Emails don't match.", sau "" daca nu exista. */
    public String emailMismatchError() {
        return emailMismatchError.exists() ? emailMismatchError.getText() : "";
    }
}
