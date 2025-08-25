package seleniumPkg;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class switchToCommand {

	public static void main(String[] args) throws InterruptedException {
		// Switch to alert
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		// driver.get("https://tutorialsninja.com/demo/");
		driver.get("https://omayo.blogspot.com/");
		driver.manage().window().maximize();

		driver.findElement(By.id("alert1")).click();

		Alert alert = driver.switchTo().alert();

		String printalert = alert.getText();

		System.out.println(printalert);

		Thread.sleep(3000);

		alert.accept();
		
		driver.switchTo().frame("iframe2");
		
		driver.findElement(By.linkText("Google+")).click();
		
		String title = driver.getTitle();
		
		System.out.println("The inside frame title is: "+title);
	}

}
