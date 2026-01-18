package com.assureIQ.testCases.ChangeControl.Eugia;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.assureIQ.pages.changeControl.ChangeControl;
import com.assureIQ.pages.dnPlan.DocumentationActionPlan;
import com.assureIQ.pages.tgPlan.TrainingActionPlan;
import com.assureIQ.utils.ActionUtils;

public class ChangeControlWithDNTGActionPlan extends ActionUtils {

	private ChangeControl changeControl;
	private DocumentationActionPlan documentationActionPlan;
	private TrainingActionPlan trainingActionPlan;

	@BeforeTest
	public void initillizeObjects() {

		changeControl = new ChangeControl();
		documentationActionPlan = new DocumentationActionPlan();
		trainingActionPlan = new TrainingActionPlan();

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

		changeControl.ccLoginIHodTransactionWithDNTG();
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
	public void tcChangeControlDNActionPlanLoginReviewed() {

		test = reports.createTest(
				"The following steps check the 'Review' transaction at 'Documentation Action Plan Login 1st approval'")
				.assignAuthor(prop.getProperty("acpLogin1stUserName")).assignCategory(prop.getProperty("TestCaseName"));

		documentationActionPlan.dnACPLoginReviewTransaction();
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 7)
	public void tcChangeControlDNActionPlanLoginApproved() {

		test = reports.createTest(
				"The following steps check 'Approve' transaction at 'Documentation Action Plan Login 2nd Approval'")
				.assignAuthor(prop.getProperty("acpLogin2ndUserName")).assignCategory(prop.getProperty("TestCaseName"));

		documentationActionPlan.dnACPLoginApprovalTransaction();
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 8)
	public void tcChangeControlDNActionPlanTaskAllocation() {

		test = reports.createTest("The following steps check 'Documentation Action Plan Task Allocation'")
				.assignAuthor(prop.getProperty("acpTaskAllocationUserName"))
				.assignCategory(prop.getProperty("TestCaseName"));

		documentationActionPlan.dnACPTaskAllocationTransaction();
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 9)
	public void tcChangeControlDNActionPlanExecution() {

		test = reports.createTest("The following steps check the 'Documentation Action Plan Execution' Registration")
				.assignAuthor(prop.getProperty("acpExecutionUserName"))
				.assignCategory(prop.getProperty("TestCaseName"));

		documentationActionPlan.dnACPTExecutionTransaction();
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 10)
	public void tcChangeControlDNActionPlanClsInitiation() {

		test = reports
				.createTest("The following steps check the 'Documentation Action Plan Closure' Registration Initiation")
				.assignAuthor(prop.getProperty("acpClosureUserName")).assignCategory(prop.getProperty("TestCaseName"));

		documentationActionPlan.dnACPClosureTransaction();
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 11)
	public void tcChangeControlTGActionPlanLoginReviewed() {

		test = reports.createTest(
				"The following steps check the 'Review' transaction at 'Training Action Plan Login 1st approval'")
				.assignAuthor(prop.getProperty("acpLogin1stUserName")).assignCategory(prop.getProperty("TestCaseName"));

		trainingActionPlan.tgACPLoginReviewTransaction();
	}
	// -------------------------------------------------------------------------- //

	@Test(priority = 12)
	public void tcChangeControlTGActionPlanLoginApproved() {

		test = reports
				.createTest(
						"The following steps check 'Approve' transaction at 'Training Action Plan Login 2nd Approval'")
				.assignAuthor(prop.getProperty("acpLogin2ndUserName")).assignCategory(prop.getProperty("TestCaseName"));

		trainingActionPlan.tgACPLoginApprovalTransaction();
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 13)
	public void tcChangeControlTGActionPlanTaskAllocation() {

		test = reports.createTest("The following steps check 'Training Action Plan Task Allocation'")
				.assignAuthor(prop.getProperty("acpTaskAllocationUserName"))
				.assignCategory(prop.getProperty("TestCaseName"));

		trainingActionPlan.tgACPTaskAllocationTransaction();
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 14)
	public void tcChangeControlTGActionPlanExeInitiation() {

		test = reports
				.createTest("The following steps check the 'Training Action Plan Execution' Registration Initiation")
				.assignAuthor(prop.getProperty("acpExecutionUserName"))
				.assignCategory(prop.getProperty("TestCaseName"));

		trainingActionPlan.tgACPTExecutionInitiationTransaction();
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 15)
	public void tcChangeControlTGActionPlanExeReview() {

		test = reports.createTest("The following steps check the 'Training Action Plan Execution' Registration Review")
				.assignAuthor(prop.getProperty("acpExe1stUserName")).assignCategory(prop.getProperty("TestCaseName"));

		trainingActionPlan.tgACPTExecutionReviewTransaction();
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 16)
	public void tcChangeControlTGActionPlanExeApproval() {

		test = reports
				.createTest("The following steps check the 'Training Action Plan Execution' Registration Approval")
				.assignAuthor(prop.getProperty("acpExe2ndUserName")).assignCategory(prop.getProperty("TestCaseName"));

		trainingActionPlan.tgACPTExecutionApprovalTransaction();
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 17)
	public void tcChangeControlTGActionPlanClsInitiation() {

		test = reports
				.createTest("The following steps check the 'Training Action Plan Closure' Registration Initiation")
				.assignAuthor(prop.getProperty("acpClosureUserName")).assignCategory(prop.getProperty("TestCaseName"));

		trainingActionPlan.tgACPClosureTransaction();
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 18)
	public void tcChangeControlClosureInitiation() {

		test = reports
				.createTest("The following steps check the Change Control Closure Registration Initiation' transaction")
				.assignAuthor(prop.getProperty("changeControlClsUserName"))
				.assignCategory(prop.getProperty("TestCaseName"));

		changeControl.ccClosureInitiationTransaction();
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 19)
	public void tcChangeControlClosureApproval() {

		test = reports
				.createTest("The following steps check the Approve' transaction at Change Control Closure Approval'")
				.assignAuthor(prop.getProperty("changeControlClsReviewerUserName"))
				.assignCategory(prop.getProperty("TestCaseName"));

		changeControl.ccClosureApprovalTransaction();
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 20)
	public void tcChangeControlClosureApproval2() {

		test = reports
				.createTest("The following steps check the Approve' transaction at Change Control Closure Approval'")
				.assignAuthor(prop.getProperty("changeControlClsApproverUserName"))
				.assignCategory(prop.getProperty("TestCaseName"));

		changeControl.ccClosure2ApprovalTransaction();
	}
}
