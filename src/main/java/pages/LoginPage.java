package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import base.BaseTest;

public class LoginPage extends BaseTest{
	private By txtbx_email = By.xpath("//span[text()='Enter Email/Mobile number']");
	private By btn_close = By.xpath("//button[@role='button']");
	
	public void close_login_popup() {
		clickElement(btn_close);
		System.out.println("Testing done");
	}

}