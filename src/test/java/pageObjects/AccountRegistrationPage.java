package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AccountRegistrationPage extends BasePage{

    public AccountRegistrationPage(WebDriver driver){
        //Passing the driver to the parent class
        //initiating the driver
        super(driver);
    }
    //locators
    //Input fields in Account Register Page
    @FindBy(xpath="//input[@id='input-firstname']")
    WebElement txtFirstname;

    @FindBy(xpath="//input[@id='input-lastname']")
    WebElement txtLastname;

    @FindBy(xpath="//input[@id='input-email']")
    WebElement txtEmail;

    @FindBy(xpath="//input[@id='input-telephone']")
    WebElement txtTelephone;

    @FindBy(xpath="//input[@id='input-password']")
    WebElement txtPassword;

    @FindBy(xpath="//input[@id='input-confirm']")
    WebElement txtConfirmPassword;
    @FindBy(xpath="//input[@name='agree']")
    WebElement chkdPolicy;

    @FindBy(xpath="//input[@value='Continue']")
    WebElement btnContinue;

    @FindBy(xpath ="//h1[normalize-space()='Your Account Has Been Created!']")
    WebElement msgConfirmation;
    //action methods

    public void setFirstName(String fname){
        txtFirstname.sendKeys(fname);
    }
    public void setLastName(String lname){
        txtLastname.sendKeys(lname);
    }
    public void setEmail(String email){
        txtEmail.sendKeys(email);
    }
    public void setTelephone(String tel){
        txtTelephone.sendKeys(tel);
    }
    public void setPassword(String password){
        txtPassword.sendKeys(password);
    }
    public void setConfirmPassword(String password){
        txtConfirmPassword.sendKeys(password);
    }
    public void setPolicyCheck(){
        chkdPolicy.click();
    }
    public void setButtonClick(){
        btnContinue.click();

        //sol2
        //btnContinue.submit()
        //Sol3
        //Actions actions=new Actions(driver)
        //actions.moveToElement(btnContinue).click()
        //JavaScriptExecutor js=(JavascriptExecutor) driver;
        //js.executeScript("arguments[0].click()",btnContinue);

        //sol5
        //btnContinue.sendKeys(Keys.RETURN)
    }
    //Based on this Validation will be done in test case methods in Test case package
    public String getMessage(){
        try{
            return (msgConfirmation.getText());
        }catch(Exception e){
            return e.getMessage();
        }
    }

}
