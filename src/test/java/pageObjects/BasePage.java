package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;


//REUSABLE COMPONENT OF ALL PAGE OBJECT CLASSES
public class BasePage {
    WebDriver driver;

    //reusable component of all Page Object classes
    public BasePage(WebDriver driver){
        this.driver=driver;
        PageFactory.initElements(driver,this);
    }

}
