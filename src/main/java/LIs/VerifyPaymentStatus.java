package LIs;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class VerifyPaymentStatus {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(100000));
		driver.manage().window().maximize();
		driver.get("http://192.168.5.207:1003/");

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5000));
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[contains(text(),'APPLY NOW')]"))).click();

		Thread.sleep(5000);
		JavascriptExecutor js1 = (JavascriptExecutor) driver;
		js1.executeScript("window.scrollBy(0, -300)");
		Thread.sleep(3000);
		driver.findElement(By.id("MainContent_schbtnM")).click();
		Thread.sleep(3000);

		driver.findElement(By.id("MainContent_txtPasstNumber")).sendKeys("AGDFAAdad45564754566");
		Thread.sleep(3000);
		driver.findElement(By.id("MainContent_drp_chooseOTPmedium")).click();
		Thread.sleep(3000);
		driver.findElement(By.id("MainContent_drp_chooseOTPmedium")).sendKeys("Email");
		driver.findElement(By.id("MainContent_btnSubmit")).click();
		driver.findElement(By.id("MainContent_txtOTP")).sendKeys("6508");
		Thread.sleep(2000);
		driver.findElement(By.id("MainContent_btn_OTP")).click();
		Thread.sleep(5000);
		driver.findElement(By.id("MainContent_drpApplicants")).click();
		Thread.sleep(3000);
	//	driver.quit();

	}

}
