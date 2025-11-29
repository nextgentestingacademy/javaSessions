package day6;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ElementLocators {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "D:\\E Folder\\Softwares\\Selenium\\Driver\\chromedriver-win64\\chromedriver.exe");
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://testautomationpractice.blogspot.com/");
		
		//ID
		driver.findElement(By.id("name")).sendKeys("Vishakha");
		
		//Name
		driver.findElement(By.name("gender")).click();
		
		//Partial LinkText
		driver.findElement(By.partialLinkText("Playwright")).click();
		
		//LinkText
		driver.findElement(By.linkText("Home")).click();
		
		//TagName
		List<WebElement> lstLinks = driver.findElements(By.tagName("a"));
		
		for(WebElement a: lstLinks) {
			System.out.println(a.getText());
		}
		
		//ClassName
		driver.findElement(By.className("start")).click();
		
		//CSS Selector Examples
		//For ID syntax: #<value of ID attribute>
		driver.findElement(By.cssSelector("#name")).sendKeys("Jay");
		
		//<tagname>#<value of ID attribute>
		driver.findElement(By.cssSelector("input#name")).sendKeys("Sachin");
		
		//For Class syntax: .<value of class attribute>
		driver.findElement(By.cssSelector(".start")).click();
		
		//<tagname>.<value of class attribute>
		driver.findElement(By.cssSelector("input.start")).click();
		
		//[<attribute1 key>='<attribute1 value>'][<attribute2 key>='<attribute2 value>']
		driver.findElement(By.cssSelector("input[id='name'][placeholder='Enter Name']")).sendKeys("Kunal");
		
		//starts with
		driver.findElement(By.cssSelector("input[placeholder^='Enter E']")).sendKeys("nextgentestingacademy@gmail.com");
		
		//ends with
		driver.findElement(By.cssSelector("input[placeholder$='EMail']")).sendKeys("nextgentestingacademy@gmail.com");
		
		//contains
		driver.findElement(By.cssSelector("input[placeholder*='EMail']")).sendKeys("nextgentestingacademy@gmail.com");
		
		//XPath Examples
		//Absolute XPath
		driver.findElement(By.xpath("/html/body/div[4]/div[2]/div[2]/div[2]/div[2]/div[2]/div[2]/div/div[4]/div[1]/div/div/div[1]/div[1]/div/div/div/div/div[2]/div[1]/input[1]")).sendKeys("Ram");
		
		//Relative - attribute
		//<tagname>[@<attribute key>='<attribute value>']
		driver.findElement(By.xpath("//input[@id='email']")).sendKeys("vishakha.zalke@gmail.com");
		
		
		//<tagname>[@<attribute1 key>='<attribute1 value>' or @<attribute2 key>='<attribute2 value>']
		driver.findElement(By.xpath("//button[@name='start' or @name='stop']")).click();
		
		//<tagname>[@<attribute1 key>='<attribute1 value>' and @<attribute2 key>='<attribute2 value>']
		driver.findElement(By.xpath("//textarea[@id='textarea' and @class='form-control']")).click();
		
		//text exact match
		driver.findElement(By.xpath("//button[text()='START']")).click();
		
		//partial text match 
		driver.findElement(By.xpath("//button[contains(text(),'STAR')]")).click();
		
		//contains for partial matching of attribute value 
		driver.findElement(By.xpath("//button[contains(@class,'star')]")).click();
		
		//starts with
		driver.findElement(By.xpath("//button[starts-with(@class,'star')]")).click();
		
		//parent
		driver.findElement(By.xpath("//label[text()='Address:']/parent::*")).click();

		//following sibling
		driver.findElement(By.xpath("//label[text()='Address:']/following-sibling::textarea")).sendKeys("This is text aread");
		
		//ancestor
		driver.findElement(By.xpath("//label[text()='Address:']/ancestor::div")).click();
		
		//ancestor with indexing
		driver.findElement(By.xpath("(//label[text()='Address:']/ancestor::div)[20]")).click();
		
		//indexing
		driver.findElement(By.xpath("(//input[@class='form-control'])[3]")).sendKeys("9821205094");
	}
}