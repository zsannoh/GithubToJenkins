package seleniumPkg;

import java.util.Set;

import org.openqa.selenium.Cookie;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class getCookies {

	public static void main(String[] args) {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.get("https://tutorialsninja.com/demo/");
		// driver.get("https://omayo.blogspot.com/");
		driver.manage().window().maximize();
		Set<Cookie> cookies = driver.manage().getCookies();

		for (Cookie cookie : cookies) {

			System.out.println("cookie name :" + cookie.getName());
			System.out.println("cookie value :" + cookie.getValue());
			System.out.println("cookie path :" + cookie.getPath());
			System.out.println("cookie SameSite :" + cookie.getSameSite());
			System.out.println("cookie Expireation Date :" + cookie.getExpiry());
			System.out.println("cookie HashCode :" + cookie.hashCode());
			System.out.println("cookie Domain :" + cookie.getDomain());
			System.out.println("xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx");
		}
		driver.close();

	}

}
