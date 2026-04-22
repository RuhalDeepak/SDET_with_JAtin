package runner;

import LIs.ApplicantOnboarding;
import LIs.ApplicantOnboardingEcowas;
import LIs.ApplicantOnboardingNationalid;

public class RunnerClass {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		ApplicantOnboardingEcowas A = new ApplicantOnboardingEcowas();
		A.testApplicantOnboardingEcowas();
		
		
		ApplicantOnboarding B = new ApplicantOnboarding();
		B.ApplicantOnboardingPassport();
		
		ApplicantOnboardingNationalid C = new ApplicantOnboardingNationalid();
		C.ApplicantOnboardingNational();

	}

}
