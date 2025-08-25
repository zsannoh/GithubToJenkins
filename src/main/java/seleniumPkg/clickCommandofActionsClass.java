package seleniumPkg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class clickCommandofActionsClass {

	public static void main(String[] args) {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		// driver.get("https://tutorialsninja.com/demo/");
		driver.get("https://omayo.blogspot.com/");
		driver.manage().window().maximize();

		WebElement click = driver.findElement(By.id("alert1"));

		Actions action = new Actions(driver);

		action.moveToElement(click).click().build().perform();

	}

}
