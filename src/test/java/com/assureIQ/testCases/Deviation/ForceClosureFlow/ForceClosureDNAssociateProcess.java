package com.assureIQ.testCases.Deviation.ForceClosureFlow;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.assureIQ.pages.deviation.Deviation;
import com.assureIQ.pages.deviation.ForceClosure;
import com.assureIQ.pages.dnPlan.DocumentationActionPlan;
import com.assureIQ.utils.ActionUtils;

public class ForceClosureDNAssociateProcess extends ActionUtils {

	private Deviation deviation;
	private ForceClosure forceClosure;
	private DocumentationActionPlan dnActionPlan;

	@BeforeTest
	public void initillizeObjects() {

		deviation = new Deviation();
		forceClosure = new ForceClosure();
		dnActionPlan = new DocumentationActionPlan();

		reportConfiguration("DevFCExecutionReportName", "ProductName", "ProductVersion_310", "ProductCode",
				"maintenanceUrl");
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 1)
	public void tcDevLoginInitiation() {

		n = 0;
		screenshotCounter = 0;

		test = reports.createTest("The following steps check the Deviation Login Registration Initiation")
				.assignAuthor(prop.getProperty("deviationLoginUserName"))
				.assignCategory(prop.getProperty("TestCaseName"));

		deviation.devLoginInitiationTransaction();
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 2)
	public void tcDevLoginIHODReview() {

		test = reports
				.createTest("The following steps check the 'Review' transaction at 'Deviation Login 1st Approval'")
				.assignAuthor(prop.getProperty("deviationLoginIHODReview"))
				.assignCategory(prop.getProperty("TestCaseName"));

		deviation.devLoginIHodTransactionWithMandatoryDN();
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 3)
	public void tcDevLoginQAReviewComments() {

		test = reports
				.createTest("The following steps check the 'Approve' transaction at 'Deviation Login 2nd Approval'")
				.assignAuthor(prop.getProperty("deviationLoginQAReview"))
				.assignCategory(prop.getProperty("TestCaseName"));

		deviation.devLoginQAReviewTransaction();
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 4)
	public void tcDevDept1Initiation() {

		test = reports
				.createTest("The following steps check the 'Other Department Comments-Manufacturing' task execution")
				.assignAuthor(prop.getProperty("deviationDept1UserName"))
				.assignCategory(prop.getProperty("TestCaseName"));

		deviation.devOTDTransaction();
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 5)
	public void tcDevQADInitiaton() {

		test = reports.createTest("The following steps check 'QA Decision and Comments' execution")
				.assignAuthor(prop.getProperty("devitionQADUserName")).assignCategory(prop.getProperty("TestCaseName"));

		deviation.devQADTransaction();
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 6)
	public void tcDeviationDNActionPlanLoginReviewed() {

		test = reports.createTest(
				"The following steps check the 'Review' transaction at 'Documentation Action Plan Login 1st approval'")
				.assignAuthor(prop.getProperty("acpLogin1stUserName")).assignCategory(prop.getProperty("TestCaseName"));

		dnActionPlan.dnACPLoginReviewTransaction();
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 7)
	public void tcDeviationDNActionPlanLoginApproved() {

		test = reports.createTest(
				"The following steps check 'Approve' transaction at 'Documentation Action Plan Login 2nd Approval'")
				.assignAuthor(prop.getProperty("acpLogin2ndUserName")).assignCategory(prop.getProperty("TestCaseName"));

		dnActionPlan.dnACPLoginApprovalTransaction();
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 8)
	public void tcDNFoceClosureInitiation() {

		test = reports.createTest(
				"The following steps check the 'Initiation' transaction of Documentation Action Plan Force closure")
				.assignAuthor(prop.getProperty("acpClosureUserName")).assignCategory(prop.getProperty("TestCaseName"));

		forceClosure.dnActionPlanFCInitiationTransaction();
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 9)
	public void tcDNFoceClosureApproval() {

		test = reports.createTest(
				"The following steps check the 'Approval' transaction of Documentation Action Plan Force closure")
				.assignAuthor(prop.getProperty("acpCls1stUserName")).assignCategory(prop.getProperty("TestCaseName"));

		forceClosure.dnActionPlanFCApprovalTransaction();
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 10)
	public void tcDNACPTaskAllocation() {

		test = reports.createTest("The following steps check 'Documentation Action Plan Task Allocation'")
				.assignAuthor(prop.getProperty("acpTaskAllocationUserName"))
				.assignCategory(prop.getProperty("TestCaseName"));

		dnActionPlan.dnACPTaskAllocationMyTaskWithNoData();
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 11)
	public void tcDeviationClosureInitiation() {

		test = reports
				.createTest("The following steps check the Deviation Closure Registration Initiation' transaction")
				.assignAuthor(prop.getProperty("deviationClsUserName"))
				.assignCategory(prop.getProperty("TestCaseName"));

		deviation.devClosureInitiationTransaction();
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 12)
	public void tcDeviationClosureQAApproval() {

		test = reports.createTest("The following steps check the Deviation Closure Registration Approval' transaction")
				.assignAuthor(prop.getProperty("deviationClsApproverUserName"))
				.assignCategory(prop.getProperty("TestCaseName"));

		deviation.devClosureApprovalTransaction();
	}
}
