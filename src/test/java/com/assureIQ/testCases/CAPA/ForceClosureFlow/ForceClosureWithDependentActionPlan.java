package com.assureIQ.testCases.CAPA.ForceClosureFlow;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.assureIQ.pages.capa.CAPA;
import com.assureIQ.pages.capa.ForceClosure;
import com.assureIQ.pages.dnPlan.DocumentationActionPlan;
import com.assureIQ.pages.tgPlan.TrainingActionPlan;
import com.assureIQ.utils.ActionUtils;

public class ForceClosureWithDependentActionPlan extends ActionUtils {

	private CAPA capa;
	private DocumentationActionPlan documentationActionPlan;
	private TrainingActionPlan trainingActionPlan;
	private ForceClosure forceClosure;

	@BeforeTest
	public void initillizeObjects() {

		capa = new CAPA();
		documentationActionPlan = new DocumentationActionPlan();
		trainingActionPlan = new TrainingActionPlan();

		forceClosure = new ForceClosure();

		reportConfiguration("CAPAFCExecutionReportName", "ProductName", "ProductVersion_310", "ProductCode",
				"maintenanceUrl");
	}

	@Test(priority = 1)
	public void tcCAPALoginInitiation() {

		n = 0;
		screenshotCounter = 0;

		test = reports.createTest("The following steps check the CAPA Login Registration Initiation")
				.assignAuthor(prop.getProperty("capaLoginUserName")).assignCategory(prop.getProperty("TestCaseName"));

		capa.capaLoginInitiationWithMandatoryTGDependentDN();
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
	public void tcCAPADNActionPlanLoginReviewed() {

		test = reports.createTest(
				"The following steps check the 'Review' transaction at 'Documentation Action Plan Login 1st approval'")
				.assignAuthor(prop.getProperty("acpLogin1stUserName")).assignCategory(prop.getProperty("TestCaseName"));

		documentationActionPlan.dnACPLoginReviewTransaction();
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 7)
	public void tcCAPADNActionPlanLoginApproved() {

		test = reports.createTest(
				"The following steps check 'Approve' transaction at 'Documentation Action Plan Login 2nd Approval'")
				.assignAuthor(prop.getProperty("acpLogin2ndUserName")).assignCategory(prop.getProperty("TestCaseName"));

		documentationActionPlan.dnACPLoginApprovalTransaction();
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

		documentationActionPlan.dnACPTaskAllocationMyTaskWithNoData();
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 11)
	public void tcVerifyTGACPLoginReviewMyTask() {

		test = reports.createTest(
				"The following steps check the 'Review' transaction at 'Training Action Plan Login 1st approval'")
				.assignAuthor(prop.getProperty("acpLogin1stUserName")).assignCategory(prop.getProperty("TestCaseName"));

		trainingActionPlan.tgACPLoginReviewWithData();
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 12)
	public void tcVerifyCAPAClosureInitiationMyTask() {

		test = reports.createTest("The following steps check the 'CAPA Closure Registration Initiation' transaction")
				.assignAuthor(prop.getProperty("capaClsUserName")).assignCategory(prop.getProperty("TestCaseName"));

		capa.capaClosureMyTaskWithNoData();
	}
}
