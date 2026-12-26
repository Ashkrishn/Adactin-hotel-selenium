package org.Mycompany.playdemo;

import static org.testng.Assert.assertEquals;

import java.io.File;
import org.openqa.selenium.io.FileHandler;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class AdactinHotel {
	
	WebDriver driver;
	
@BeforeTest
	public void setup()
	{
		driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
	}

@ Test(priority = 1) //login page 
	public void TestAdactinHotel() throws InterruptedException {
		
		driver.get("https://adactinhotelapp.com/");
		
		driver.findElement(By.name("username")).sendKeys("ashwinkrishna29761@gmail.com");
		
		driver.findElement(By.name("password")).sendKeys("Ashwin@2001");
		
		driver.findElement(By.name("login")).click();
		
		Thread.sleep(3000);
		
	}

@ Test(priority = 2) //search hotel page
	public void TestSearchHotel() throws InterruptedException {
		
		Select location = new Select(driver.findElement(By.name("location")));
		location.selectByVisibleText("Sydney");
		
		Select hotels = new Select(driver.findElement(By.name("hotels")));
		hotels.selectByVisibleText("Hotel Creek");
		
		Select roomtype = new Select(driver.findElement(By.name("room_type")));
		roomtype.selectByVisibleText("Standard");
		
		Select roomnos = new Select(driver.findElement(By.name("room_nos")));
		roomnos.selectByVisibleText("1 - One");
		
		driver.findElement(By.name("datepick_in")).sendKeys("25/12/2026");
		
		driver.findElement(By.name("datepick_out")).sendKeys("28/12/2026");
		
		Select adultroom = new Select(driver.findElement(By.name("adult_room")));
		adultroom.selectByVisibleText("1 - One");
		
		Select childroom = new Select(driver.findElement(By.name("child_room")));
		childroom.selectByVisibleText("1 - One");
		
		driver.findElement(By.name("Submit")).click();
		
		Thread.sleep(3000);
}
		
@Test(priority = 3)      //select hotel page
public void TestSelectHotel() throws InterruptedException {
		
		driver.findElement(By.name("radiobutton_0")).click();
		
		driver.findElement(By.name("continue")).click();
		
		Thread.sleep(3000);
}
		

		
@Test(priority = 4)      //book hotel page
public void TestBookHotel() throws InterruptedException {
	
		driver.findElement(By.name("first_name")).sendKeys("Ashwin");
		
		driver.findElement(By.name("last_name")).sendKeys("Krishna");
		
		driver.findElement(By.id("address")).sendKeys("Chennai");
		
		driver.findElement(By.name("cc_num")).sendKeys("1234567812345678");
		
		Select cctype = new Select(driver.findElement(By.name("cc_type")));
		cctype.selectByVisibleText("VISA");
		
		Select expmonth = new Select(driver.findElement(By.name("cc_exp_month")));
		expmonth.selectByVisibleText("January");
		
		Select expyear = new Select(driver.findElement(By.name("cc_exp_year")));
		expyear.selectByVisibleText("2027");
		
		driver.findElement(By.name("cc_cvv")).sendKeys("123");
		
		driver.findElement(By.name("book_now")).click();
		
		Thread.sleep(5000);
}

@Test(priority = 5)      //booking confirmation page
public void TestBookingConfirmation() throws InterruptedException {
	
	String actualurl = driver.getCurrentUrl();
	String expectedurl = "https://adactinhotelapp.com/BookingConfirm.php";
	assertEquals(actualurl, expectedurl);
	driver.findElement(By.name("my_itinerary")).click();
	
	
	Thread.sleep(5000);
}

@Test(priority = 6)      // takes screenshot of booking confirmation page
public void TestBookingConfirmationScreenshot() throws InterruptedException, IOException {
	TakesScreenshot ts = (TakesScreenshot) driver;
	File src = ts.getScreenshotAs(OutputType.FILE);
	File dest = new File("./screenshots/BookingConfirmationScreenshot.png");
	dest.getParentFile().mkdirs(); // Create parent directories if they don't exist
	FileHandler.copy(src, dest);
	Thread.sleep(5000);
}

@Test (priority = 7)      //logout page
public void TestLogout() throws InterruptedException {
	driver.findElement(By.name("logout")).click();
	Thread.sleep(3000);
}

@AfterTest
	public void teardown()
	{
		driver.quit();
	}

}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

