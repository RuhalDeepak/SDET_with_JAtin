package runner;

import LIs.ApplicantOnboarding;
import LIs.ApplicantOnboardingEcowas;
import LIs.ApplicantOnboardingNationalid;

public class RunParallel {

	public static void main(String[] args) {
		
		  Thread t1 = new Thread(() -> {
	            try {
	                ApplicantOnboardingEcowas A = new ApplicantOnboardingEcowas();
	                A.testApplicantOnboardingEcowas();
	            } catch (Exception e) {
	                e.printStackTrace();
	            }
	        });

	        Thread t2 = new Thread(() -> {
	            try {
	                ApplicantOnboarding B = new ApplicantOnboarding();
	                B.ApplicantOnboardingPassport();
	            } catch (Exception e) {
	                e.printStackTrace();
	            }
	        });

	        Thread t3 = new Thread(() -> {
	            try {
	                ApplicantOnboardingNationalid C = new ApplicantOnboardingNationalid();
	                C.ApplicantOnboardingNational();
	            } catch (Exception e) {
	                e.printStackTrace();
	            }
	        });

	        // Start all threads
	        t1.start();
	        t2.start();
	        t3.start();

	}

}
