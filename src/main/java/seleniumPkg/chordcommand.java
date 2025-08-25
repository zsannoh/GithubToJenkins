package seleniumPkg;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class chordcommand {

	public static void main(String[] args) throws InterruptedException {
		// pressing multiple keys at the same time is chordCommand
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		// driver.get("https://tutorialsninja.com/demo/");
		driver.get("https://omayo.blogspot.com/");
		driver.manage().window().maximize();
		driver.findElement(By.name("userid")).sendKeys("Medow");

		Thread.sleep(3000);

		driver.findElement(By.name("userid")).sendKeys(Keys.chord(Keys.CONTROL, "z"));

	}

}
