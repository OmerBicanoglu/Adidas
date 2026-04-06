package com.omer.adidas.Page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;



public class HomePage {

    private WebDriver driver;

    public HomePage(WebDriver driver){

        this.driver = driver;
        PageFactory.initElements(driver,this);

    }

    //Locations
    @FindBy(linkText = "Laptops")
    public WebElement laptopsLink;

    @FindBy(id = "cartur")
    public WebElement cartLink;

    @FindBy(id = "nava")
    public WebElement homeLogo; // Product Store logosu

    //Actions
    public void open(){
        driver.get("https://www.demoblaze.com/index.html");
    }

    public void clickLaptops(){
        laptopsLink.click();
    }
    public void goToCart(){
        cartLink.click();
    }
    public void goHome(){homeLogo.click();}

    // Ürün listesinde isimle ürüne tıkla (örn: "Sony vaio i5")
    public void openProduct(String productName){
        driver.findElement(By.linkText(productName)).click();
    }

    // Açılmış ürün sayfasında "Add to cart" butonuna tıkla
    public void addCurrentProductToCart(){
        driver.findElement(By.linkText("Add to cart")).click();
    }

}
