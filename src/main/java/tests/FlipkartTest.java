package tests;

import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.CartPage;
import pages.LoginPage;
import pages.WatchPage;

public class FlipkartTest extends BaseTest {
	LoginPage login;
	BaseTest base;
	WatchPage watch;
	CartPage cart;
	@BeforeSuite
	public void setup() {
		 base = new BaseTest();
         watch = new WatchPage();
         cart = new CartPage();
}
       @Test
    	public void testCase01() {
    	    // your test logic here

        base.openBrowser("chrome");
        base.navigateTo("https://www.flipkart.com/");

        LoginPage login = new LoginPage();
        login.close_login_popup();
    	}
    	@Test
    	public void testCase02() {

        watch.searchWatch();

        System.out.println("Watch searched successfully");
    	}
    	@Test
    	public void testCase03() {
        watch.selectWatch();

        String productPrice =
            watch.addToCart();


        String cartPrice =
            cart.getCartPrice();
   	}
//  	@Test
//   	public void testCase04() {
//       base.comparingPrice(productPrice, cartPrice);
//    }
}