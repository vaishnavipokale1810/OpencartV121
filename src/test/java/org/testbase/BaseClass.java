package org.testbase;

import org.apache.commons.lang3.RandomStringUtils;

import org.apache.logging.log4j.internal.LogManagerStatus;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;


public class BaseClass {

    //Baseclass contains the reusable methods,whatever is required for all the test cases
    //BaseClass is the parent of all the test case classes

    public static WebDriver driver;
    public Logger logger;//for Log4j
    public Properties p;

    @BeforeClass(groups = {"Sanity","Regression","Master","Datadriven"})// it will execute only once so beforeclass
    @Parameters({"os", "browser"})
    public void setup(@Optional String os, @Optional String browser) throws IOException {

        //Loading config.properties file
        FileReader fileReader = new FileReader("./src//test//resources//config.properties");
        p =new Properties();
        p.load(fileReader);


        logger =LogManager.getLogger(this.getClass());  //log4j2

        switch (browser.toLowerCase()){
            case "chrome" :  driver = new ChromeDriver(); break;
            case "edge"   :  driver = new EdgeDriver(); break;
            case "firefox"   :  driver = new FirefoxDriver(); break;
            default:
                System.out.println("Invalid browser name");
                return;
        }
        driver.manage().deleteAllCookies();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get(p.getProperty("appURL")); //reading URL from properties file
        driver.manage().window().maximize();

    }

    @AfterClass(groups = {"Sanity","Regression","Master","Datadriven"}) // it will execute only once
    public void tearDown() {
       driver.quit();

    }

    public String randomString() {
        String generatedstring = RandomStringUtils.randomAlphabetic(4);
        return generatedstring;

    }

    public String randomNumber() {
        String generatednumber = RandomStringUtils.randomNumeric(10);
        return generatednumber;

    }

    public String randomeAlphanumeric() {
        String generatedstring = RandomStringUtils.randomAlphabetic(3);
        String generatednumber = RandomStringUtils.randomNumeric(2);
        return (generatedstring + "@" + generatednumber);


    }

    public String captureScreen(String tname) throws IOException{
        String timeStamp = new SimpleDateFormat("yyyymmddhhmmss").format(new Date());

        TakesScreenshot takesScreenshot = (TakesScreenshot) driver;
        File sourceFile = takesScreenshot.getScreenshotAs(OutputType.FILE);

        String targetFilePath = System.getProperty("user.dir") +"\\screenshots"+tname +" "+timeStamp + ".png";
        File targetFile = new File(targetFilePath);

        sourceFile.renameTo(targetFile);
        return targetFilePath;
    }
}
