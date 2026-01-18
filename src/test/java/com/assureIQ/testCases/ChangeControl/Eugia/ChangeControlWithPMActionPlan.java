package com.assureIQ.testCases.ChangeControl.Eugia;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.assureIQ.pages.changeControl.ChangeControl;
import com.assureIQ.pages.pmPlan.PreventiveMaintenanceActionPlan;
import com.assureIQ.utils.ActionUtils;

public class ChangeControlWithPMActionPlan extends ActionUtils {

	private ChangeControl changeControl;
	private PreventiveMaintenanceActionPlan preventiveMaintenanceActionPlan;

	@BeforeTest
	public void initillizeObjects() {

		changeControl = new ChangeControl();
		preventiveMaintenanceActionPlan = new PreventiveMaintenanceActionPlan();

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

		changeControl.ccLoginIHodTransactionWithPM();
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
	public void tcChangeControlPMActionPlanLoginReviewed() {

		test = reports.createTest(
				"The following steps check the 'Review' transaction at 'Preventive Maintenance Action Plan Login 1st approval'")
				.assignAuthor(prop.getProperty("acpLogin1stUserName")).assignCategory(prop.getProperty("TestCaseName"));

		preventiveMaintenanceActionPlan.pmACPLoginReviewTransaction();
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 7)
	public void tcChangeControlPMActionPlanLoginApproved() {

		test = reports.createTest(
				"The following steps check 'Approve' transaction at 'Preventive Maintenance Action Plan Login 2nd Approval'")
				.assignAuthor(prop.getProperty("acpLogin2ndUserName")).assignCategory(prop.getProperty("TestCaseName"));

		preventiveMaintenanceActionPlan.pmACPLoginApprovalTransaction();
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 8)
	public void tcChangeControlPMActionPlanTaskAllocation() {

		test = reports.createTest("The following steps check 'Preventive Maintenance Action Plan Task Allocation'")
				.assignAuthor(prop.getProperty("acpTaskAllocationUserName"))
				.assignCategory(prop.getProperty("TestCaseName"));

		preventiveMaintenanceActionPlan.pmACPTaskAllocationTransaction();
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 9)
	public void tcChangeControlPMActionPlanExecution() {

		test = reports
				.createTest("The following steps check the 'Preventive Maintenance Action Plan Execution' Registration")
				.assignAuthor(prop.getProperty("acpExecutionUserName"))
				.assignCategory(prop.getProperty("TestCaseName"));

		preventiveMaintenanceActionPlan.pmACPTExecutionTransaction();
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 10)
	public void tcChangeControlPMActionPlanClsInitiation() {

		test = reports.createTest(
				"The following steps check the 'Preventive Maintenance Action Plan Closure' Registration Initiation")
				.assignAuthor(prop.getProperty("acpClosureUserName")).assignCategory(prop.getProperty("TestCaseName"));

		preventiveMaintenanceActionPlan.pmACPClosureTransaction();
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
