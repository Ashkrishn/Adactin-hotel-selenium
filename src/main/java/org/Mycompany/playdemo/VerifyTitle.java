package org.Mycompany.playdemo;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class VerifyTitle {

	public static void main(String[] args) {
		
	try(Playwright playwright = Playwright.create())
			{
		// Launch a new browser instance
		Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(300));
		
		// Create a browser context
		BrowserContext browsercontext = browser.newContext();
		
		// Create a new page
		Page page = browsercontext.newPage();
		
		// Navigate to the google.com
		page.navigate("https://www.google.com");
		
		
		// Get the title of the page
		String actualtitle = page.title();
		
		 String expectedTitle = "Google";
		 if(actualtitle.equals(expectedTitle)) {
			 System.out.println("Test Passed");
		 }
		 else {
			 System.out.println("Test Failed");
		 }
			}
	
	
		// page.close();
		 //browsercontext.close();
		 //browser.close();
		 //playwright.close();
		 
	}

}
