package com.omer.adidas.Page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CartPage {

    private WebDriver driver;

    public CartPage(WebDriver driver){                    /// Bu bir constructor, Testten driver alır
        this.driver = driver;                            /// Driver’ı page içine kaydeder
        PageFactory.initElements(driver, this);    /// Bütün @FindBy elementlerini aktif hale getirir
    }

    @FindBy( id = "totalp")
    public WebElement totalPrice;

    @FindBy(xpath = "//button[text()='Place Order']")
    public WebElement placeOrderButton;

    // Place order model elemanlari

    @FindBy(id="name")
    public WebElement nameInput;

    @FindBy(id="country")
    public WebElement countryInput;

    @FindBy(id="city")
    public WebElement cityInput;

    @FindBy(id="card")
    public WebElement cartInput;

    @FindBy(id="month")
    public WebElement monthInput;

    @FindBy(id="year")
    public WebElement yearInput;



}
