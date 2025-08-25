package seleniumPkg;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class sendKeys {

	public static void main(String[] args) {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		// driver.get("https://tutorialsninja.com/demo/");
		driver.get("https://omayo.blogspot.com/");
		driver.manage().window().maximize();
		// Normal Send Keys
		WebElement userNfield = driver.findElement(By.name("userid"));
		userNfield.sendKeys("Mohamed");
		// Actions Send Keys
		Actions action=new Actions(driver);
		action.sendKeys(Keys.TAB).build().perform();
		WebElement userPfield = driver.findElement(By.name("pswrd"));
		userNfield.sendKeys("Sannoh");
		action.sendKeys(Keys.TAB).sendKeys(Keys.ENTER).build().perform();
	
		

	}

}
