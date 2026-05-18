package pages;

import org.openqa.selenium.By;

import base.BaseTest;

public class CartPage extends BaseTest {

    private By getcartprice =
        By.xpath("//*[contains(text(),'₹')]");

    public String getCartPrice() {

        return driver.findElement(getcartprice).getText();
    }
}