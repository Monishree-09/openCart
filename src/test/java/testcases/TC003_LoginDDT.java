package testcases;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pageObjects.AccountRegistrationPage;
import pageObjects.Homepage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import utilities.Dataprovider;

/*Data is valid - login success - test pass - logout
Data is valid -- login failed - test fail

Data is invalid - login success - test fail - logout
Data is invalid -- login failed - test pass**/
//CREATION OF DATA DRIVEN TEST CASE
public class TC003_LoginDDT extends BaseClass{


    @Test(dataProvider = "LoginData", dataProviderClass = Dataprovider.class,groups = "datadriven")
    public void loginTest(String email,String password,String exp) {
        logger.info("Starting TC003_LoginTest");
        try {
            Homepage hp = new Homepage(driver);
            hp.clickMyAcc();
            hp.clickLogin();

            LoginPage login = new LoginPage(driver);
            login.setEmail(email);
            login.setPassword(password);
            login.clickLogin();

            MyAccountPage account = new MyAccountPage(driver);
            boolean result = account.isMyAccountPageExists();

            //Validation with exp variable to check the test cases
            if (exp.equalsIgnoreCase("valid")) {
                if (result == true) {
                    account.clickLogout();
                    Assert.assertTrue(true);
                } else {
                    Assert.fail();
                }
            }
            if (exp.equalsIgnoreCase("invalid")) {
                if (result == true) {
                    account.clickLogout();
                    Assert.assertTrue(false);
                } else {
                    Assert.assertTrue(true);
                }
            }
        }catch (Exception e){
            Assert.fail();
        }
        logger.info("***Finished TC003_LoginDDT***");


    }

}
