package TestLIS;


import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import BaseLIS.BaseTestClass;
import PageLIS.ApplicantOnboardingPage;

public class ApplicantOnboardingHappyPathTest extends BaseTestClass {

	 @Test
	    public void testValidationFlow() {


		 ApplicantOnboardingPage page = new ApplicantOnboardingPage(driver);

	        page.clickApplyNow();
	        page.clickNewApplication();
	        page.selectPermit();

	        String[] emails = {
	                "abc",
	                "",
	                "abc@",
	                "@gmail.com",
	                "abc@gmail",
	                "abc@gmail.",
	                "druhal@contecglobal.com"
	        };
	        // ===== MOBILE TEST DATA =====
	        String[] mobiles = {
	                "",
	                "123",
	                "abcdefghij",
	                "999999999999",
	                "9876543210" // valid
	        };

	        // ===== OTP TEST DATA =====
	        String[] otps = {
	                "",
	                "123",
	                "0000",
	                "6508" // valid
	        };
	       


	        for (String email : emails) {
	        	

	            try {
	            //    System.out.println("Testing email: " + email);

	                // ✅ Clear previous values
	                page.clearEmail();

	                // ✅ Fill new values
	                page.fillBasicDetails(
	                        email,
	                        "96855556567",
	                        "6508"
	                );

	                Thread.sleep(2000);

	            } catch (Exception e) {
	                System.out.println("❌ Failed for email: " + email);
	                System.out.println(e.getMessage());
	            }
	        }
	     // ================= MOBILE VALIDATION =================
	        for (String mobile : mobiles) {
	            try {
	                System.out.println("Testing MOBILE: " + mobile);

	                page.clearMobile();

	                page.fillBasicDetails(
	                        "druhal@contecglobal.com", // valid email
	                        mobile,
	                        "6508"                     // valid OTP
	                );

	                Thread.sleep(2000);

	            } catch (Exception e) {
	                System.out.println("❌ Mobile failed: " + mobile);
	            }
	        }

	        // ================= OTP VALIDATION =================
	        for (String otp : otps) {
	            try {
	                System.out.println("Testing OTP: " + otp);

	                page.clearOtp();

	                page.fillBasicDetails(
	                        "druhal@contecglobal.com", // valid email
	                        "9876543210",              // valid mobile
	                        otp
	                );
	                if(otp.equals("6508")) {
	                	page.clickOTPVerify();
	                }

	                Thread.sleep(2000);

	            } catch (Exception e) {
	                System.out.println("❌ OTP failed: " + otp);
	            }
	    }
	 }}