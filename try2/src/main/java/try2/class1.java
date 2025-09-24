package try2;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

public class class1 {

	public static void main(String[] args) throws InterruptedException {
		 
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\George Mathew\\Downloads\\"
				+ "chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		 driver.manage().window().maximize();
		 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
		
		 driver.get("https://rahulshettyacademy.com/seleniumPractise/#/");
		 
		 WebDriverWait w = new WebDriverWait(driver, Duration.ofSeconds(7));
		 w.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[text("
		 		+ ")='Flight Booking']")));
		 driver.findElement(By.xpath("//input[@type='search']")).sendKeys("ind");
		 driver.findElement(By.xpath("//button[@class='search-button']")).click();
	}

}
