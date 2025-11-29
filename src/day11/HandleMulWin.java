package day11;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandleMulWin {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "D:\\E Folder\\Softwares\\Selenium\\Driver\\chromedriver-win64\\chromedriver.exe");
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://testautomationpractice.blogspot.com/");
		String origHandle = driver.getWindowHandle();
		WebElement btnPopUp = driver.findElement(By.id("PopUp"));
		btnPopUp.click();
		Thread.sleep(2000);
		
		Set<String> winHandle = driver.getWindowHandles();
		
		for(String hd: winHandle) {
			if(!hd.equalsIgnoreCase(origHandle)) {
				driver.switchTo().window(hd);
				driver.manage().window().maximize();
				
				if(driver.getTitle().contains("Selenium")) {
					driver.findElement(By.xpath("//a[contains(text(),'Register now!')]")).click();
					System.out.println("Closing Browser: " + driver.getTitle());
					driver.close();
				}else if(driver.getTitle().contains("Playwright")) {
					driver.findElement(By.xpath("//a[contains(text(),'Get started')]")).click();
					System.out.println("Closing Browser: " + driver.getTitle());
					driver.close();
				}
			}
		}
		System.out.println("Handled multiple browser windows");
	}
}