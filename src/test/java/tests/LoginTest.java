package tests;

import base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;

import java.time.Duration;

public class LoginTest extends BaseTest {

    WebDriverWait wait;

    @Test(priority = 1)
    public void testElementsPresence() {
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.id("formEmail")));

        Assert.assertTrue(loginPage.areElementsPresent(), "Login page elements are not all visible.");
    }

    @Test(priority = 5)
    public void testLoginWithEmptyFields() {
        loginPage.EnterEmailAndPassword("", "");

        wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        WebElement error = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".invalid-credential-div p")));

        String expectedError = "Invalid Credentials";
        Assert.assertEquals(error.getText(), expectedError, "Error message mismatch for empty fields.");
    }

    @Test(priority = 5)
    public void testInvalidLogin() {
        loginPage.EnterEmailAndPassword("invalid@email.com", "WrongPassword");

        wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        WebElement error = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".invalid-credential-div p")));

        String expectedError = "Invalid Credentials";
        Assert.assertEquals(error.getText(), expectedError, "Error message mismatch for invalid login.");
    }

    @Test(priority = 4)
    public void testPasswordVisibilityToggle() {
        loginPage.enterPassword("dummyPass");
        loginPage.togglePasswordVisibility();


        WebElement passwordField = driver.findElement(By.id("formPassword"));
        String fieldType = passwordField.getAttribute("type");

        Assert.assertNotNull(fieldType);
        boolean isTypeCorrect = fieldType.equals("text") || fieldType.equals("password-visible");


        Assert.assertTrue(isTypeCorrect, "Password field type was neither 'text' nor 'password-visible'. Actual type was: " + fieldType);
    }

    @Test(priority = 3)
    public void testLoginButtonEnabled() {
        loginPage.enterEmail("test@abc.com");
        loginPage.enterPassword("123456");

        wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.elementToBeClickable(By.className("login-button")));

        Assert.assertTrue(loginPage.isLoginButtonEnabled(), "Login button should be enabled after entering credentials.");
    }

    @Test(priority = 4)
    public void testFieldsAcceptText() {
        loginPage.enterEmail("demo@example.com");
        loginPage.enterPassword("Demo1234");

        WebElement emailField = driver.findElement(By.id("formEmail"));
        WebElement passwordField = driver.findElement(By.id("formPassword"));

        Assert.assertEquals(emailField.getAttribute("value"), "demo@example.com", "Email field did not accept input.");
        Assert.assertEquals(passwordField.getAttribute("value"), "Demo1234", "Password field did not accept input.");
    }



}
