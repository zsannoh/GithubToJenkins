package seleniumPkg;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

public class seleniumClass {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriverManager.firefoxdriver().setup();
		WebDriver driver=new FirefoxDriver();

	//	WebDriverManager.chromedriver().setup();
	//	WebDriver driver = new ChromeDriver();
		// driver.get("https://tutorialsninja.com/demo/");
		driver.get("https://omayo.blogspot.com/");
		driver.manage().window().maximize();
		// driver.manage().window().fullscreen();

	//	Dimension myDimension = new Dimension(1000, 1000);
	//	driver.manage().window().setSize(myDimension);

		WebElement alert1 = driver.findElement(By.id("prompt"));

		alert1.click();
        // Wait till alert is present
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.alertIsPresent());
		
		//sendKeys() Command of Alert interface 
		Alert alert = driver.switchTo().alert();
		
	 	String mytext = alert.getText();
    	System.out.println("Our alert is :" + mytext);
    	
    	alert.sendKeys("Sannoh");
		driver.wait(300);
    	
		alert.accept();

	}

}
