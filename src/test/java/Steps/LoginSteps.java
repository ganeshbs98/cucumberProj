package Steps;

import drivers.DriverInstance;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;

public class LoginSteps extends DriverInstance {

    @Given("user clicks on the login link")
    public void userClicksOnTheLoginLink() {
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[@title='My Account']"))).click();
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[text()='Login']"))).click();
    }

    @When("User clicks the login button")
    public void userClicksTheLoginButton() {
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@value='Login']"))).click();
    }
    @Then("Login should be successfull and user should be navigated to the home page")
    public void loginShouldBeSuccessfullAndUserShouldBeNavigatedToTheHomePage() {
        try{
            Thread.sleep(4000);
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//img[@title='naveenopencart']"))).isDisplayed();
//            browser().quit();
        }catch (Exception e){
            e.printStackTrace();
        }

    }

    @When("Login should not be successfull and error message should be displayed")
    public void loginShouldNotBeSuccessfullAndErrorMessageShouldBeDisplayed() {
        String errorMsg=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[contains(@class,'alert-danger')]"))).getText().trim();
        Assert.assertEquals(errorMsg,"Warning: No match for E-Mail Address and/or Password.","Error message is not matching");
//        browser().quit();
    }
    @Given("user enters  username as {string}")
    public void userEntersUsernameAs(String username) {
        wait.until(ExpectedConditions.elementToBeClickable(By.id("input-email"))).click();
        wait.until(ExpectedConditions.elementToBeClickable(By.id("input-email"))).sendKeys(username);

    }
    @Given("user enters  password as {string}")
    public void userEntersPasswordAs(String pwd) {
        wait.until(ExpectedConditions.elementToBeClickable(By.id("input-password"))).click();
        wait.until(ExpectedConditions.elementToBeClickable(By.id("input-password"))).sendKeys(pwd);
    }


}
