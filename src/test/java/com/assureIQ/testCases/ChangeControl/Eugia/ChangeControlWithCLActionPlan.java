package com.assureIQ.testCases.ChangeControl.Eugia;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.assureIQ.pages.changeControl.ChangeControl;
import com.assureIQ.pages.clPlan.CalibrationActionPlan;
import com.assureIQ.utils.ActionUtils;

public class ChangeControlWithCLActionPlan extends ActionUtils {

	private ChangeControl changeControl;
	private CalibrationActionPlan calibrationActionPlan;

	@BeforeTest
	public void initillizeObjects() {

		changeControl = new ChangeControl();
		calibrationActionPlan = new CalibrationActionPlan();

		reportConfiguration("CCExecutionReportName", "ProductName", "ProductVersion_310", "ProductCode",
				"maintenanceUrl");
	}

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

		changeControl.ccLoginIHodTransactionWithCL();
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
	public void tcChangeControlCLActionPlanLoginReviewed() {

		test = reports.createTest(
				"The following steps check the 'Review' transaction at 'Calibration Action Plan Login 1st approval'")
				.assignAuthor(prop.getProperty("acpLogin1stUserName")).assignCategory(prop.getProperty("TestCaseName"));

		calibrationActionPlan.clACPLoginReviewTransaction();
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 7)
	public void tcChangeControlCLActionPlanLoginApproved() {

		test = reports.createTest(
				"The following steps check 'Approve' transaction at 'Calibration Action Plan Login 2nd Approval'")
				.assignAuthor(prop.getProperty("acpLogin2ndUserName")).assignCategory(prop.getProperty("TestCaseName"));

		calibrationActionPlan.clACPLoginApprovalTransaction();
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 8)
	public void tcChangeControlCLActionPlanTaskAllocation() {

		test = reports.createTest("The following steps check 'Calibration Action Plan Task Allocation'")
				.assignAuthor(prop.getProperty("acpTaskAllocationUserName"))
				.assignCategory(prop.getProperty("TestCaseName"));

		calibrationActionPlan.clACPTaskAllocationTransaction();
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 9)
	public void tcChangeControlCLActionPlanExecution() {

		test = reports.createTest("The following steps check the 'Calibration Action Plan Execution' Registration")
				.assignAuthor(prop.getProperty("acpExecutionUserName"))
				.assignCategory(prop.getProperty("TestCaseName"));

		calibrationActionPlan.clACPTExecutionTransaction();
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 10)
	public void tcChangeControlCLActionPlanClsInitiation() {

		test = reports
				.createTest("The following steps check the 'Calibration Action Plan Closure' Registration Initiation")
				.assignAuthor(prop.getProperty("acpClosureUserName")).assignCategory(prop.getProperty("TestCaseName"));

		calibrationActionPlan.clACPClosureTransaction();
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 11)
	public void tcChangeControlClosureInitiation() {

		test = reports
				.createTest("The following steps check the Change Control Closure Registration Initiation' transaction")
				.assignAuthor(prop.getProperty("changeControlClsUserName"))
				.assignCategory(prop.getProperty("TestCaseName"));

		changeControl.ccClosureInitiationTransaction();
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 12)
	public void tcChangeControlClosureApproval() {

		test = reports
				.createTest("The following steps check the Approve' transaction at Change Control Closure Approval'")
				.assignAuthor(prop.getProperty("changeControlClsReviewerUserName"))
				.assignCategory(prop.getProperty("TestCaseName"));

		changeControl.ccClosureApprovalTransaction();
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 13)
	public void tcChangeControlClosureApproval2() {

		test = reports
				.createTest("The following steps check the Approve' transaction at Change Control Closure Approval'")
				.assignAuthor(prop.getProperty("changeControlClsApproverUserName"))
				.assignCategory(prop.getProperty("TestCaseName"));

		changeControl.ccClosure2ApprovalTransaction();
	}
}
