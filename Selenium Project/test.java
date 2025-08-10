package SeleniumProject1.SeleniumProject1;

import static org.junit.Assert.*;

import java.util.concurrent.TimeUnit;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

import junit.framework.Assert;

public class test {
	WebDriver driver;

	@Before
	public void setUp() throws Exception {
		driver = new ChromeDriver();
		System.setProperty("webdriver.chrome.driver", "");
		driver.get("https://www.lambdatest.com/selenium-playground");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
	}

	@After
	public void tearDown() throws Exception { 
		driver.quit();
	}

	@Test
	public void scenario1() {
		driver.findElement(By.xpath("//a[text()='Simple Form Demo']")).click();
		String expectedTitle = driver.getCurrentUrl();
		Assert.assertTrue(expectedTitle.contains("simple-form-demo")); 
		String text = "Welcome to LambdaTest";
		driver.findElement(By.id("user-message")).sendKeys(text);
		driver.findElement(By.cssSelector("#showInput")).click();
		String expectedMessage = driver.findElement(By.id("message")).getText();
		Assert.assertEquals(text, expectedMessage);	
	}
	
	@Test
	public void scenario2() {
		driver.findElement(By.xpath("//a[text()='Drag & Drop Sliders']")).click();
		WebElement fromElement = driver.findElement(By.cssSelector("input[type='range'][value='15']"));
		Actions actions = new Actions(driver);
		actions.dragAndDropBy(fromElement, 215,0).build().perform();
		String actualRange = driver.findElement(By.id("rangeSuccess")).getText();
		Assert.assertEquals(actualRange, "95");
	}
	
	@Test
	public void scenario3() {
		driver.findElement(By.xpath("//a[text()='Input Form Submit']")).click();
		driver.findElement(By.cssSelector("#seleniumform > div.text-right.mt-20 > button")).click();
		Alert alert = driver.switchTo().alert();
		String actualError = alert.getText();
		Assert.assertEquals(actualError, "Please fill out this field.");
		driver.findElement(By.id("name")).sendKeys("Geetanjali");
		driver.findElement(By.id("inputEmail4")).sendKeys("geetanjali.sivakumar@gmail.com");
		driver.findElement(By.id("inputPassword4")).sendKeys("test");
		driver.findElement(By.id("company")).sendKeys("ABC company");
		driver.findElement(By.id("websitename")).sendKeys("https://www.lambdatest.com/selenium-playground/input-form-demo");
		Select country = new Select(driver.findElement(By.xpath("//*[@id=\"seleniumform\"]/div[3]/div[1]/select")));
		country.selectByVisibleText("United States");
		driver.findElement(By.id("inputCity")).sendKeys("Light house");
		driver.findElement(By.id("inputAddress1")).sendKeys("Line 1");
		driver.findElement(By.id("inputAddress2")).sendKeys("Line 2");
		driver.findElement(By.id("inputState")).sendKeys("US");
		driver.findElement(By.id("inputZip")).sendKeys("123456");
		driver.findElement(By.cssSelector("#seleniumform > div.text-right.mt-20 > button")).click();
		String actual = driver.findElement(By.xpath("//*[@id=\"__next\"]/div/section[2]/div/div/div/div/p")).getText();
		Assert.assertEquals(actual, "Thanks for contacting us, we will get back to you shortly.");
	}

}
