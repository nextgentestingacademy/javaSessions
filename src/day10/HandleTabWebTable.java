package day10;

import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandleTabWebTable {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "D:\\E Folder\\Softwares\\Selenium\\Driver\\chromedriver-win64\\chromedriver.exe");
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://testautomationpractice.blogspot.com/");

		WebElement tblStatic = driver.findElement(By.name("BookTable"));
		List<WebElement> rows = tblStatic.findElements(By.xpath(".//tbody/tr"));
		System.out.println("Row count: " + rows.size());
		
		List<WebElement> cols = tblStatic.findElements(By.xpath(".//tbody/tr/th"));
		System.out.println("Col count: " + cols.size());
		
		String strAuthor = tblStatic.findElement(By.xpath(".//tbody/tr[3]/td[4]")).getText();
		System.out.println("Author name at row 3 and col 2 is " + strAuthor);
		
		System.out.println("Oringal tab url: " + driver.getCurrentUrl());
		WebElement btnNewTab = driver.findElement(By.xpath("//button[text()='New Tab']"));
		
		String origHandle = driver.getWindowHandle();
		System.out.println("Original handle: " + origHandle);
		btnNewTab.click();
		
		Set<String> handles = driver.getWindowHandles();
		String newHandle = null;
		for(String h:handles) {
			if(!h.equals(origHandle)) {
				newHandle = h;
				break;
			}
		}
		
		driver.switchTo().window(newHandle);
		
		System.out.println("New tab url: " + driver.getCurrentUrl());
	}
}
