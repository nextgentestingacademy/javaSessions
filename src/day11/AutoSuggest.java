package day11;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AutoSuggest {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "D:\\E Folder\\Softwares\\Selenium\\Driver\\chromedriver-win64\\chromedriver.exe");
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.makemytrip.com/");
		String fromLoc = "London City Airport";
		
		Thread.sleep(5000);
		
		//Handle Login pop up
		try {
			WebElement btnLoginClose = driver.findElement(By.cssSelector(".commonModal__close"));
			btnLoginClose.click();
		}catch(Exception e) {
			System.out.println(e.getMessage());
		}
		
		//Handle Chatbot pop up
		try {
			WebElement btnBotClose = driver.findElement(By.xpath("//img[contains(@src,'close')]"));
			btnBotClose.click();
		}catch(Exception e) {
			System.out.println(e.getMessage());
		}
		
		Thread.sleep(2000);
		
		WebElement edtFrom = driver.findElement(By.id("fromCity"));
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].click();", edtFrom);
		Thread.sleep(2000);
		edtFrom.sendKeys("Lon");

		Thread.sleep(5000);
		
		WebElement autosuggFrom = driver.findElement(By.className("react-autosuggest__suggestions-list"));
		
		List<WebElement> autosuggOptions = autosuggFrom.findElements(By.tagName("li"));
		
		for(WebElement opt: autosuggOptions) {
			if(opt.getText().contains(fromLoc)) {
				js.executeScript("arguments[0].click();", opt);
				System.out.println("From location selected");
				break;
			}
		}
		System.out.println("Program execution completed");
	}
}