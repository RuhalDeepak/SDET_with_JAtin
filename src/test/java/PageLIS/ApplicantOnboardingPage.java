package PageLIS;

import java.time.Duration;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ApplicantOnboardingPage {

	WebDriver driver;
	WebDriverWait wait;

	public ApplicantOnboardingPage(WebDriver driver) {
		this.driver = driver;
		wait = new WebDriverWait(driver, Duration.ofSeconds(15));
	}

	// ===== COMMON =====
	public String generatePassport() {
		String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
		StringBuilder passport = new StringBuilder();
		Random rand = new Random();

		for (int i = 0; i < 16; i++) {
			passport.append(chars.charAt(rand.nextInt(chars.length())));
		}
		return passport.toString();
	
	}

	// ===== FLOW =====

	public void clickApplyNow() {
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[contains(text(),'APPLY NOW')]"))).click();
	}

	public void clickNewApplication() {
		WebElement element = wait.until(ExpectedConditions.presenceOfElementLocated(By.id("MainContent_login")));

		// Scroll into view (center of screen)
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", element);

		// Wait again until clickable
		wait.until(ExpectedConditions.elementToBeClickable(element)).click();
	}

	public void selectPermit() {
		Select dropdown = new Select(driver.findElement(By.id("MainContent_drpPermitType")));
		dropdown.selectByIndex(2);
		driver.findElement(By.id("MainContent_btnApplyNow")).click();
	}

	public void fillBasicDetails(String email, String mobile, String otp) {

		driver.findElement(By.id("MainContent_txtPasstNumber")).sendKeys(generatePassport());

		driver.findElement(By.id("MainContent_txtEmail")).sendKeys(email);
		driver.findElement(By.id("MainContent_txtMobile")).sendKeys(mobile);
	
		
		

		// DOB simple selection
		driver.findElement(By.id("MainContent_txtDOB")).click();
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@id='ui-datepicker-div']//a[text()='10']")))
				.click();

		driver.findElement(By.id("MainContent_drp_chooseOTPmedium")).sendKeys("Email");
		driver.findElement(By.id("MainContent_btnSubmit")).click();

		
		 WebElement otpField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("MainContent_txtOTP")));
		    otpField.sendKeys(otp);
	}
		//driver.findElement(By.id("MainContent_txtOTP")).sendKeys(otp);
		  public void clickOTPVerify() {
		    WebElement otpverify = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("MainContent_btn_OTP")));
		    otpverify.click();
		//driver.findElement(By.id("MainContent_btn_OTP")).click();
	}
//	public void clearFields() {
//		WebElement passportField = driver.findElement(By.id("MainContent_txtPasstNumber"));
//	    WebElement emailField = driver.findElement(By.id("MainContent_txtEmail"));
//	    WebElement mobileField = driver.findElement(By.id("MainContent_txtMobile"));
//        passportField.sendKeys(Keys.CONTROL + "a", Keys.DELETE);
//	    emailField.sendKeys(Keys.CONTROL + "a", Keys.DELETE);
//	    mobileField.sendKeys(Keys.CONTROL + "a", Keys.DELETE);
//	    
//	    
//	}
		  public void clearEmail() { 
			  WebElement emailField = driver.findElement(By.id("MainContent_txtEmail"));
			  emailField.clear(); }
		  public void clearMobile() {
			  WebElement mobileField = driver.findElement(By.id("MainContent_txtMobile"));
			  mobileField.clear(); }
		  public void clearOtp() {
			  WebElement otpField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("MainContent_txtOTP")));
			  otpField.clear(); }

	
}