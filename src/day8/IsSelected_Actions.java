package day8;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class IsSelected_Actions {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "D:\\E Folder\\Softwares\\Selenium\\Driver\\chromedriver-win64\\chromedriver.exe");
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://testautomationpractice.blogspot.com/");
		
		WebElement rdGenderM = driver.findElement(By.id("male"));
		if(!rdGenderM.isSelected()) {
			rdGenderM.click();
			System.out.println("Gender Male is selected");
		}
		
		WebElement chkMonday = driver.findElement(By.id("monday"));
		if(!chkMonday.isSelected()) {
			chkMonday.click();
			System.out.println("Monday checkbox is checked");
		}
		
		//Actions class methods
		WebElement btnPointMe = driver.findElement(By.cssSelector(".dropbtn"));
		
		Actions act = new Actions(driver);
		//Move to Element
		act.moveToElement(btnPointMe).build().perform();
		WebElement lnkMobiles = driver.findElement(By.xpath("//a[text()='Mobiles']"));
		System.out.println("Mobile option is displayed: " + lnkMobiles.isDisplayed());
		lnkMobiles.click();
//		Double click
		WebElement btnCopyText = driver.findElement(By.xpath("//button[text()='Copy Text']"));
		act.doubleClick(btnCopyText).build().perform();
		System.out.println("Double clicked on CopyText: ");
		System.out.println(driver.findElement(By.id("field2")).getAttribute("value"));
		
		//Drag and Drop
		WebElement source = driver.findElement(By.id("draggable"));
		WebElement target = driver.findElement(By.id("droppable"));
		
		act.dragAndDrop(source, target).build().perform();
		System.out.println("Dragged and Dropped successfully");
		
		//Context click (Right click mouse button)
		act.contextClick(driver.findElement(By.name("start"))).build().perform();
		
		driver.findElement(By.id("singleFileInput")).sendKeys("C:\\Users\\Dell\\Pictures\\Screenshots\\SamplePhoto.png");
		
		driver.close();
		driver.quit();
	}
}