package Steps;

import drivers.DriverInstance;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;
import java.util.List;

public class AddToCartSteps extends DriverInstance {


    @Given("User should launch the url")
    public void userShouldLaunchTheUrl() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--remote-allow-origins=*");
        options.addArguments("--disable-notifications");
        options.addArguments("--start-maximized");
        driver.set(new ChromeDriver(options));
        wait = new WebDriverWait(browser(), Duration.ofSeconds(10));
        browser().get("https://naveenautomationlabs.com/opencart");
    }

    @Given("user shoukd login with valid credentials {string} and {string}")
    public void user_shoukd_login_with_valid_credentials_and(String username, String pwd) {
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[@title='My Account']"))).click();
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[text()='Login']"))).click();
        wait.until(ExpectedConditions.elementToBeClickable(By.id("input-email"))).click();
        wait.until(ExpectedConditions.elementToBeClickable(By.id("input-email"))).sendKeys(username);
        wait.until(ExpectedConditions.elementToBeClickable(By.id("input-password"))).click();
        wait.until(ExpectedConditions.elementToBeClickable(By.id("input-password"))).sendKeys(pwd);

    }

    @Given("user should navigate to the items\\/products page")
    public void user_should_navigate_to_the_items_products_page() {
        try {

            wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@value='Login']"))).click();
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//img[@title='naveenopencart']"))).isDisplayed();
            Thread.sleep(5000);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @When("User searches for {string}")
    public void user_searches_for(String string) {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@name='search']"))).click();
            wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@name='search']"))).sendKeys(string);
            wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[@class='input-group-btn']/button"))).click();
            Thread.sleep(3000);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @When("User adds the first item to the cart")
    public void user_adds_the_first_item_to_the_cart() {

        WebElement ele= wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h2[text()='Products meeting the search criteria']")));
        JavascriptExecutor js= (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true);",ele);
        List<WebElement> list = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("//div[contains(@class,'product-layout')]//div[@class='caption']/h4/a")));
        List<WebElement> list2 = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("//button[contains(@onclick,'cart.a')]")));

        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getText().trim().equals("MacBook Air")) {
                list2.get(i).click();
                break;
            }
        }
    }

    @Then("The item should be added to the cart successfully")
    public void the_item_should_be_added_to_the_cart_successfully() {
        String successMsg=wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("div.alert.alert-success"))).getText().replace("×", "")
                .replace("\n", "")
                .trim();
        Assert.assertEquals(successMsg,"Success: You have added MacBook Air to your shopping cart!","Success message is not matching");
        browser().quit();
    }
}
