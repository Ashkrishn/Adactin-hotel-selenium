package org.Mycompany.playdemo;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class LoginTest {

	public static void main(String[] args) {
		
		try(Playwright playwright = Playwright.create())
		{
	// Launch a new browser instance
	Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(300));
	
	// Create a browser context
	BrowserContext browsercontext = browser.newContext();
	
	// Create a new page
	Page page = browsercontext.newPage();
	
	// Navigate to the herokuapp login page
	page.navigate("https://the-internet.herokuapp.com/login");
	
	// Fill in the username and password fields without using locators
	page.getByLabel("Username").fill("tomsmith");
	
	//Fill in username using locators
	//page.locator("#username").fill("tomsmith");
	
	// Fill in the password field using label
	page.getByLabel("Password").fill("SuperSecretPassword!");
	
	// click the login button using  xpath locator
	page.locator("//*[@id=\"login\"]/button/i").click();
	
	// get the current URL after login
	String actualurl = page.url();
	
	//get the expected URL after login
	String expectedurl = "https://the-internet.herokuapp.com/secure";
	
	System.out.println("Actual URL: " + actualurl);
	System.out.println("Expected URL: " + expectedurl);
	
	//assertThat(page).hasURL(expectedurl);
	 assertThat(page).hasURL(expectedurl);
	System.out.println("Test Passed");
	
	
	
	
	
	
		}
		
		}

}
