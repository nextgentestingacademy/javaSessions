package day7;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Clr_GetText_Attr_DrpDown {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "D:\\E Folder\\Softwares\\Selenium\\Driver\\chromedriver-win64\\chromedriver.exe");
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://testautomationpractice.blogspot.com/");

		WebElement edtUsername = driver.findElement(By.id("name"));
		edtUsername.clear();
		edtUsername.sendKeys("Vishakha");
		System.out.println("Placeholder value: " + edtUsername.getAttribute("placeholder"));
		System.out.println(driver.findElement(By.xpath("(//span)[1]")).getText());
		
		//Handling dropdowns
		Select drpCountry = new Select (driver.findElement(By.id("country")));
		drpCountry.selectByValue("france");
		System.out.println("Selected using Value: France");
		drpCountry.selectByIndex(0);
		System.out.println("Selected using Index: United States");
		drpCountry.selectByContainsVisibleText("China");
		System.out.println("Selected using Partial Visible Text: China");
		
		//Handling multi-select dropdowns
		Select drpAnimals = new Select (driver.findElement(By.id("animals")));
		drpAnimals.selectByIndex(0);
		drpAnimals.selectByIndex(1);
		drpAnimals.selectByIndex(2);
		System.out.println("First selected option is: " + drpAnimals.getFirstSelectedOption().getText());
		drpAnimals.deselectAll();
	}
}