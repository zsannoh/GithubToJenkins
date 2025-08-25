package seleniumPkg;

import java.awt.event.ActionEvent;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class moveToElement {

	public static void main(String[] args) {

			WebDriverManager.chromedriver().setup();
			WebDriver driver = new ChromeDriver();
		//	driver.get("https://tutorialsninja.com/demo/");
			driver.get("https://omayo.blogspot.com/");
			driver.manage().window().maximize();
			
			WebElement blogs = driver.findElement(By.id("blogsmenu"));
			
			Actions action=new Actions(driver);
			
			action.moveToElement(blogs).build().perform();
	}

}
