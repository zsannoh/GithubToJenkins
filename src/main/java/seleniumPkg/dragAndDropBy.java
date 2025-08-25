package seleniumPkg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class dragAndDropBy {

	public static void main(String[] args) {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
	//	driver.get("https://tutorialsninja.com/demo/");
		driver.get("https://omayo.blogspot.com/");
		driver.manage().window().maximize();
		
		WebElement element = driver.findElement(By.xpath("//[@pet='petters']"));
		
		Actions act=new Actions(driver);
		
		act.dragAndDropBy(element, 200, 0).build().perform();

	}

}
