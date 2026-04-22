package LIs;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AddDependent {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(100000));
		driver.manage().window().maximize();
		driver.get("http://192.168.5.207:1003/");

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5000));
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[contains(text(),'APPLY NOW')]"))).click();

		Thread.sleep(5000);
		JavascriptExecutor js1 = (JavascriptExecutor) driver;
		js1.executeScript("window.scrollBy(0, -200)");
		driver.findElement(By.xpath("//a[normalize-space()='Resume Application Process']")).click();
		Thread.sleep(3000);

		driver.findElement(By.id("MainContent_txtPasstNumber")).sendKeys("AGDFAAdad45564754566");
		Thread.sleep(3000);
		driver.findElement(By.id("MainContent_drp_chooseOTPmedium")).click();
		Thread.sleep(3000);
		driver.findElement(By.id("MainContent_drp_chooseOTPmedium")).sendKeys("Email");
		driver.findElement(By.id("MainContent_btnSubmit")).click();
		driver.findElement(By.id("MainContent_txtOTP")).sendKeys("6508");
		Thread.sleep(5000);
		driver.findElement(By.id("MainContent_btn_OTP")).click();
		Thread.sleep(3000);
		driver.findElement(By.id("MainContent_btnAddDependent")).click();
		Thread.sleep(3000);
		driver.findElement(By.id("ContentPlaceHolder1_rd_DepBookletNumberDoc_1")).click();
		Thread.sleep(3000);
		JavascriptExecutor js31 = (JavascriptExecutor) driver;

		for (int i = 0; i < 3; i++) {
			js31.executeScript("window.scrollBy(0,100)");
			Thread.sleep(500);
		}

		driver.findElement(By.id("ContentPlaceHolder1_FileUpload3"))
				.sendKeys("C:\\\\Users\\\\UIS\\\\Pictures\\\\Saved Pictures\\\\20250801_095937.jpeg");
		Thread.sleep(5000);
		driver.findElement(By.id("ContentPlaceHolder1_FileUploadDepPassport"))
				.sendKeys("C:\\\\Users\\\\UIS\\\\Pictures\\\\Saved Pictures\\\\chinese1.JPG");
		WebElement staticDropdown1 = driver.findElement(By.id("ContentPlaceHolder1_drpDepTitle"));
		Select dropdown1 = new Select(staticDropdown1);
		dropdown1.selectByIndex(2);

	}

}
