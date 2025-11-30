package day12;

import org.openqa.selenium.By;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ShadowDOM {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "D:\\E Folder\\Softwares\\Selenium\\Driver\\chromedriver-win64\\chromedriver.exe");
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://testautomationpractice.blogspot.com/");
		
		WebElement shadowHost = driver.findElement(By.id("shadow_host"));
		SearchContext shadowRoot = shadowHost.getShadowRoot();
		WebElement edtText = shadowRoot.findElement(By.cssSelector("input[type='text']"));
		edtText.sendKeys("Hi there!!");
	}
}
