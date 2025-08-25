package seleniumPkg;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class keyDownAndkeyUp {

	public static void main(String[] args) {
			WebDriverManager.chromedriver().setup();
			WebDriver driver = new ChromeDriver();
		//	driver.get("https://tutorialsninja.com/demo/");
		//	driver.get("https://omayo.blogspot.com/");
			driver.get("https://www.njconsumeraffairs.gov/Pages/Contact.aspx");
			driver.manage().window().maximize();
			//https://www.njconsumeraffairs.gov/Pages/Contact.aspx
			
			WebElement press = driver.findElement(By.xpath(""));
			
			Actions action=new Actions(driver);
			
			action.moveToElement(press).keyDown(Keys.CONTROL).keyUp(Keys.CONTROL).build().perform();

	}

}
