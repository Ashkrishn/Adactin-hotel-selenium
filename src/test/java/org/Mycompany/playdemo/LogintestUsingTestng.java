package org.Mycompany.playdemo;

import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class LogintestUsingTestng {
	Playwright playwright;
	Browser browser;
	BrowserContext browsercontext;
	Page page;
	

@BeforeTest
    public void createpageobject() {
	playwright = Playwright.create();
	browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(300));
	browsercontext = browser.newContext();
	page = browsercontext.newPage();
	}
	

@AfterTest
	public void closepageobject() {
		page.close();
		browsercontext.close();
		browser.close();
		playwright.close();
	}
	
@Test
     public void positiveLoginTest() {
	page.navigate("https://the-internet.herokuapp.com/login");
	page.getByLabel("Username").fill("tomsmith");
	page.getByLabel("Password").fill("SuperSecretPassword!");
	page.locator("//*[@id=\"login\"]/button/i").click();
	String actualurl = page.url();
	String expectedurl = "https://the-internet.herokuapp.com/secure";
	Assert.assertEquals(actualurl, expectedurl,"Test Failed");
	
}

	
	
	
}
