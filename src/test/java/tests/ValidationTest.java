package tests;

import org.testng.annotations.Test;

import base.BaseTest;
import pages.ApplicantOnboardingPage;

public class ValidationTest extends BaseTest {

	@Test
	public void testEmailValidation() throws InterruptedException {

		ApplicantOnboardingPage page = new ApplicantOnboardingPage(driver);

		// Step 1: Open flow ONLY ONCE
		page.clickApplyNow();
		page.clickNewApplication();
		page.selectPermit();
		Thread.sleep(2000);

		// Step 2: Fill base data ONCE
		page.fillValidBaseData("", "");

		// Step 3: Test data
		String[][] data = { { "", "Email is required" }, { "abc", "Invalid Email Format" },
				{ "abc@", "Invalid Email Format" }, { "abc@gmail", "Invalid Email Format" },
				{ "druhal@contecglobal.com", "" } };

		// Step 4: Loop (NO browser restart)
		for (String[] d : data) {

			String email = d[0];
			System.out.println("Testing Email: " + email);

			// 🔥 Clear ONLY email field
			page.clearEmail();

			// Enter new email
			page.enterEmail(email);

			// Submit
			page.clickSubmit();
			Thread.sleep(5000);

			// Get error
			String actual = page.getEmailError();

			if (actual == null)
				actual = ""; // ✅ FIX: null handling

			System.out.println("Error: " + actual);

		}
		validateMobile(page);

	}

	public void validateMobile(ApplicantOnboardingPage page) throws InterruptedException {

		System.out.println("===== MOBILE VALIDATION =====");

		String[][] data = { { "", "Mobile number is required." },
				{ "123", "Please enter atleast 11 digit mobile number" }, { "987934567890", "" } };

		for (String[] d : data) {

			String mobile = d[0];

			System.out.println("Testing Mobile: " + mobile);

			page.clearMobile();
			page.enterMobile(mobile);
			page.clickSubmit();

			Thread.sleep(5000);

			String actual = page.getMobileError();
			if (actual == null)
				actual = "";

			System.out.println("Error: " + actual);
		}
		ValidateOTP(page);
	}

	public void ValidateOTP(ApplicantOnboardingPage page) throws InterruptedException {

	        System.out.println("===== OTP VALIDATION =====");

	        String[][] data = {
	                {"", "OTP is required"},
	                {"123", "Warning! Wrong OTP! Please try it again."},
	                {"fghas", "Warning! Wrong OTP! Please try it again."},
	                {"000000", "Warning! Wrong OTP! Please try it again."},
	                {"6508", ""}   // valid (example)
	        };

	        for (String[] d : data) {
	            String otp = d[0];
	            System.out.println("Testing OTP: " + otp);

	            page.clearOTP();
	            page.enterOTP(otp);
	            page.clickOTPVerify();

	            Thread.sleep(2000);

	            String actual = page.getOTPError();
	            if (actual == null) actual = ""; 

	            System.out.println("Error: " + actual);

	            if (!actual.equals(d[1])) {
	                System.out.println("❌ Validation failed for OTP: " + otp);
	            } else {
	                System.out.println("✅ Validation passed for OTP: " + otp);
	            }
	        }
	    
	        System.out.println("Second page form filled successfully");
	     // Now next page opened
	        ValidateSecondPage(page);
	        
	    }
	public void ValidateSecondPage(ApplicantOnboardingPage page) throws InterruptedException {

        System.out.println("===== SECOND PAGE VALIDATION =====");
page.scrollToTop();
        // ✅ Fill all valid data first as baseline
        page.fillSecondPageValid();
        Thread.sleep(2000);

        // ===== 1. PHOTO UPLOAD VALIDATION =====
        System.out.println("\n--- Photo Upload Validation ---");

        String[][] photoTests = {
                {"",                                                                 "Please upload your passport-size photo"},
                {"C:\\Users\\UIS\\Documents\\test.txt",                             "Invalid file format"},
                {"C:\\Users\\UIS\\Pictures\\Saved Pictures\\20250801_095937.jpeg",  ""}   // valid
        };

        for (String[] f : photoTests) {
            System.out.println("Testing Photo: " + f[0]);
            page.uploadPhoto(f[0]);
            page.clickNextButton();
            Thread.sleep(2000);

            String actual = page.getPhotoError();
            if (actual == null) actual = "";
            printResult("Photo", f[0], f[1], actual);
        }

        // ===== 2. PASSPORT UPLOAD VALIDATION =====
        System.out.println("\n--- Passport Upload Validation ---");
        

        String[][] passportTests = {
                {"",                                                               "Please upload your passport scan copy."},
                {"C:\\Users\\UIS\\Documents\\test.txt",                           "Invalid file format"},
                {"C:\\Users\\UIS\\Pictures\\Saved Pictures\\chinese1.JPG",        ""}   // valid
        };

        for (String[] f : passportTests) {
            System.out.println("Testing Passport Upload: " + f[0]);
            page.uploadPassport(f[0]);
            page.clickNextButton();
            Thread.sleep(2000);

            String actual = page.getPassportUploadError();
            if (actual == null) actual = "";
            printResult("Passport Upload", f[0], f[1], actual);
        }

        // ===== 3. FIRST NAME VALIDATION =====
        System.out.println("\n--- First Name Validation ---");

        String[][] firstNameTests = {
                {"",        "First name is required"},
                {"S",       "Enter valid first name"},      // too short
                {"Sanchit", ""}                             // valid
        };

        for (String[] d : firstNameTests) {
            System.out.println("Testing First Name: " + d[0]);
            page.clearFirstName();
            page.enterFirstName(d[0]);
            page.clickNextButton();
            Thread.sleep(2000);

            String actual = page.getFirstNameError();
            if (actual == null) actual = "";
            printResult("FirstName", d[0], d[1], actual);
        }

        // ===== 4. LAST NAME VALIDATION =====
        System.out.println("\n--- Last Name Validation ---");

        String[][] lastNameTests = {
                {"",       "Last name is required"},
                {"D",      "Enter valid last name"},
                {"Dhanda", ""}
        };

        for (String[] d : lastNameTests) {
            System.out.println("Testing Last Name: " + d[0]);
            page.clearLastName();
            page.enterLastName(d[0]);
            page.clickNextButton();
            Thread.sleep(2000);

            String actual = page.getLastNameError();
            if (actual == null) actual = "";
            printResult("LastName", d[0], d[1], actual);
        }

        // ===== 5. CITY VALIDATION =====
        System.out.println("\n--- City Validation ---");

        String[][] cityTests = {
                {"",      "City is required"},
                {"Delhi", ""}
        };

        for (String[] d : cityTests) {
            System.out.println("Testing City: " + d[0]);
            page.clearCity();
            page.enterCity(d[0]);
            page.clickNextButton();
            Thread.sleep(2000);

            String actual = page.getCityError();
            if (actual == null) actual = "";
            printResult("City", d[0], d[1], actual);
        }

        // ===== 6. ADDRESS VALIDATION =====
        System.out.println("\n--- Address Validation ---");

        String[][] addressTests = {
                {"",                               "Area, Colony, Street, Sector, Village is required."},
                {"Sultanpur, building number 601", ""}
        };

        for (String[] d : addressTests) {
            System.out.println("Testing Address: " + d[0]);
            page.clearAddress();
            page.enterAddress(d[0]);
            page.clickNextButton();
            Thread.sleep(2000);

            String actual = page.getAddressError();
            if (actual == null) actual = "";
            printResult("Address", d[0], d[1], actual);
        }

        // ===== 7. TOWN VALIDATION =====
        System.out.println("\n--- Town Validation ---");

        String[][] townTests = {
                {"",      "Town/City is required."},
                {"Delhi", ""}
        };

        for (String[] d : townTests) {
            System.out.println("Testing Town: " + d[0]);
            page.clearTown();
            page.enterTown(d[0]);
            page.clickNextButton();
            Thread.sleep(2000);

            String actual = page.getTownError();
            if (actual == null) actual = "";
            printResult("Town", d[0], d[1], actual);
        }

        // ===== 8. FINAL VALID SUBMIT =====
        System.out.println("\n--- Final Valid Submit ---");
        page.fillSecondPageValid();
        Thread.sleep(1000);
        page.clickNextButton();
        Thread.sleep(3000);
        System.out.println("✅ Second page submitted successfully");
    }

    // ===== HELPER =====
    private void printResult(String field, String input, String expected, String actual) {
        if (actual.equals(expected)) {
            System.out.println("✅ PASS [" + field + "] input='" + input + "'");
        } else {
            System.out.println("❌ FAIL [" + field + "] input='" + input 
                    + "' | Expected: '" + expected 
                    + "' | Got: '" + actual + "'");
        }
    }
    

}
