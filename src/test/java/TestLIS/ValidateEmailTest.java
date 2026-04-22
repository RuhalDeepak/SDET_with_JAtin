package TestLIS;

import Base.BaseTestClass;
import Page.ApplicantOnboardingPage;

public class ValidateEmailTest extends BaseTestClass {
	 public void testEmailValidation() {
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
	                "druhal@contacglobal.com"
	        };
	        

}
