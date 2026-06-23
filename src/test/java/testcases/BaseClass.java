package testcases;

import org.apache.commons.io.FileUtils;
import org.apache.commons.lang3.RandomStringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;

//Parent class of all test cases like having BasePage for PageObject class for constructor reusability
public class BaseClass {
    public static WebDriver driver;
    public Logger logger;
    public  Properties property;
    @BeforeClass(groups = {"Master","regression","sanity"})
    @Parameters({"os","browser"})
    public void setUp(String os,String br) throws IOException {
        //loading config.properties file
        FileReader file=new FileReader("./src/test/resources/config.properties");

        property=new Properties();
        property.load(file);
        //run time it should take class dynamically -> use this keyword with getClass() to get classname to that test logs will be added
        logger= LogManager.getLogger(this.getClass());//this will automatically get the xml file
        switch (br.toLowerCase()){
            case "chrome":
                driver=new ChromeDriver();
                break;
            case "edge":
                driver=new EdgeDriver();
                break;
            default:
                System.out.println("Invalid browser");
                return;//exits from entire execution
        }
        driver.manage().deleteAllCookies();//will delete all the cookies
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get(property.getProperty("appURL2"));
        driver.manage().window().maximize();
        //LOAD LOG4J2.XML FILE WHICH WILL READ THE CONFIGURATION FROM XML FILE
        //GENERATION OF LOGS IS COMMON ACTIVITY SO ADDED IN BASE CLASS

    }
    @AfterClass(groups = {"sanity","regression","Master"})
    public void tearDown(){
        driver.quit();
    }
    //JAVA METHOD TO GENERATE THE RANDOM DATA FOR EACH TEST CASE
    public String randomString(){
        String generatedString= RandomStringUtils.randomAlphabetic(5);
        return generatedString;
    }
    public String randomNumber(){
        String generatedNumber=RandomStringUtils.randomNumeric(10);
        return generatedNumber;
    }
    public String randomAlphaNumeric(){
        String generatedString=RandomStringUtils.randomAlphabetic(5);
        String generatedNumber=RandomStringUtils.randomNumeric(10);

        return (generatedString+"@"+generatedNumber);
    }
    public String CaptureScreen(String tname) throws IOException {
        String timeStamp = new SimpleDateFormat("yyyyMMddhhmmss").format(new Date());

        TakesScreenshot takesScreenshot = (TakesScreenshot) driver;
        File sourceFile = takesScreenshot.getScreenshotAs(OutputType.FILE);

        String targetFilePath ="./screenshots/" + tname + timeStamp + ".png";
        File targetFile = new File(targetFilePath);
        FileUtils.copyFile(sourceFile,targetFile);
        return targetFilePath;
    }




}
