package December;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.concurrent.TimeUnit;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Selenium {

	public static void main(String[] args) throws IOException, InterruptedException {
		System.setProperty("webdriver.chrome.driver", "./Driver/chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.get("https://mannatjobs.great-site.net/");
		System.out.println(driver.getTitle());
		List<WebElement> links = driver.findElements(By.tagName("a"));
		System.out.println(links.size());
		for (WebElement link : links) {
			String href = link.getAttribute("href");
			String text = link.getText();
			System.out.println("Link present in webpage: " + href);
			System.out.println("Text present: " + text);
		}
		File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
		FileUtils.copyFile(src, new File("./Images/image.png"));
		driver.findElement(By.xpath("//a[text()='Login']")).click();
		driver.findElement(By.xpath("//input[@name=\"email\"]")).sendKeys("Hr@mannattech.com");
		driver.findElement(By.xpath("//input[@name=\"password\"]")).sendKeys("Qwerty@123");
		driver.findElement(By.xpath("//button[text()='Login']")).click();
		WebDriverWait wait = new WebDriverWait(driver, 59);
		wait.until(ExpectedConditions.visibilityOfElementLocated((By.xpath("//a[text()='Dashboard']"))));
		driver.get("https://rahulshettyacademy.com/seleniumPractise/#/");
		List<WebElement> product = driver
				.findElements(By.xpath("//div[@class=\"product\"]/h4[@class=\"product-name\"]"));
		Actions action = new Actions(driver);
		for (WebElement productName : product) {
			action.moveToElement(productName).build().perform();
			Thread.sleep(700);
			String str = productName.getText().replaceAll(" - (1 Kg|1/4 Kg)$", "").trim();
			System.out.println("Product name is : " + str);
			for (int i = 1; i <= 5; i++) {
				File srcs = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
				FileUtils.copyFile(srcs, new File("./Images/image" + i + ".png"));
			}
		}
		List<WebElement> add = driver.findElements(By.xpath("//div[@class=\"product-action\"]/button"));
		for (WebElement addToCart : add) {
			action.moveToElement(addToCart).build().perform();
			Thread.sleep(800);
			addToCart.click();
		}
		driver.findElement(By.xpath("//a[text()='Flight Booking']")).click();
		driver.quit();
	}
}
