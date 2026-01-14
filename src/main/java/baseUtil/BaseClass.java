package baseUtil;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import pages.HomePage;

public class BaseClass {

	// WebDriver is a Selenium interface
	// 'driver' is a reference variable of WebDriver
	public WebDriver driver;
	public HomePage homePage;

	@BeforeMethod
	public void setUp() {

		// Tell Selenium where the ChromeDriver executable is located
		// This is an absolute path to chromedriver.exe
		// "webdriver.chrome.driver" is a fixed system key used by Selenium
		System.setProperty(
			"webdriver.chrome.driver",
//			"C:\\Users\\emonm\\eclipse-workspace\\com.enthrallit\\driver\\chromedriver.exe",
			"C:\\Users\\emonm\\eclipse-workspace\\com.en_it\\driver\\chromedriver.exe"
		);

		/*
		 * Why we create the driver in two steps:
		 * WebDriver driver;
		 * driver = new ChromeDriver();
		 *
		 * This allows us to switch to other browsers later, for example:
		 * driver = new FirefoxDriver();
		 */
		driver = new ChromeDriver();
		homePage = new HomePage(driver);

		// Maximizes the browser window
		driver.manage().window().maximize();

		// Deletes all browser cookies
		driver.manage().deleteAllCookies();

		// Opens the given URL in the browser
//		driver.get("https://portal.cms.gov/portal/");
		driver.get("https://enthrallit.com/");
		// Waits up to 20 seconds for the page to fully load
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(20));

		// Waits up to 20 seconds for each element to appear before throwing an error
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	}
	
	@AfterMethod
	public void tearUp() {
		// quit() method is used To close all the opened WebDriver instances
		driver.quit();
	}
	
}
