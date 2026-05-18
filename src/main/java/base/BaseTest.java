package base;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseTest {

  public  static WebDriver driver;
  public  static WebDriverWait wait;

    public void openBrowser(String browserName) {

        switch(browserName.toLowerCase()) {
        case "chrome":
        	driver=new ChromeDriver();
        break;
        case "edge":
        	driver=new EdgeDriver();
        break;	
        case "firefox":
        	driver=new FirefoxDriver();
        default:
        	throw new IllegalArgumentException("Invalid browser defined, Please use chrome,FF or Edge browsers");
        	
      }
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver,Duration.ofSeconds(20));       
        
        }
    
     public void navigateTo(String url) {

        driver.get(url);
    }
     public void clickElement(By element) {

    	      

    	            driver.findElement(element).click();
    
    	       }
     
     public void enterText(By element, String text) {
    	 
    	 try {
    		 
        wait.until(ExpectedConditions.elementToBeClickable(element));
        
    	 driver.findElement(element).sendKeys(text);
    	 
    	 driver.findElement(element).sendKeys(Keys.ENTER);
    	 
    	 }catch(Exception e) {
    		 
    		 System.out.println("unable to enter text"+e.getMessage());
    	 }
     }
     public void comparingPrice(String productPrice, String cartPrice) {

    	    if (productPrice.equals(cartPrice)) {

    	        System.out.println("Both prices are equal");

    	    } else {

    	        System.out.println("Prices are NOT equal");
    	    }
    	}
    	 }
  
