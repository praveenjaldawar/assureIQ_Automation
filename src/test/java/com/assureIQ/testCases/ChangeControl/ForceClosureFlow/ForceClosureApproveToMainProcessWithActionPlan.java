package com.assureIQ.testCases.ChangeControl.ForceClosureFlow;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.assureIQ.pages.changeControl.ChangeControl;
import com.assureIQ.pages.changeControl.ForceClosure;
import com.assureIQ.pages.dnPlan.DocumentationActionPlan;
import com.assureIQ.utils.ActionUtils;

public class ForceClosureApproveToMainProcessWithActionPlan extends ActionUtils {

	private ChangeControl changeControl;
	private ForceClosure forceClosure;
	private DocumentationActionPlan dnActionPlan;

	@BeforeTest
	public void initillizeObjects() {

		changeControl = new ChangeControl();
		forceClosure = new ForceClosure();
		dnActionPlan = new DocumentationActionPlan();

		reportConfiguration("CCFCExecutionReportName", "ProductName", "ProductVersion_310", "ProductCode",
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
	public void tcFoceClosureInitiation() {

		test = reports.createTest("The following steps check the initiation of Documentation Action Plan Force closure")
				.assignAuthor(prop.getProperty("acpClosureUserName")).assignCategory(prop.getProperty("TestCaseName"));

		forceClosure.mainProcessFCInitiationTransaction();
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 7)
	public void tcFoceClosureApprove() {

		test = reports.createTest("The following steps check the initiation of Documentation Action Plan Force closure")
				.assignAuthor(prop.getProperty("acpClosureUserName")).assignCategory(prop.getProperty("TestCaseName"));

		forceClosure.mainProcessFCApprovalTransaction();
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 8)
	public void tcVerifyDNACPLoginReviewMyTask() {

		test = reports.createTest("The following steps check the initiation of Documentation Action Plan Force closure")
				.assignAuthor(prop.getProperty("acpClosureUserName")).assignCategory(prop.getProperty("TestCaseName"));

		dnActionPlan.dnACPLoginReviewMyTaskWithNoData();
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 9)
	public void tcVerifyCCClosureInitiationMyTask() {

		test = reports.createTest("The following steps check the initiation of Documentation Action Plan Force closure")
				.assignAuthor(prop.getProperty("acpClosureUserName")).assignCategory(prop.getProperty("TestCaseName"));

		changeControl.ccClosureMyTaskWithNoData();
	}
}
