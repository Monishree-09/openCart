package testcases;

import junit.framework.Assert;
import lombok.Data;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pageObjects.Homepage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import utilities.Dataprovider;

import java.io.IOException;

public class LoginTest extends BaseClass{


    //GROUPING TEST CASES
    @Test(groups = {"regression","Master"})
    public void testLogin(){

        logger.info("Test Case started");
        try {
            Homepage hp = new Homepage(driver);

            logger.info("Click on My Account page");
            hp.clickMyAcc();
            logger.info("Click on Login page");
            hp.clickLogin();
            LoginPage login = new LoginPage(driver);
            login.setEmail(property.getProperty("email"));//coming from properties file
            login.setPassword(property.getProperty("password"));
            login.clickLogin();
            MyAccountPage accountpage = new MyAccountPage(driver);
            boolean targetPage = accountpage.isMyAccountPageExists();
            Assert.assertTrue(targetPage);
        }catch (Exception e){
            Assert.fail();
        }


    }
}
