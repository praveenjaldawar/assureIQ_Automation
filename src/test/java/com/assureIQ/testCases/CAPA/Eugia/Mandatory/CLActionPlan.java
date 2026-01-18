package com.assureIQ.testCases.CAPA.Eugia.Mandatory;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.assureIQ.pages.capa.CAPA;
import com.assureIQ.pages.clPlan.CalibrationActionPlan;
import com.assureIQ.utils.ActionUtils;

public class CLActionPlan extends ActionUtils {

	private CAPA capa;
	private CalibrationActionPlan calibrationActionPlan;

	@BeforeTest
	public void initillizeObjects() {

		capa = new CAPA();
		calibrationActionPlan = new CalibrationActionPlan();

		reportConfiguration("CAPAExecutionReportName", "ProductName", "ProductVersion_310", "ProductCode",
				"maintenanceUrl");
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 1)
	public void tcCAPALoginInitiation() {

		n = 0;
		screenshotCounter = 0;

		test = reports.createTest("The following steps check the CAPA Login Registration Initiation")
				.assignAuthor(prop.getProperty("capaLoginUserName")).assignCategory(prop.getProperty("TestCaseName"));

		capa.capaLoginInitiationWithMandatoryCLActionPlan();
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 2)
	public void tcCAPALoginIHODReview() {

		test = reports.createTest("The following steps check the 'Review' transaction at 'CAPA Login 1st Approval'")
				.assignAuthor(prop.getProperty("capaLoginIHODReview")).assignCategory(prop.getProperty("TestCaseName"));

		capa.capaLoginIHODTransaction();
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 3)
	public void tcCAPALoginQAReviewComments() {

		test = reports.createTest("The following steps check the 'Approve' transaction at 'CAPA Login 2nd Approval'")
				.assignAuthor(prop.getProperty("capaLoginQAReview")).assignCategory(prop.getProperty("TestCaseName"));

		capa.capaLoginQAReviewTransaction();
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 4)
	public void tcCAPADept1Initiation() {

		test = reports
				.createTest("The following steps check the 'Other Department Comments-Manufacturing' task execution")
				.assignAuthor(prop.getProperty("capaDept1UserName")).assignCategory(prop.getProperty("TestCaseName"));

		capa.capaOTDTransaction();
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 5)
	public void tcCAPAQADInitiaton() {

		test = reports.createTest("The following steps check 'QA Decision and Comments' execution")
				.assignAuthor(prop.getProperty("capaQADUserName")).assignCategory(prop.getProperty("TestCaseName"));

		capa.capaQADTransaction();
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 6)
	public void tcCAPACLActionPlanLoginReviewed() {

		test = reports.createTest(
				"The following steps check the 'Review' transaction at 'Calibration Action Plan Login 1st approval'")
				.assignAuthor(prop.getProperty("acpLogin1stUserName")).assignCategory(prop.getProperty("TestCaseName"));

		calibrationActionPlan.clACPLoginReviewTransaction();
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 7)
	public void tcCAPACLActionPlanLoginApproved() {

		test = reports.createTest(
				"The following steps check 'Approve' transaction at 'Calibration Action Plan Login 2nd Approval'")
				.assignAuthor(prop.getProperty("acpLogin2ndUserName")).assignCategory(prop.getProperty("TestCaseName"));

		calibrationActionPlan.clACPLoginApprovalTransaction();
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 8)
	public void tcCAPACLActionPlanTaskAllocation() {

		test = reports.createTest("The following steps check 'Calibration Action Plan Task Allocation'")
				.assignAuthor(prop.getProperty("acpTaskAllocationUserName"))
				.assignCategory(prop.getProperty("TestCaseName"));

		calibrationActionPlan.clACPTaskAllocationTransaction();
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 9)
	public void tcCAPACLActionPlanExecution() {

		test = reports.createTest("The following steps check the 'Calibration Action Plan Execution' Registration")
				.assignAuthor(prop.getProperty("acpExecutionUserName"))
				.assignCategory(prop.getProperty("TestCaseName"));

		calibrationActionPlan.clACPTExecutionTransaction();
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 10)
	public void tcCAPACLActionPlanClsInitiation() {

		test = reports
				.createTest("The following steps check the 'Calibration Action Plan Closure' Registration Initiation")
				.assignAuthor(prop.getProperty("acpClosureUserName")).assignCategory(prop.getProperty("TestCaseName"));

		calibrationActionPlan.clACPClosureTransaction();
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 11)
	public void tcCAPAClosureInitiation() {

		test = reports.createTest("The following steps check the CAPA Closure Registration Initiation' transaction")
				.assignAuthor(prop.getProperty("capaClsUserName")).assignCategory(prop.getProperty("TestCaseName"));

		capa.capaClosureInitiationTransaction();
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 12)
	public void tcCAPAClosureQAApproval() {

		test = reports.createTest("The following steps check the 'Review' transaction at CAPA Closure'")
				.assignAuthor(prop.getProperty("capaClsReviewerUserName"))
				.assignCategory(prop.getProperty("TestCaseName"));

		capa.capaClosureApprovalTransaction();
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 13)
	public void tcCAPAClosureQAApproval2() {

		test = reports.createTest("The following steps check the Approve' transaction at CAPA Closure Approval'")
				.assignAuthor(prop.getProperty("capaClsApproverUserName"))
				.assignCategory(prop.getProperty("TestCaseName"));

		capa.capaClosureApproval2Transaction();
	}
}
