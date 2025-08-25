package seleniumPkg;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class browseUp {

	public static void main(String[] args) {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.get("https://tutorialsninja.com/demo/");
		// driver.get("https://omayo.blogspot.com/");
		driver.manage().window().maximize();

		JavascriptExecutor js = (JavascriptExecutor) driver;
		// Scroll down by 350 pixels
		// js.executeScript("window.scrollBy(0,9000)", "");
		// Scroll up by 350 pixels (negative value)
		//js.executeScript("window.scrollBy(0,-9000)", "");
		
		// Scroll to bottom
		js.executeScript("window.scrollTo(0, document.body.scrollHeight);");
		// Scroll to top
		//js.executeScript("window.scrollTo(0, 0);");
        
	}

}
