package day11;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebTablePagination {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "D:\\E Folder\\Softwares\\Selenium\\Driver\\chromedriver-win64\\chromedriver.exe");
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://testautomationpractice.blogspot.com/");

		
		WebElement lnkPagination = driver.findElement(By.id("pagination"));
		List<WebElement> lstPage = lnkPagination.findElements(By.tagName("li")); 
		
		WebElement tblPagination = driver.findElement(By.id("productTable"));
		List<WebElement> rows = tblPagination.findElements(By.xpath(".//tbody/tr"));
		System.out.println("Row count: " + rows.size());
		
		List<WebElement> cols = tblPagination.findElements(By.xpath(".//tbody/tr[1]/td"));
		System.out.println("Col count: " + cols.size());
		
		String expName = "Men's Jacket";
		String actName = "";
		boolean prodSelected = false;
		
		for(int j=1;j<=lstPage.size()-1;j++) {
			lstPage.get(j).click();
			
			for(int i=1;i<=rows.size();i++) {
				actName = tblPagination.findElement(By.xpath(".//tbody/tr[" +i+ "]/td[2]")).getText();
				if(actName.equalsIgnoreCase(expName)) {
					tblPagination.findElement(By.xpath(".//tbody/tr[" +i+ "]/td[4]/input")).click();
					System.out.println("Product selected");
					prodSelected = true;
					break;
				}
			}
			if(prodSelected) {
				break;
			}
		}
		
		if(!prodSelected) {
			System.out.println("Product not available");
		}
		System.out.println("Program execution completed");
		
	}

}
