package day6;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.opentelemetry.exporter.logging.SystemOutLogRecordExporter;

public class BrowserCommands {

	public static void main(String[] args) {

		System.setProperty("webdriver.chrome.driver", "D:\\E Folder\\Softwares\\Selenium\\Driver\\chromedriver-win64\\chromedriver.exe");
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.google.com/");
		driver.manage().window().maximize();
		
		System.out.println("I am on this url: " + driver.getCurrentUrl());
		System.out.println("The title of this page is: " + driver.getTitle());
		
		driver.navigate().to("https://www.amazon.in/");
		System.out.println("I am on this url: " + driver.getCurrentUrl());
		System.out.println("The title of this page is: " + driver.getTitle());

		driver.navigate().back();
		System.out.println("I am on this url: " + driver.getCurrentUrl());
		System.out.println("The title of this page is: " + driver.getTitle());
		
		driver.navigate().forward();
		System.out.println("I am on this url: " + driver.getCurrentUrl());
		System.out.println("The title of this page is: " + driver.getTitle());
		
		driver.navigate().refresh();
		System.out.println("Refreshed the current page");
		
		driver.close();
		driver.quit();
	}
}