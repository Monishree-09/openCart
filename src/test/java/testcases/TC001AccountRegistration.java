package testcases;

import org.apache.commons.lang3.RandomStringUtils;
import org.testng.Assert;
import org.testng.annotations.Test;
import pageObjects.AccountRegistrationPage;
import pageObjects.Homepage;

import java.time.Duration;

public class TC001AccountRegistration extends BaseClass{

    @Test(groups = {"sanity","Master"})
    public void verify_account_registration(){
        logger.info("********** Starting TC001_AccountRegistrationTest*********");
        //Step 1: go to home page
        try{
            Homepage hp=new Homepage(driver);

        logger.info("********** Clicked on MyAccount Link *********");

        //Step 2:Click on My account link
        hp.clickMyAcc();
        //Step 3: Click on Register Link
        hp.clickRegister();
        //Register page will be shown
        AccountRegistrationPage regpage=new AccountRegistrationPage(driver);
        regpage.setFirstName(randomString().toUpperCase());
        regpage.setLastName(randomString().toUpperCase());
        regpage.setEmail(randomString()+"@gmail.com");
        String password=randomAlphaNumeric();
        regpage.setPassword(password);
        regpage.setConfirmPassword(password);
        regpage.setTelephone(randomNumber());
        regpage.setPolicyCheck();
        regpage.setButtonClick();
        String result=regpage.getMessage();
        if(result.equals("Your Account Has Been Created!!!")){
            Assert.assertTrue(true);
        }
        else{
            logger.error("Test failed");
            logger.debug("Error in test case");
            Assert.assertTrue(false);
        }}catch(Exception e){
            Assert.fail();
        }
    }


}
