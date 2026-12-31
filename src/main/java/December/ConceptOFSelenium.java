package December;

import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ConceptOFSelenium {
	public static void main(String[] args) throws InterruptedException, IOException {
		System.setProperty("webdriver.chrome.driver", "./Driver/chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		String username = "admin";
		String password = "admin";
		String url = "https://" + username + ":" + password + "@" + "the-internet.herokuapp.com/basic_auth";
		driver.get(url);
		driver.findElement(By.xpath("//a[text()='Elemental Selenium']")).click();
		String pw = driver.getWindowHandle();
		Set<String> aw = driver.getWindowHandles();
		Iterator<String> il = aw.iterator();
		while (il.hasNext()) {
			String cw = il.next();
			if (!pw.equalsIgnoreCase(cw)) {
				driver.switchTo().window(cw);
				System.out.println(driver.getTitle());
				List<WebElement> links = driver.findElements(By.tagName("a"));
				System.out.println(links.size());
				for (WebElement link : links) {
					String href = link.getAttribute("href");
					String text = link.getText();
					System.out.println("Links are present in webpage: " + href);
					System.out.println("Text are present in webpage: " + text);
				}
				Thread.sleep(4000);
				driver.findElement(By.xpath("(//a[text()='Browse the tips'])[2]")).click();
				driver.findElement(By.xpath("//button[text()='Beginner']")).click();
				WebElement Beginner = driver.findElement(By.xpath("//span[text()='Beginner']"));
				Actions action = new Actions(driver);
				action.moveToElement(Beginner).build().perform();
				Thread.sleep(500);
				driver.close();
			}
		}
		driver.switchTo().window(pw);
		Thread.sleep(4000);
		System.out.println(driver.getTitle());
		driver.get("https://rahulshettyacademy.com/seleniumPractise/#/");
		driver.findElement(By.xpath("//a[text()='Flight Booking']")).click();
		String parentW = driver.getWindowHandle();
		Set<String> al = driver.getWindowHandles();
		Iterator<String> its = al.iterator();
		while (its.hasNext()) {
			String childw = its.next();
			if (!parentW.equalsIgnoreCase(childw)) {
				driver.switchTo().window(childw);
				System.out.println(driver.getTitle());
				List<WebElement> AllLinks = driver.findElements(By.tagName("a"));
				System.out.println(AllLinks.size());
				for (WebElement ale : AllLinks) {
					String hrefs = ale.getAttribute("href");
					String texts = ale.getText();
					System.out.println("Links are present in webpage: " + hrefs);
					System.out.println("Text are present in webpage: " + texts);
				}
				File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
				FileUtils.copyFile(src, new File("./Image/image.png"));
				driver.close();
			}
		}
		driver.switchTo().window(pw);
		System.out.println(driver.getTitle());

		Thread.sleep(4000);
		driver.quit();
	}
}
