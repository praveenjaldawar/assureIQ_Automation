package com.assureIQ.testCases.ChangeControl.ActionsPlanFlow;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.assureIQ.pages.changeControl.ChangeControl;
import com.assureIQ.pages.qrmPlan.QualityRiskManagementActionPlan;
import com.assureIQ.utils.ActionUtils;

public class ChangeControlWithQRMActionPlan extends ActionUtils {

	private ChangeControl changeControl;
	private QualityRiskManagementActionPlan qualityRiskManagementActionPlan;

	@BeforeTest
	public void initillizeObjects() {

		changeControl = new ChangeControl();
		qualityRiskManagementActionPlan = new QualityRiskManagementActionPlan();

		reportConfiguration("CCExecutionReportName", "ProductName", "ProductVersion_310", "ProductCode",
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

		changeControl.ccLoginIHodTransactionWithQRM();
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
	public void tcChangeControlQRMActionPlanLoginReviewed() {

		test = reports.createTest(
				"The following steps check the 'Review' transaction at 'Quality Risk Management Action Plan Login 1st approval'")
				.assignAuthor(prop.getProperty("acpLogin1stUserName")).assignCategory(prop.getProperty("TestCaseName"));

		qualityRiskManagementActionPlan.qrmACPLoginReviewTransaction();
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 7)
	public void tcChangeControlQRMActionPlanLoginApproved() {

		test = reports.createTest(
				"The following steps check 'Approve' transaction at 'Quality Risk Management Action Plan Login 2nd Approval'")
				.assignAuthor(prop.getProperty("acpLogin2ndUserName")).assignCategory(prop.getProperty("TestCaseName"));

		qualityRiskManagementActionPlan.qrmACPLoginApprovalTransaction();
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 8)
	public void tcChangeControlQRMActionPlanTaskAllocation() {

		test = reports.createTest("The following steps check 'Quality Risk Management Action Plan Task Allocation'")
				.assignAuthor(prop.getProperty("acpTaskAllocationUserName"))
				.assignCategory(prop.getProperty("TestCaseName"));

		qualityRiskManagementActionPlan.qrmACPTaskAllocationTransaction();
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 9)
	public void tcChangeControlQRMActionPlanExecution() {

		test = reports
				.createTest(
						"The following steps check the 'Quality Risk Management Action Plan Execution' Registration")
				.assignAuthor(prop.getProperty("acpExecutionUserName"))
				.assignCategory(prop.getProperty("TestCaseName"));

		qualityRiskManagementActionPlan.qrmACPTExecutionTransaction();
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 10)
	public void tcChangeControlQRMActionPlanExeReview() {

		test = reports.createTest(
				"The following steps check the 'Review' transaction at 'Quality Risk Management Action Plan Execution'")
				.assignAuthor(prop.getProperty("acpExe1stUserName")).assignCategory(prop.getProperty("TestCaseName"));

		qualityRiskManagementActionPlan.qrmACPTExecutionTransaction();
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 11)
	public void tcChangeControlQRMActionPlanExeApproval() {

		test = reports.createTest(
				"The following steps check the 'Approve' transaction at 'Quality Risk Management Action Plan Execution'")
				.assignAuthor(prop.getProperty("acpExe2ndUserName")).assignCategory(prop.getProperty("TestCaseName"));

		qualityRiskManagementActionPlan.qrmACPTExecutionTransaction();
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 12)
	public void tcChangeControlQRMActionPlanClsInitiation() {

		test = reports.createTest(
				"The following steps check the 'Quality Risk Management Action Plan Closure' Registration Initiation")
				.assignAuthor(prop.getProperty("acpClosureUserName")).assignCategory(prop.getProperty("TestCaseName"));

		qualityRiskManagementActionPlan.qrmACPClosureTransaction();
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 13)
	public void tcChangeControlClosureInitiation() {

		test = reports
				.createTest("The following steps check the Change Control Closure Registration Initiation' transaction")
				.assignAuthor(prop.getProperty("changeControlClsUserName"))
				.assignCategory(prop.getProperty("TestCaseName"));

		changeControl.ccClosureInitiationTransaction();
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 14)
	public void tcChangeControlClosureQAApproval() {

		test = reports
				.createTest("The following steps check the Approve' transaction at Change Control Closure Approval'")
				.assignAuthor(prop.getProperty("changeControlClsApproverUserName"))
				.assignCategory(prop.getProperty("TestCaseName"));

		changeControl.ccClosureApprovalTransaction();
	}
}
