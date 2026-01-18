package com.assureIQ.testCases.ChangeControl.ETDFlow;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.assureIQ.pages.changeControl.ChangeControl;
import com.assureIQ.pages.changeControl.ExtensionOfTargetDate;
import com.assureIQ.pages.dnPlan.DocumentationActionPlan;
import com.assureIQ.utils.ActionUtils;

public class ETDDNAssociateProcessDropAt2ndApproval extends ActionUtils {

	private ChangeControl changeControl;
	private ExtensionOfTargetDate extensionOfTargetDate;
	private DocumentationActionPlan documentationActionPlan;

	@BeforeTest
	public void initillizeObjects() {

		changeControl = new ChangeControl();
		extensionOfTargetDate = new ExtensionOfTargetDate();
		documentationActionPlan = new DocumentationActionPlan();

		reportConfiguration("CCETDExecutionReportName", "ProductName", "ProductVersion_310", "ProductCode",
				"maintenanceUrl");
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 1)
	public void tcCCLoginInitiation() {

		n = 0;
		screenshotCounter = 0;

		test = reports.createTest("The following steps check the Change Control Registration")
				.assignAuthor(prop.getProperty("changeControlLoginUserName"))
				.assignCategory(prop.getProperty("TestCaseName"));

		changeControl.ccLoginInitiationTransaction();
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 2)
	public void tcCCLoginIHODReview() {

		test = reports
				.createTest("The following steps check the 'Review' transaction at 'Change Control Login 1st Approval'")
				.assignAuthor(prop.getProperty("changeControlLoginIHODReview"))
				.assignCategory(prop.getProperty("TestCaseName"));

		changeControl.ccLoginIHodTransactionWithDN();
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 3)
	public void tcCCLoginQAReviewComments() {

		test = reports
				.createTest(
						"The following steps check the 'Approve' transaction at 'Change Control Login 2nd Approval'")
				.assignAuthor(prop.getProperty("changeControlLoginQAReview"))
				.assignCategory(prop.getProperty("TestCaseName"));

		changeControl.ccLoginQAReviewTransaction();
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 4)
	public void tcCCDept1Initiation() {

		test = reports
				.createTest("The following steps check the 'Other Department Comments-Manufacturing' task execution")
				.assignAuthor(prop.getProperty("changeControlDept1UserName"))
				.assignCategory(prop.getProperty("TestCaseName"));

		changeControl.ccOTDTransaction();
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 5)
	public void tcCCQADInitiaton() {

		test = reports.createTest("The following steps check 'QA Decision and Comments' execution")
				.assignAuthor(prop.getProperty("changeControlQADUserName"))
				.assignCategory(prop.getProperty("TestCaseName"));

		changeControl.ccQADTransaction();
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 6)
	public void tcAcpETDInitiation() {

		test = reports.createTest(
				"The following steps check Extension of Target Date for 'Associate Process (Documentation Action Plan)’")
				.assignAuthor(prop.getProperty("changeControlLoginUserName"))
				.assignCategory(prop.getProperty("TestCaseName"));

		extensionOfTargetDate.dnActionPlanETDInitiationTransaction();
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 7)
	public void tcAcpETD1stApproval() {

		test = reports.createTest(
				"The following steps check the 'Review’ transaction at 'Extension of Target Date 1st Approval’ transaction")
				.assignAuthor(prop.getProperty("changeControlLoginIHODReview"))
				.assignCategory(prop.getProperty("TestCaseName"));

		extensionOfTargetDate.dnActionPlanETDReviewTransaction();
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 8)
	public void tcAcpETD2ndApprovalDrop() {

		test = reports.createTest(
				"The following steps check the 'Approve’ transaction at 'Extension of Target Date 2nd Approval’ transaction")
				.assignAuthor(prop.getProperty("changeControlLoginQAReview"))
				.assignCategory(prop.getProperty("TestCaseName"));

		extensionOfTargetDate.etd2ndApprovalDropTransaction();
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 9)
	public void tcCCDNActionPlanLoginReviewReturn() {

		test = reports
				.createTest("The following steps check the 'Review' transaction at 'Documentation Action Plan Login'")
				.assignAuthor(prop.getProperty("acpLogin1stUserName")).assignCategory(prop.getProperty("TestCaseName"));

		documentationActionPlan.dnACPLoginReviewReturnTransaction();
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 10)
	public void tcCCDNActionPlanLoginReInitiation() {

		test = reports.createTest(
				"The following steps check the 'Re-Initiation' transaction at 'Documentation Action Plan Login'")
				.assignAuthor(prop.getProperty("changeControlLoginIHODReview"))
				.assignCategory(prop.getProperty("TestCaseName"));

		documentationActionPlan.verifyCCDNAcpLoginReInitiationAfterDrop();
	}
}
