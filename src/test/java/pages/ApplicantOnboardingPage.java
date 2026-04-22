package pages;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.Random;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.TimeoutException;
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

	// ===== UTIL =====

	public String generatePassport() {
		String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
		StringBuilder passport = new StringBuilder();
		Random rand = new Random();

		for (int i = 0; i < 16; i++) { // keep realistic length
			passport.append(chars.charAt(rand.nextInt(chars.length())));
		}
		return passport.toString();
	}

	public void scrollToElement(By locator) {
		WebElement element = wait.until(ExpectedConditions.presenceOfElementLocated(locator));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", element);
	}

	// ===== LOCATORS =====

	By applyNow = By.xpath("//*[contains(text(),'APPLY NOW')]");
	By newApplication = By.id("MainContent_login");
	By permitDropdown = By.id("MainContent_drpPermitType");
	By applyBtn = By.id("MainContent_btnApplyNow");

	By passportField = By.id("MainContent_txtPasstNumber");
	By emailField = By.id("MainContent_txtEmail");
	By mobileField = By.id("MainContent_txtMobile");
	By dobField = By.id("MainContent_txtDOB");
	By otpMedium = By.id("MainContent_drp_chooseOTPmedium");
	By submitBtn = By.id("MainContent_btnSubmit");

	By otpField = By.id("MainContent_txtOTP");
	By otpVerifyBtn = By.id("MainContent_btn_OTP");

	// ===== ACTIONS =====

	public void clickApplyNow() {
		wait.until(ExpectedConditions.elementToBeClickable(applyNow)).click();
	}

	public void clickNewApplication() {
		scrollToElement(newApplication);
		wait.until(ExpectedConditions.elementToBeClickable(newApplication)).click();
	}

	public void selectPermit() {
		new Select(wait.until(ExpectedConditions.visibilityOfElementLocated(permitDropdown))).selectByIndex(2);
		driver.findElement(applyBtn).click();
	}

	// ===== FIELD LEVEL METHODS (IMPORTANT 🔥) =====

	public void enterPassport() {
		driver.findElement(passportField).sendKeys(generatePassport());
	}

	public ApplicantOnboardingPage enterEmail(String email) {
		WebElement e = driver.findElement(emailField);
		e.clear();
		e.sendKeys(email);
		return this; // for chaining
	}

	public ApplicantOnboardingPage enterMobile(String mobile) {
		driver.findElement(mobileField).sendKeys(mobile);
		return this; // for chaining
	}

	public void selectDOB() {
		driver.findElement(dobField).click();
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@id='ui-datepicker-div']//a[text()='10']")))
				.click();
	}

	public void selectOTPType(String type) {
		driver.findElement(otpMedium).sendKeys(type);
	}

	public void clickSubmit() {
		driver.findElement(submitBtn).click();
	}

//    public void enterOTP(String otp) {
//        wait.until(ExpectedConditions.visibilityOfElementLocated(otpField)).sendKeys(otp);
//    }
//
//    public void clickOTPVerify() {
//        wait.until(ExpectedConditions.elementToBeClickable(otpVerifyBtn)).click();
//    }

	// ===== REUSABLE FLOW (OPTIONAL) =====

	public ApplicantOnboardingPage fillValidBaseData(String email, String mobile) {
		enterPassport();
		enterEmail(email);
		enterMobile(mobile);
		selectDOB();
		selectOTPType("Email");
		return this;
	}

	public String getEmailError() {
		// TODO Auto-generated method stub
		return null;
	}

	public ApplicantOnboardingPage clearEmail() {
		WebElement e = driver.findElement(emailField);
		e.clear();
		return this;
	}

	public ApplicantOnboardingPage clearMobile() {
		WebElement m = wait.until(ExpectedConditions.visibilityOfElementLocated(mobileField));
		m.clear();
		return this;
	}

	public String getMobileError() {
		try {
			return wait
					.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[contains(text(),'mobile')]")))
					.getText();
		} catch (Exception e) {
			return "";
		}
	}

	public void clickOTPVerify() {
		WebElement otpVerifyBtn = wait.until(ExpectedConditions.elementToBeClickable(By.id("MainContent_btn_OTP")));
		otpVerifyBtn.click();
	}

	public String getOTPError() {
		try {
			WebElement errorElement = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("otpError")));
			return errorElement.getText();
		} catch (Exception e) {
			System.out.println("Error retrieving OTP error: " + e.getMessage());
			return "";
		}
	}

//	public void clearOTP() {
//		  try {
//		        // Switch to iframe if necessary
//		        // driver.switchTo().frame("iframe_id");
//
//		        WebElement otpField = new WebDriverWait(driver, Duration.ofSeconds(80))
//		                .until(ExpectedConditions.visibilityOfElementLocated(By.id("MainContent_txt_OTP")));
//		        otpField.clear();
//		    } catch (TimeoutException e) {
//		        System.out.println("❌ OTP field not found: " + e.getMessage());
//		        // Capture screenshot for debugging
//		        try {
//		            File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
//		            FileUtils.copyFile(screenshot, new File("OTP_Field_Not_Found.png"));
//		        } catch (IOException ioException) {
//		            System.out.println("Error saving screenshot: " + ioException.getMessage());
//		        }
//		        throw e;
//		    }
//		}
//
//	public void enterOTP(String otp) {
//		try {
//	        WebElement otpField = new WebDriverWait(driver, Duration.ofSeconds(30))
//	                .until(ExpectedConditions.visibilityOfElementLocated(By.id("MainContent_txt_OTP")));
//	        otpField.sendKeys(otp);
//	    } catch (TimeoutException e) {
//	        System.out.println("❌ OTP field not found: " + e.getMessage());
//	        throw e;
//	    }
//	}
//	public void takeScreenshot(String fileName) {
//	    try {
//	        File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
//	        FileUtils.copyFile(screenshot, new File(fileName));
//	    } catch (IOException e) {
//	        System.out.println("Error saving screenshot: " + e.getMessage());
//	    }
//	}
	public void clearOTP() {
		try {
			// Step 1: Wait for presence first (not visibility)
			WebElement otpField = new WebDriverWait(driver, Duration.ofSeconds(30))
					.until(ExpectedConditions.presenceOfElementLocated(By.id("MainContent_txtOTP")));

			// Step 2: Scroll it into view
			((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", otpField);

			// Step 3: Small pause for scroll to settle
			Thread.sleep(500);

			// Step 4: Now wait for it to be visible + interactable
			otpField = new WebDriverWait(driver, Duration.ofSeconds(10))
					.until(ExpectedConditions.visibilityOf(otpField));

			otpField.clear();

		} catch (TimeoutException e) {
			System.out.println("❌ OTP field not found: " + e.getMessage());
			try {
				File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
				FileUtils.copyFile(screenshot, new File("OTP_Field_Not_Found.png"));
			} catch (IOException ioException) {
				System.out.println("Error saving screenshot: " + ioException.getMessage());
			}
			throw e;
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
		}
	}

	public void enterOTP(String otp) {
		try {
			// Step 1: Wait for presence
			WebElement otpField = new WebDriverWait(driver, Duration.ofSeconds(30))
					.until(ExpectedConditions.presenceOfElementLocated(By.id("MainContent_txtOTP")));

			// Step 2: Scroll into view
			((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", otpField);

			Thread.sleep(500);

			// Step 3: Wait for visibility after scroll
			otpField = new WebDriverWait(driver, Duration.ofSeconds(10))
					.until(ExpectedConditions.visibilityOf(otpField));

			otpField.sendKeys(otp);

		} catch (TimeoutException e) {
			System.out.println("❌ OTP field not found: " + e.getMessage());
			throw e;
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
		}

	}

	// Scrolling methods
	public void scrollToBottom() {
		((JavascriptExecutor) driver).executeScript("window.scrollTo(0, document.body.scrollHeight);");
	}

	public void scrollToTop() {
		((JavascriptExecutor) driver).executeScript("window.scrollTo({top: 100, behavior: 'smooth'});");
	}

	// ===== SECOND PAGE LOCATORS =====

	By countryDropdown      = By.id("ContentPlaceHolder1_drpCountry");
	By presentNationDropdown = By.id("ContentPlaceHolder1_drpPresentNation");
	By nationDropdown       = By.xpath("//select[@name='ctl00$ContentPlaceHolder1$drpNation']");
	By addressArea          = By.id("ContentPlaceHolder1_txtArea1");
	By townField            = By.id("ContentPlaceHolder1_txtTwon1");
	By nextButton           = By.id("ContentPlaceHolder1_btnNext");

	// ===== SECOND PAGE ACTIONS =====

	public void selectCountry(String visibleText) {
	    new Select(wait.until(ExpectedConditions.visibilityOfElementLocated(countryDropdown)))
	            .selectByVisibleText(visibleText);
	}

	public void selectPresentNation(int index) {
	    new Select(wait.until(ExpectedConditions.visibilityOfElementLocated(presentNationDropdown)))
	            .selectByIndex(index);
	}

	public void selectNation(int index) {
	    new Select(wait.until(ExpectedConditions.visibilityOfElementLocated(nationDropdown)))
	            .selectByIndex(index);
	}

	public void enterAddress(String address) {
	    WebElement field = wait.until(ExpectedConditions.visibilityOfElementLocated(addressArea));
	    field.clear();
	    field.sendKeys(address);
	}

	public void enterTown(String town) {
	    WebElement field = wait.until(ExpectedConditions.visibilityOfElementLocated(townField));
	    field.clear();
	    field.sendKeys(town);
	}

	public void clickNextButton() {
	    scrollToBottom();
	    wait.until(ExpectedConditions.elementToBeClickable(nextButton)).click();
	}

	// ===== ERROR GETTERS — SECOND PAGE =====

	public String getFirstNameError() {
	    try {
	        return wait.until(ExpectedConditions.visibilityOfElementLocated(
	                By.xpath("//span[contains(@id,'rfvFirstName') or contains(text(),'first name') or contains(text(),'First')]")))
	                .getText();
	    } catch (Exception e) { return ""; }
	}

	public String getLastNameError() {
	    try {
	        return wait.until(ExpectedConditions.visibilityOfElementLocated(
	                By.xpath("//span[contains(@id,'rfvLastName') or contains(text(),'last name') or contains(text(),'Last')]")))
	                .getText();
	    } catch (Exception e) { return ""; }
	}

	public String getCityError() {
	    try {
	        return wait.until(ExpectedConditions.visibilityOfElementLocated(
	                By.xpath("//span[contains(@id,'rfvCity') or contains(text(),'city') or contains(text(),'City')]")))
	                .getText();
	    } catch (Exception e) { return ""; }
	}

	public String getAddressError() {
	    try {
	        return wait.until(ExpectedConditions.visibilityOfElementLocated(
	                By.xpath("//span[contains(@id,'rfvArea') or contains(text(),'address') or contains(text(),'Address')]")))
	                .getText();
	    } catch (Exception e) { return ""; }
	}

	public String getTownError() {
	    try {
	        return wait.until(ExpectedConditions.visibilityOfElementLocated(
	                By.xpath("//span[contains(@id,'rfvTown') or contains(text(),'town') or contains(text(),'Town')]")))
	                .getText();
	    } catch (Exception e) { return ""; }
	}

	public String getPhotoError() {
	    try {
	        return wait.until(ExpectedConditions.visibilityOfElementLocated(
	                By.xpath("//span[contains(text(),'photo') or contains(text(),'Photo') or contains(text(),'image')]")))
	                .getText();
	    } catch (Exception e) { return ""; }
	}

	public String getPassportUploadError() {
	    try {
	        return wait.until(ExpectedConditions.visibilityOfElementLocated(
	                By.xpath("//span[contains(text(),'passport') or contains(text(),'Passport')]")))
	                .getText();
	    } catch (Exception e) { return ""; }
	}

	// ===== CLEAR METHODS — SECOND PAGE =====

	public ApplicantOnboardingPage clearFirstName() {
	    driver.findElement(firstName).clear();
	    return this;
	}

	public ApplicantOnboardingPage clearLastName() {
	    driver.findElement(lastName).clear();
	    return this;
	}

	public ApplicantOnboardingPage clearCity() {
	    driver.findElement(city).clear();
	    return this;
	}

	public ApplicantOnboardingPage clearAddress() {
	    driver.findElement(addressArea).clear();
	    return this;
	}

	public ApplicantOnboardingPage clearTown() {
	    driver.findElement(townField).clear();
	    return this;
	}

	// ===== FULL SECOND PAGE FILL (valid baseline) =====

	public void fillSecondPageValid() throws InterruptedException {
	    Thread.sleep(2000);
	    scrollToTop();

	    uploadPhoto("C:\\Users\\UIS\\Pictures\\Saved Pictures\\20250801_095937.jpeg");
	    Thread.sleep(1000);
	    uploadPassport("C:\\Users\\UIS\\Pictures\\Saved Pictures\\chinese1.JPG");

	    selectTitle(2);
	    enterFirstName("Sanchit");
	    enterLastName("Dhanda");
	    selectPassType(1);
	    enterIssuedAt("South Delhi");
	    selectDateIssued();
	    Thread.sleep(1000);
	    selectDateExpiry();

	    enterCity("Delhi");
	    selectGender(1);
	    selectMaritalStatus(1);

	    selectCountry("India");
	    selectPresentNation(10);
	    selectNation(13);

	    enterAddress("Sultanpur, building number 601");
	    enterTown("Delhi");
	}	}