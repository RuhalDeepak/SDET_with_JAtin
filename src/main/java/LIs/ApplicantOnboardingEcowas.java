package LIs;

import java.time.Duration;
import java.util.List;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ApplicantOnboardingEcowas {
	
	//public static void main(String[] args) throws InterruptedException {
	public void testApplicantOnboardingEcowas() throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(100000));
		driver.manage().window().maximize();
		driver.get("http://192.168.5.207:1003/");

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5000));
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[contains(text(),'APPLY NOW')]"))).click();
		// driver.findElement(By.xpath("//*[contains(text(),'APPLY NOW')]")).click();

		Thread.sleep(5000);
//	     	String newApp = "New Application";
//			System.out.println(newApp.isDisplayed());

//	     	driver.findElement(By.id("MainContent_login")).click();  
		// Wait for New Application button
		JavascriptExecutor js1 = (JavascriptExecutor) driver;
		js1.executeScript("window.scrollBy(10, 100);"); //
		// Wait for 5 seconds
		Thread.sleep(5000);
		WebElement newApp = wait.until(ExpectedConditions.elementToBeClickable(By.id("MainContent_login")));
		// Move to element (this scrolls automatically)
		Actions actions = new Actions(driver);
		actions.moveToElement(newApp).click().perform();
		// newApp.click();

		WebElement staticDropdown = driver.findElement(By.id("MainContent_drpPermitType"));
		Select dropdown = new Select(staticDropdown);
		dropdown.selectByIndex(2);
		Thread.sleep(5000);
		driver.findElement(By.id("MainContent_btnApplyNow")).click();
		Thread.sleep(2000);
		WebElement staticDropdown1 = driver.findElement(By.id("MainContent_drp_docType"));
		Select dropdown1 = new Select(staticDropdown1);
		dropdown1.selectByIndex(1);
		Thread.sleep(2000);

		String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
		StringBuilder passport = new StringBuilder();
		Random rand = new Random();

		for (int i = 0; i < 16; i++) {
			passport.append(chars.charAt(rand.nextInt(chars.length())));
		}

		driver.findElement(By.id("MainContent_txtPasstNumber")).sendKeys(passport.toString());

		driver.findElement(By.id("MainContent_txtEmail")).sendKeys("druhal@contecglobal.com");
		driver.findElement(By.id("MainContent_txtMobile")).sendKeys("9876543210");
		driver.findElement(By.id("MainContent_txtDOB")).click();
		driver.findElement(By.xpath("//*[@id=\"ui-datepicker-div\"]/div/div/select[1]")).click();
		driver.findElement(By.xpath("//*[@id=\"ui-datepicker-div\"]/div/div/select[1]/option[2]")).click();
		Thread.sleep(5000);
		driver.findElement(By.xpath("//*[@id=\"ui-datepicker-div\"]/div/div/select[2]")).click();
		Thread.sleep(5000);
		driver.findElement(By.xpath("//*[@id=\"ui-datepicker-div\"]/div/div/select[2]/option[80]")).click();
		Thread.sleep(5000);
		driver.findElement(By.xpath("//*[@id=\"ui-datepicker-div\"]/table/tbody/tr[4]/td[5]/a")).click();
		Thread.sleep(5000);
		driver.findElement(By.id("MainContent_drp_chooseOTPmedium")).click();
		driver.findElement(By.id("MainContent_drp_chooseOTPmedium")).sendKeys("Email");
		driver.findElement(By.id("MainContent_btnSubmit")).click();
		driver.findElement(By.id("MainContent_txtOTP")).sendKeys("6508");
		Thread.sleep(5000);
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollTo(0, document.body.scrollHeight);"); // Scroll to bottom
		Thread.sleep(2000); // Wait for 2 seconds
		js.executeScript("window.scrollTo(0, 0);"); // Scroll to top

		driver.findElement(By.id("MainContent_btn_OTP")).click();

		Thread.sleep(5000);
		JavascriptExecutor js2 = (JavascriptExecutor) driver;
		js2.executeScript("window.scrollTo(0, document.body.scrollHeight);"); // Scroll to bottom
		Thread.sleep(5000); //
		js2.executeScript("window.scrollTo({top: 100, behavior: 'smooth'});");
		Thread.sleep(5000);
		driver.findElement(By.id("ContentPlaceHolder1_FileUpload1"))
				.sendKeys("C:\\\\Users\\\\UIS\\\\Pictures\\\\Saved Pictures\\\\20250801_095937.jpeg");
		Thread.sleep(5000);
		driver.findElement(By.id("ContentPlaceHolder1_FileUploadPass"))
				.sendKeys("C:\\\\Users\\\\UIS\\\\Pictures\\\\Saved Pictures\\\\chinese1.JPG");
		WebElement staticDropdown21 = driver.findElement(By.id("ContentPlaceHolder1_drpTitle"));
		Select dropdown21 = new Select(staticDropdown21);
		dropdown21.selectByIndex(1);

		Thread.sleep(5000);
		// js.executeScript("window.scrollTo(0, 300);");

//	                   String firstName = RandomNameGenerator.getFirstName();
//	                   String lastName = RandomNameGenerator.getLastName();
		driver.findElement(By.id("ContentPlaceHolder1_txtFirstName")).sendKeys("Sumit");

		driver.findElement(By.id("ContentPlaceHolder1_txtLastName")).sendKeys("Ghangas");

//	Thread.sleep(5000);
//	// js.executeScript("window.scrollTo(0, 300);");
//	WebElement staticDropdown2 = driver.findElement(By.id("ContentPlaceHolder1_drpPassType"));
//	Select dropdown2 = new Select(staticDropdown2);
//	dropdown2.selectByIndex(1);

		// js.executeScript("window.scrollTo(0, 300);");

		driver.findElement(By.id("ContentPlaceHolder1_txtPassIssuedAt")).sendKeys("South Delhi");

		WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(10));

		WebElement dateInput = wait1
				.until(ExpectedConditions.presenceOfElementLocated(By.id("ContentPlaceHolder1_txtDateIssued")));

		// Scroll to field
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", dateInput);

		// Click input
		wait1.until(ExpectedConditions.elementToBeClickable(dateInput)).click();

		// Select date
		WebElement date = wait1.until(
				ExpectedConditions.elementToBeClickable(By.xpath("//div[@id='ui-datepicker-div']//a[text()='7']")));
		date.click();

		Thread.sleep(5000);
		// driver.findElement(By.id("ContentPlaceHolder1_txtPassExpiry")).click();
		WebElement dateInput1 = wait1
				.until(ExpectedConditions.presenceOfElementLocated(By.id("ContentPlaceHolder1_txtPassExpiry")));

		// Scroll to field
		// ((JavascriptExecutor)
		// driver).executeScript("arguments[0].scrollIntoView(true);", dateInput1);

		// Click input
		wait1.until(ExpectedConditions.elementToBeClickable(dateInput1)).click();

		// Select date
		WebElement date1 = wait1.until(
				ExpectedConditions.elementToBeClickable(By.xpath("//div[@id='ui-datepicker-div']//a[text()='30']")));
		date1.click();
		driver.findElement(By.id("ContentPlaceHolder1_txtCity")).sendKeys("Delhi");
		// driver.findElement(By.id("ContentPlaceHolder1_drpGender")).click();
		WebElement staticDropdown3 = driver.findElement(By.id("ContentPlaceHolder1_drpGender"));
		Select dropdown3 = new Select(staticDropdown3);
		dropdown3.selectByIndex(1);

		WebElement staticDropdown4 = driver.findElement(By.id("ContentPlaceHolder1_drpMartial"));
		Select dropdown4 = new Select(staticDropdown4);
		dropdown4.selectByIndex(1);

		Select country = new Select(driver.findElement(By.id("ContentPlaceHolder1_drpCountry")));
		country.selectByVisibleText("India");

		WebElement staticDropdown5 = driver.findElement(By.id("ContentPlaceHolder1_drpPresentNation"));
		Select dropdown5 = new Select(staticDropdown5);
		dropdown5.selectByIndex(10);

		Thread.sleep(5000);
		WebElement staticDropdown6 = driver
				.findElement(By.xpath("//select[@name='ctl00$ContentPlaceHolder1$drpNation']"));
		Select dropdown6 = new Select(staticDropdown6);
		dropdown6.selectByIndex(13);

		driver.findElement(By.id("ContentPlaceHolder1_txtArea1")).sendKeys("Sultanpur, building number 601");
		driver.findElement(By.id("ContentPlaceHolder1_txtTwon1")).sendKeys("Delhi");
		JavascriptExecutor js3 = (JavascriptExecutor) driver;
		js3.executeScript("window.scrollTo(0, document.body.scrollHeight);");
		Thread.sleep(2000);
//((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", dateInput);
		driver.findElement(By.id("ContentPlaceHolder1_btnNext")).click();
		driver.findElement(By.id("ContentPlaceHolder1_txtAirlineName")).sendKeys("Indigo");

		WebElement dateInput2 = wait1
				.until(ExpectedConditions.presenceOfElementLocated(By.id("ContentPlaceHolder1_txtArrivalDate")));

//Scroll to field
//((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", dateInput2);

//Click input
		wait1.until(ExpectedConditions.elementToBeClickable(dateInput2)).click();

//Select date
		WebElement date2 = wait1.until(
				ExpectedConditions.elementToBeClickable(By.xpath("//div[@id='ui-datepicker-div']//a[text()='5']")));
		date2.click();
		driver.findElement(By.id("ContentPlaceHolder1_txtPurpose")).sendKeys("Work");
		driver.findElement(By.id("ContentPlaceHolder1_txtPortOfArrival")).sendKeys("Liberia");
		JavascriptExecutor js31 = (JavascriptExecutor) driver;

		for (int i = 0; i < 5; i++) {
			js31.executeScript("window.scrollBy(0,100)");
			Thread.sleep(500);
		}

		WebElement element = driver.findElement(By.id("ContentPlaceHolder1_drpVisaType"));
		Select dropdown11 = new Select(element);
		dropdown11.selectByVisibleText("Resident");

		driver.findElement(By.id("ContentPlaceHolder1_txtVisaNo")).sendKeys("754375mn6786756765");

		WebElement dateInput5 = wait1
				.until(ExpectedConditions.presenceOfElementLocated(By.id("ContentPlaceHolder1_txtVisaIssueDate")));

		// Scroll to field
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", dateInput5);

		// Click input
		wait1.until(ExpectedConditions.elementToBeClickable(dateInput5)).click();

		// Select date
		WebElement date5 = wait1.until(
				ExpectedConditions.elementToBeClickable(By.xpath("//div[@id='ui-datepicker-div']//a[text()='7']")));
		date5.click();

		Thread.sleep(5000);

		WebElement dateInput6 = wait1
				.until(ExpectedConditions.presenceOfElementLocated(By.id("ContentPlaceHolder1_txtVisaExpiryDate")));

		// Scroll to field
		// ((JavascriptExecutor)
		// driver).executeScript("arguments[0].scrollIntoView(true);", dateInput1);

		// Click input
		wait1.until(ExpectedConditions.elementToBeClickable(dateInput6)).click();

		// Select date
		WebElement date6 = wait1.until(
				ExpectedConditions.elementToBeClickable(By.xpath("//div[@id='ui-datepicker-div']//a[text()='30']")));
		date6.click();
		Thread.sleep(1000);

		WebElement element1 = driver.findElement(By.id("ContentPlaceHolder1_drpVisaIssueCountry"));
		Select dropdown111 = new Select(element1);
		dropdown111.selectByVisibleText("Australia");

		Thread.sleep(1000);
		driver.findElement(By.id("ContentPlaceHolder1_txtNoOfDays")).sendKeys("21");
		Thread.sleep(1000);
		driver.findElement(By.id("ContentPlaceHolder1_FileUploadVisa"))
				.sendKeys("C:\\\\Users\\\\UIS\\\\Pictures\\\\Saved Pictures\\\\Ameican sample.jpg");
		Thread.sleep(2000);
		JavascriptExecutor js311 = (JavascriptExecutor) driver;
		js311.executeScript("window.scrollTo(0, document.body.scrollHeight);");
		Thread.sleep(2000);

		List<WebElement> buttons = driver.findElements(By.id("ContentPlaceHolder1_btnNext"));

		for (WebElement btn : buttons) {
			if (btn.isDisplayed() && btn.isEnabled()) {
				btn.click();
				break;
			}
		}

		Thread.sleep(3000);
		WebElement element11 = driver.findElement(By.id("ContentPlaceHolder1_txtOccupation"));
		Select dropdown1111 = new Select(element11);
		dropdown1111.selectByVisibleText("Unemployed");
		Thread.sleep(1000);
		JavascriptExecutor js3111 = (JavascriptExecutor) driver;
		js3111.executeScript("window.scrollTo(0, document.body.scrollHeight);");
		Thread.sleep(2000);

		List<WebElement> buttons1 = driver.findElements(By.id("ContentPlaceHolder1_btnNext"));

		for (WebElement btn : buttons1) {
			if (btn.isDisplayed() && btn.isEnabled()) {
				btn.click();
				break;
			}
		}

		Thread.sleep(3000);

		driver.findElement(By.id("ContentPlaceHolder1_btnPreview")).click();
		JavascriptExecutor js31111 = (JavascriptExecutor) driver;
		js31111.executeScript("window.scrollTo(0, document.body.scrollHeight);");
		Thread.sleep(5000);
		driver.findElement(By.xpath("//button[@data-dismiss='modal' and normalize-space()='Close']")).click();

		WebDriverWait wait11 = new WebDriverWait(driver, Duration.ofSeconds(1000));

		WebElement submitBtn = wait11.until(ExpectedConditions
				.elementToBeClickable(By.xpath("//input[@id='ContentPlaceHolder1_btnNext' and @value='Submit']")));

		submitBtn.click();

	}

}
