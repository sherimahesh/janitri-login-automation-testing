package pages;

import net.bytebuddy.asm.Advice;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
     WebDriver driver;
     public LoginPage(WebDriver driver){
         this.driver=driver;
         PageFactory.initElements(driver,this);
     }

     //Locators

    //Email Field Locator
    @FindBy(id = "formEmail")
    WebElement userEmail;

    @FindBy(id = "formPassword")
    WebElement userPassword;

    @FindBy(className = "login-button")
    WebElement loginButton;

    @FindBy(css= ".invalid-credential-div p")
    WebElement errorMsg;

    @FindBy(className = "passowrd-visible")
    WebElement passwordToggle;


    //Methods
    public void enterEmail(String email) {
        userEmail.clear();
        userEmail.sendKeys(email);
    }

    public void enterPassword(String password) {
        userPassword.clear();
        userPassword.sendKeys(password);
    }

    public void clickLogin() {
        loginButton.click();
    }
    public String errorMsg(){
        return errorMsg.getText();
    }

    //Email and Password Enter Method
    public void EnterEmailAndPassword(String email,String password){
        enterEmail(email);
        enterPassword(password);
        clickLogin();
    }

    public boolean isLoginButtonEnabled(){
        return loginButton.isEnabled();
    }

    // Toggle password visibility (eye icon click)
    public void togglePasswordVisibility(){
        passwordToggle.click();
    }

    public boolean areElementsPresent(){
        return userEmail.isDisplayed()
                && userPassword.isDisplayed()
                && loginButton.isDisplayed()
                && passwordToggle.isDisplayed();
    }
}
