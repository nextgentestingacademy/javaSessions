package assignments;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebElement;

	public class NestedShadowDOM {
	    public static void main(String[] args) throws InterruptedException {

	        WebDriver driver = new ChromeDriver();
	        driver.get("https://books-pwakit.appspot.com/");

	      //This Element is inside single shadow DOM.
	        Thread.sleep(1000);
	        SearchContext shadow = driver.findElement(By.cssSelector("book-app[apptitle='BOOKS']")).getShadowRoot();
	        Thread.sleep(1000);
	        shadow.findElement(By.cssSelector("#input")).sendKeys("The Atomic Habits");
	        
	        driver.quit();
	    }
	}

