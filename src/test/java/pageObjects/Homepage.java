package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

//Page Object class
public class Homepage extends BasePage{

    //constructor
    public Homepage(WebDriver driver){
        //Instead of creating pageFactory in each page object class we can extend that from this base page class by passing the driver from our class
        super(driver);
    }
    //locators
    @FindBy(xpath="//a[normalize-space()='Register']")
    WebElement registerLink;
    @FindBy(xpath = "//a[normalize-space()='My Account']")
    WebElement myaccountLink;
    @FindBy(xpath = "//a[normalize-space()='Login']") WebElement LoginLink;

    public void clickMyAcc(){
        myaccountLink.click();
    }
    public void clickRegister(){
        registerLink.click();
    }
    public void clickLogin(){
        LoginLink.click();
    }



}
