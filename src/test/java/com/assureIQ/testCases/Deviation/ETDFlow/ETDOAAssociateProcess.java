package com.assureIQ.testCases.Deviation.ETDFlow;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.assureIQ.pages.changeControl.ChangeControl;
import com.assureIQ.pages.deviation.ExtensionOfTargetDate;
import com.assureIQ.utils.ActionUtils;

public class ETDOAAssociateProcess extends ActionUtils {

	private ChangeControl changeControl;
	private ExtensionOfTargetDate extensionOfTargetDate;

	@BeforeTest
	public void initillizeObjects() {

		changeControl = new ChangeControl();
		extensionOfTargetDate = new ExtensionOfTargetDate();

		reportConfiguration("CCETDExecutionReportName", "ProductName", "ProductVersion_310", "ProductCode",
				"maintenanceUrl");
	}

	@Test(priority = 1)
	public void tcCCLoginInitiation() {

		n = 0;
		screenshotCounter = 0;

		test = reports.createTest("The following steps check the Change Control Registration")
				.assignAuthor(prop.getProperty("changeControlLoginUserName"))
				.assignCategory(prop.getProperty("TestCaseName"));

//		loginPage.loginToAuthorizedEPIQApplication(prop.getProperty("ccAuthorizedLogin"),
//				prop.getProperty("maintenanceCompanyCode").trim(),
//				prop.getProperty("changeControlLoginUserName").trim(),
//				prop.getProperty("changeControlLoginPWD").trim());

		changeControl.ccLoginInitiationTransaction();
	}

	@Test(priority = 2)
	public void tcCCLoginIHODReview() {

		test = reports
				.createTest("The following steps check the 'Review' transaction at 'Change Control Login 1st Approval'")
				.assignAuthor(prop.getProperty("changeControlLoginIHODReview"))
				.assignCategory(prop.getProperty("TestCaseName"));

//		loginPage.loginToAuthorizedEPIQApplication(prop.getProperty("ccAuthorizedLoginIHODReview"),
//				prop.getProperty("maintenanceCompanyCode").trim(),
//				prop.getProperty("changeControlLoginIHODReview").trim(),
//				prop.getProperty("changeControlLoginIHODPWD").trim());

		changeControl.ccLoginIHodTransactionWithDN();
	}

	@Test(priority = 3)
	public void tcCCLoginQAReviewComments() {

		test = reports
				.createTest(
						"The following steps check the 'Approve' transaction at 'Change Control Login 2nd Approval'")
				.assignAuthor(prop.getProperty("changeControlLoginQAReview"))
				.assignCategory(prop.getProperty("TestCaseName"));

//		loginPage.loginToAuthorizedEPIQApplication(prop.getProperty("ccAuthorizedLoginQAReview"),
//				prop.getProperty("maintenanceCompanyCode").trim(),
//				prop.getProperty("changeControlLoginQAReview").trim(),
//				prop.getProperty("changeControlLoginQAPWD").trim());

		changeControl.ccLoginQAReviewTransaction();
	}

	@Test(priority = 4)
	public void tcCCDept1Initiation() {

		test = reports
				.createTest("The following steps check the 'Other Department Comments-Manufacturing' task execution")
				.assignAuthor(prop.getProperty("changeControlDept1UserName"))
				.assignCategory(prop.getProperty("TestCaseName"));

//		loginPage.loginToAuthorizedEPIQApplication(prop.getProperty("processOtherDeparmentComments"),
//				prop.getProperty("maintenanceCompanyCode").trim(),
//				prop.getProperty("changeControlDept1UserName").trim(),
//				prop.getProperty("changeControlDept1OTDPWD").trim());

		changeControl.ccOTDTransaction();
	}

	@Test(priority = 5)
	public void tcCCQADInitiaton() {

		test = reports.createTest("The following steps check 'QA Decision and Comments' execution")
				.assignAuthor(prop.getProperty("changeControlQADUserName"))
				.assignCategory(prop.getProperty("TestCaseName"));

//		loginPage.loginToAuthorizedEPIQApplication(prop.getProperty("processQADecisionComments"),
//				prop.getProperty("maintenanceCompanyCode").trim(), prop.getProperty("changeControlQADUserName"),
//				prop.getProperty("changeControlQADPWD"));

		changeControl.ccQADTransaction();
	}

	@Test(priority = 6)
	public void tcAcpETDInitiation() {

		test = reports.createTest(
				"The following steps check Extension of Target Date for 'Associate Process (Other Action Plan)’")
				.assignAuthor(prop.getProperty("changeControlLoginUserName"))
				.assignCategory(prop.getProperty("TestCaseName"));

//		loginPage.loginToAuthorizedEPIQApplication(prop.getProperty("etdInitiaton") + " to the Associate Process",
//				prop.getProperty("maintenanceCompanyCode").trim(),
//				prop.getProperty("changeControlLoginUserName").trim(),
//				prop.getProperty("changeControlLoginPWD").trim());

		extensionOfTargetDate.oaActionPlanETDInitiationTransaction();
	}

	@Test(priority = 7)
	public void tcAcpETD1stApproval() {

		test = reports.createTest(
				"The following steps check the 'Review’ transaction at 'Extension of Target Date 1st Approval’ transaction")
				.assignAuthor(prop.getProperty("changeControlLoginIHODReview"))
				.assignCategory(prop.getProperty("TestCaseName"));

//		loginPage.loginToAuthorizedEPIQApplication(prop.getProperty("etdReview") + " to the Associate Process",
//				prop.getProperty("maintenanceCompanyCode").trim(),
//				prop.getProperty("changeControlLoginIHODReview").trim(),
//				prop.getProperty("changeControlLoginIHODPWD").trim());

		extensionOfTargetDate.oaActionPlanETDReviewTransaction();
	}

	@Test(priority = 8)
	public void tcAcpETD2ndApproval() {

		test = reports.createTest(
				"The following steps check the 'Approve’ transaction at 'Extension of Target Date 2nd Approval’ transaction")
				.assignAuthor(prop.getProperty("changeControlLoginQAReview"))
				.assignCategory(prop.getProperty("TestCaseName"));

//		loginPage.loginToAuthorizedEPIQApplication(prop.getProperty("etdApprove") + " to the Associate Process",
//				prop.getProperty("maintenanceCompanyCode").trim(),
//				prop.getProperty("changeControlLoginQAReview").trim(),
//				prop.getProperty("changeControlLoginQAPWD").trim());

		extensionOfTargetDate.oaActionPlanETDApproveTransaction();
	}

}
