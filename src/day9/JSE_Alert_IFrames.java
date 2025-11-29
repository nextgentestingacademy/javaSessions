package day9;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class JSE_Alert_IFrames {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "D:\\E Folder\\Softwares\\Selenium\\Driver\\chromedriver-win64\\chromedriver.exe");
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://testautomationpractice.blogspot.com/");

		JavascriptExecutor js = (JavascriptExecutor) driver;
		WebElement btnStart = driver.findElement(By.name("start"));
		
		WebElement edtAddress = driver.findElement(By.id("textarea"));
		WebElement lnkErr503 = driver.findElement(By.linkText("Errorcode 503"));
		
		js.executeScript("arguments[0].click();", btnStart);
		js.executeScript("arguments[0].value='Girgaon, Mumbai';", edtAddress);
		js.executeScript("arguments[0].scrollIntoView(true);", lnkErr503);
		
		WebElement altSimple = driver.findElement(By.id("alertBtn"));
		altSimple.click();
		WebElement altConfirm = driver.findElement(By.id("confirmBtn"));
		altConfirm.click();
		
		WebElement altPrompt = driver.findElement(By.id("promptBtn"));
		altPrompt.click();
		
		Alert popup =driver.switchTo().alert();
		System.out.println(popup.getText());
		popup.sendKeys("Hello there!!");
		popup.accept();
		driver.switchTo().defaultContent();
		
		driver.get("https://qaplayground.dev/apps/iframe/");
		
		driver.switchTo().frame("frame1");
		driver.switchTo().frame("frame2");
		WebElement lnkClickMe = driver.findElement(By.xpath("//a[text()='Click Me']"));
		lnkClickMe.click();
		driver.switchTo().defaultContent();
		
		driver.findElement(By.xpath("//b[text()='View Test Suite']")).click();
	}
}