package com.assureIQ.testCases.ChangeControl.ForceClosureFlow;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.assureIQ.pages.arPlan.AreaActionPlan;
import com.assureIQ.pages.changeControl.ChangeControl;
import com.assureIQ.pages.changeControl.ForceClosure;
import com.assureIQ.utils.ActionUtils;

public class ForceClosureARAssociateProcess extends ActionUtils {

	private ChangeControl changeControl;
	private AreaActionPlan areaActionPlan;
	private ForceClosure forceClosure;

	@BeforeTest
	public void initillizeObjects() {

		changeControl = new ChangeControl();
		areaActionPlan = new AreaActionPlan();
		forceClosure = new ForceClosure();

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
	public void tcChangeControlARActionPlanLoginReviewed() {

		test = reports
				.createTest(
						"The following steps check the 'Review' transaction at 'Area Action Plan Login 1st approval'")
				.assignAuthor(prop.getProperty("acpLogin1stUserName")).assignCategory(prop.getProperty("TestCaseName"));

		areaActionPlan.arACPLoginReviewTransaction();
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 7)
	public void tcChangeControlARActionPlanLoginApproved() {

		test = reports
				.createTest("The following steps check 'Approve' transaction at 'Area Action Plan Login 2nd Approval'")
				.assignAuthor(prop.getProperty("acpLogin2ndUserName")).assignCategory(prop.getProperty("TestCaseName"));

		areaActionPlan.arACPLoginApprovalTransaction();
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 8)
	public void tcARFoceClosureInitiation() {

		test = reports.createTest("The following steps check the initiation of Documentation Action Plan Force closure")
				.assignAuthor(prop.getProperty("acpClosureUserName")).assignCategory(prop.getProperty("TestCaseName"));

		forceClosure.dnActionPlanFCInitiationTransaction();
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 9)
	public void tcARFoceClosureApproval() {

		test = reports.createTest("The following steps check the 'Approve' transaction at Force Closure-DN Approval")
				.assignAuthor(prop.getProperty("acpCls1stUserName")).assignCategory(prop.getProperty("TestCaseName"));

		forceClosure.dnActionPlanFCApprovalTransaction();
	}
}
