package steps;

import com.saucedemo.SwagLabsPage;
import io.cucumber.java.After;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;
import java.util.HashMap;

public class SwagLabsSteps {

    WebDriver driver;
    SwagLabsPage swagLabsPage;

    private ChromeOptions getChromeOptions() {
        ChromeOptions options = new ChromeOptions();

        options.addArguments("--guest");
        options.addArguments("--incognito");

        options.addArguments("--disable-features=PasswordLeakDetection");

        HashMap<String, Object> prefs = new HashMap<>();
        prefs.put("credentials_enable_service", false);
        prefs.put("profile.password_manager_enabled", false);
        prefs.put("profile.password_manager_leak_detection", false);

        options.setExperimentalOption("prefs", prefs);
        options.setExperimentalOption("excludeSwitches", new String[]{"enable-automation"});

        return options;
    }

    private void initDriver() {
        driver = new ChromeDriver(getChromeOptions());
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        swagLabsPage = new SwagLabsPage(driver);
    }


    @Given("I navigate to the SwagLabs page {string}")
    public void i_navigate_to_the_swaglabs_page(String url) {
        initDriver();
        driver.get(url);
    }

    @Given("I am logged into SwagLabs as a {string}" )
    public void i_am_logged_into_SwagLabs_as_a_a(String standard_user){
        initDriver();
        driver.get("https://www.saucedemo.com/");

        swagLabsPage.enterUsername(standard_user);
        swagLabsPage.enterPassword("secret_sauce");
        swagLabsPage.clickLoginButton();

        new Actions(driver).sendKeys(Keys.ESCAPE).perform();
    }

    @When("I click on {string} button for product number {int}")
    public void i_click_on_button_for_product_number(String buttonName, int productIndex) {
        if (buttonName.equalsIgnoreCase("add to cart")) {
            swagLabsPage.clickAddToCartByIndex(productIndex - 1);
        }
    }

    @And("I click on {string} button")
    public void i_click_on_button( String buttonName) {
        if (buttonName.equalsIgnoreCase("login")) {
            swagLabsPage.clickLoginButton();
            new Actions(driver).sendKeys(Keys.ESCAPE).perform();
        }else if (buttonName.equalsIgnoreCase("shopping cart")) {
            swagLabsPage.clickCartContainer();
        }else if (buttonName.equalsIgnoreCase("checkout")) {
            swagLabsPage.clickCheckoutButton();
        }
        else if (buttonName.equalsIgnoreCase("continue")) {
            swagLabsPage.clickContinueButton();
        }
        else if (buttonName.equalsIgnoreCase("finish")) {
            swagLabsPage.clickFinishButton();
        }
        else if (buttonName.equalsIgnoreCase("remove")) {
            swagLabsPage.clickRemoveButton();
        }
    }

    @And("I verify that {int} products are added to the shopping cart")
    public void i_verify_that_products_are_added_to_the_shopping_cart(int expectedCount) {
        int actualCount = swagLabsPage.getCartItemCount();
        Assert.assertEquals(actualCount, expectedCount, "Incorrect number of items in cart!");
    }

    @Then("I verify the message {string} is displayed")
    public void i_verify_the_message_is_displayed(String message) {
        String actualMessage;
        if (message.contains("Thank you")) {
            actualMessage = swagLabsPage.getOrderConfirmationMessage();
        } else {
            actualMessage = swagLabsPage.getErrorMessage();
        }

        Assert.assertEquals(actualMessage, message);
    }

    @And("I fill in {string} in the {string} field")
    public void i_fill_in_in_the_field(String value, String fieldName) {

        if (fieldName.equalsIgnoreCase("First name")) {
            swagLabsPage.enterFirstName(value);
        } else if (fieldName.equalsIgnoreCase("Last name")) {
            swagLabsPage.enterLastName(value);
        } else if (fieldName.equalsIgnoreCase("Zip/Postal Code")) {
            swagLabsPage.enterZipCode(value);
        }else if (fieldName.equalsIgnoreCase("Username")) {
            swagLabsPage.enterUsername(value);
        } else if  (fieldName.equalsIgnoreCase("Password")) {
            swagLabsPage.enterPassword(value);
        }

    }


    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
