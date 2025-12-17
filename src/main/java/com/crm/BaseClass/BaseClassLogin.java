 package com.crm.BaseClass;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.crm.FileUtility.Readfile;

@Test
public class BaseClassLogin {
        public static WebDriver driver=null;
    	 
        @BeforeClass
        public static void preCondition() throws IOException {
        	String browser=Readfile.propertiesFilString("browser");
        	String url=Readfile.propertiesFilString("url");
        	
            if(browser.equalsIgnoreCase("Chrome")) {
        	  driver=new ChromeDriver();
        	 
             }
            else if(browser.equalsIgnoreCase("Edge")) {
            	 driver=new EdgeDriver();
            	 
            }
            else if (browser.equalsIgnoreCase("firefox")) {
            	 driver=new FirefoxDriver();
            }
            else {
            	 driver=new ChromeDriver();
            }
            
            driver.manage().window().maximize();
            
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
    
            driver.get(url);
                   }
        
//@BeforeMethod
//public static void login() throws IOException {
//	
//	String username=Readfile.getData("username");
//	
//	String password=Readfile.getData("password");
//	
//	WebElement usernameTextField=driver.findElement(By.name("username"));
//	  
//	usernameTextField.sendKeys(username);
//         
//	WebElement passwordTextField = driver.findElement(By.name("password"));
//         
//    passwordTextField.sendKeys(password);
//       
//      driver.findElement(By.cssSelector("button[type='submit']")).click();
//}

//@AfterMethod
//public static void logOut() {
//
//	driver.findElement(By.xpath("//span[@class='oxd-userdropdown-tab']")).click();
//
//	 driver.findElement(By.xpath("//ul[@class='oxd-dropdown-menu']/li[4]/a")).click();
//	
//	  
//  }
	
@AfterClass
public static void postCondition()
 {
   driver.close();	
 }
 
}