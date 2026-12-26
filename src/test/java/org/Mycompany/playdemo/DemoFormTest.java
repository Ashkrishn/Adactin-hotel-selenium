package org.Mycompany.playdemo;

import java.nio.file.Paths;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.options.SelectOption;

public class DemoFormTest {

	public static void main(String[] args) {
		
		try 
		(Playwright playwright = Playwright.create()){
		Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(300));
		BrowserContext browsercontext = browser.newContext();
		Page page = browsercontext.newPage();
		
		page.navigate("https://qavbox.github.io/demo/signup/");
		page.locator("#username").fill("John");
		page.locator("#email").fill("ashwin@gmail.com");
		page.locator("#tel").fill("123456789");
		
		page.locator("input[type='file']").setInputFiles(Paths.get("/Users/ashwin/Downloads/Ashwinkrishna_Resume_Cricut_SQA.docx"));
		System.out.println("File uploaded successfully");
		
		Locator gender = page.locator("select").nth(0);
		gender.selectOption( new SelectOption().setLabel("Male"));
		
		Locator exp = page.locator("input[type='radio']");
		exp.nth(4).check();
		System.out.println("Experience selected is: " + exp.nth(4).isChecked());
		
		Locator skills = page.locator("input[type='checkbox']");
		System.out.println("total checkboxes are" +skills.count());
		for(int i=0; i<skills.count(); i++) {
			skills.nth(i).check();
		System.out.println("Checkbox selected is: " + skills.nth(i).isChecked());
		}
		
		page.locator("#tools").selectOption("cypress");
		
		page.locator("#submit").click();
		
		
		
		
		}
		
	}

}
