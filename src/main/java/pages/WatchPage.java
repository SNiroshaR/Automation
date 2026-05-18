package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import base.BaseTest;

public class WatchPage extends BaseTest {

    private By searchtext =
        By.xpath("//input[@placeholder='Search for Products, Brands and More']");

    private By watchClick =
        By.xpath("(//a[contains(@href,'/p/')])[1]");
    
    private By getPrice =
    		By.xpath("(//*[contains(text(),'₹')])[1]");
    private By addToCart =
    		By.xpath("//div[text()='Add to cart']");
    
    private By goTocart_btn = By.xpath("//*[contains(text(),'Go to cart')]");

    public void searchWatch() {

        enterText(searchtext, "watch");
    }

    public void selectWatch() {

        clickElement(watchClick);

        // IMPORTANT: switch tab here
        for (String win : driver.getWindowHandles()) { 
            driver.switchTo().window(win);
        }
    }

    public String addToCart() {

        String ProductPrice = "";

        try {

            wait.until(ExpectedConditions.presenceOfElementLocated(addToCart));

           // wait.until(ExpectedConditions.elementToBeClickable(addToCart));

            WebElement priceElement =
            	    wait.until(ExpectedConditions.presenceOfElementLocated(getPrice));

            	String productPrice =
            	    priceElement.getText();

            	System.out.println(productPrice);

            System.out.println(ProductPrice);

            try {
				WebElement addBtn =
					    wait.until(ExpectedConditions.elementToBeClickable(addToCart));

					addBtn.click();
			} catch (Exception e) {
				driver.navigate().refresh();
			clickElement(addToCart);
			System.out.println("working");
				
			}

            System.out.println("Product added to cart successfully");

            wait.until(ExpectedConditions.elementToBeClickable(goTocart_btn));

            driver.findElement(goTocart_btn).click();

            System.out.println("Cart page is opened successfully");

        } catch (Exception e) {
          
            System.out.println("Get message" + e.getMessage());
        }

        return ProductPrice;
    }
}