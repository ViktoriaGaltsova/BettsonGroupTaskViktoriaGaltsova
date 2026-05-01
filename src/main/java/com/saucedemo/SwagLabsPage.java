package com.saucedemo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.NoSuchElementException;

import java.util.List;

public class SwagLabsPage {
    WebDriver driver;
    public SwagLabsPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(id = "user-name")
    WebElement usernameField;

    @FindBy(id="password")
    WebElement passwordField;

    @FindBy(id="login-button")
    WebElement loginButton;

    @FindBy(className = "btn_inventory")
    List<WebElement> addToCartButtons;

    @FindBy(id="shopping_cart_container")
    WebElement cartContainer;

    @FindBy(xpath="//div[@class='error-message-container error']")
    WebElement errorMessageElement;

    @FindBy(className = "cart_item")
    List<WebElement> cartItems;

    @FindBy (id="add-to-cart-sauce-labs-backpack")
    WebElement addToCartButton;

    @FindBy(id = "first-name")
    WebElement firstNameField;

    @FindBy(id = "last-name")
    WebElement lastNameField;

    @FindBy(id = "postal-code")
    WebElement zipCodeField;

    @FindBy(id = "checkout")
    WebElement checkoutButton;

    @FindBy(id = "continue")
    WebElement continueButton;

    @FindBy(id = "finish")
    WebElement finishButton;

    @FindBy(className = "complete-header")
    WebElement orderConfirmationElement;

    @FindBy (id= "remove-sauce-labs-backpack")
    WebElement removeButton;


    public void enterUsername(String text) {
        usernameField.clear();
        usernameField.sendKeys(text);
    }
    public void enterPassword(String text) {
        passwordField.clear();
        passwordField.sendKeys(text);
    }

    public void clickLoginButton() {
        loginButton.click();
    }

    public void clickAddToCartByIndex(int index) {
        addToCartButtons.get(index).click();
    }

    public void clickCartContainer() {
        cartContainer.click();
    }


    public boolean isCartBadgeDisplayed() {
        try {
            WebElement badge = driver.findElement(By.className("shopping_cart_badge"));
            return badge.isDisplayed();
        } catch (NoSuchElementException e) {
            return false;
        }
    }
    public boolean isAddToCartButtonDisplayed() {
        return addToCartButton.isDisplayed();
    }

    public void enterFirstName(String value) {
        firstNameField.clear();
        firstNameField.sendKeys(value);
    }

    public void enterLastName(String value) {
        lastNameField.clear();
        lastNameField.sendKeys(value);
    }

    public void enterZipCode(String value) {
        zipCodeField.clear();
        zipCodeField.sendKeys(value);
    }

    public void clickCheckoutButton() {
        checkoutButton.click();
    }

    public void clickContinueButton() {
        continueButton.click();
    }

    public void clickFinishButton() {
        finishButton.click();
    }

    public String getErrorMessage() {
        return errorMessageElement.getText();
    }

    public String getOrderConfirmationMessage() {
        return orderConfirmationElement.getText();
    }

    public int getCartItemCount() {
        return cartItems.size();
    }

    public void clickRemoveButton() {
        removeButton.click();
    }


}
