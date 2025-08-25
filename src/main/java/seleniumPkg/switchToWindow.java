package seleniumPkg;

import java.awt.Window;
import java.awt.event.WindowStateListener;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class switchToWindow {

	public static void main(String[] args) {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
	   //driver.get("https://tutorialsninja.com/demo/");
		driver.get("https://omayo.blogspot.com/");
		driver.manage().window().maximize();
		
		driver.findElement(By.linkText("Open a popup window")).click();
		
		Set<String> windlehandle = driver.getWindowHandles(); 
		
		Iterator<String> thehandle = windlehandle.iterator();
		String parentWh = thehandle.next();
		String childWh = thehandle.next();
		driver.switchTo().window(childWh);
		
		String toprint = driver.getTitle();
		
		System.out.println(toprint);
		
		


		

	}

}
