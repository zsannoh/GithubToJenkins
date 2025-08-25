package seleniumPkg;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class executeEcript {

	public static void main(String[] args) {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		// driver.get("https://tutorialsninja.com/demo/");
		driver.get("https://omayo.blogspot.com/");
		driver.manage().window().maximize();
		
		
		Object jsc = (JavascriptExecutor)driver;
		
		

	}

}
