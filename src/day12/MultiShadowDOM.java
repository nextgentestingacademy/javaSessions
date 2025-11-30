package day12;

import org.openqa.selenium.By;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class MultiShadowDOM {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "D:\\E Folder\\Softwares\\Selenium\\Driver\\chromedriver-win64\\chromedriver.exe");
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://testautomationpractice.blogspot.com/");
		
		WebElement outerShadowHost = driver.findElement(By.id("shadow_host"));
		SearchContext outerShadowRoot = outerShadowHost.getShadowRoot();
		
		WebElement innerShadowHost = outerShadowRoot.findElement(By.id("nested_shadow_host"));
		SearchContext innerShadowRoot = innerShadowHost.getShadowRoot();
		
		System.out.println(innerShadowRoot.findElement(By.id("nested_shadow_content")).isDisplayed());
		
	}
}
