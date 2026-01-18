package com.assureIQ.testCases.CAPA.ForceClosureFlow;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.assureIQ.pages.capa.CAPA;
import com.assureIQ.pages.capa.ForceClosure;
import com.assureIQ.pages.dnPlan.DocumentationActionPlan;
import com.assureIQ.utils.ActionUtils;

public class ForceClosureApproveToMainProcessWithActionPlan extends ActionUtils {

	private CAPA capa;
	private DocumentationActionPlan documentationActionPlan;
	private ForceClosure forceClosure;

	@BeforeTest
	public void initillizeObjects() {

		capa = new CAPA();
		documentationActionPlan = new DocumentationActionPlan();
		forceClosure = new ForceClosure();

		reportConfiguration("CAPAFCExecutionReportName", "ProductName", "ProductVersion_310", "ProductCode",
				"maintenanceUrl");
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 1)
	public void tcCAPALoginInitiation() {

		n = 0;
		screenshotCounter = 0;

		test = reports.createTest("The following steps check the CAPA Login Registration Initiation")
				.assignAuthor(prop.getProperty("capaLoginUserName")).assignCategory(prop.getProperty("TestCaseName"));

		capa.capaLoginInitiationWithMandatoryDNActionPlan();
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
	public void tcFoceClosureInitiation() {

		test = reports.createTest("The following steps check the 'Initiation' of CAPA Force closure")
				.assignAuthor(prop.getProperty("capaClsUserName")).assignCategory(prop.getProperty("TestCaseName"));

		forceClosure.mainProcessFCInitiationTransaction();
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 7)
	public void tcFoceClosureApprove() {

		test = reports.createTest("The following steps check the 'Approval' of CAPA Force closure")
				.assignAuthor(prop.getProperty("capaClsApproverUserName"))
				.assignCategory(prop.getProperty("TestCaseName"));

		forceClosure.mainProcessFCApprovalTransaction();
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 8)
	public void tcVerifyDNACPLoginReviewMyTask() {

		test = reports.createTest("The following steps check 'Documentation Action Plan Task Allocation'")
				.assignAuthor(prop.getProperty("acpLogin1stUserName")).assignCategory(prop.getProperty("TestCaseName"));

		documentationActionPlan.dnACPLoginReviewMyTaskWithNoData();
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 9)
	public void tcVerifyCAPAClosureInitiationMyTask() {

		test = reports.createTest("The following steps check the 'CAPA Closure Registration Initiation' transaction")
				.assignAuthor(prop.getProperty("capaClsUserName")).assignCategory(prop.getProperty("TestCaseName"));

		capa.capaClosureMyTaskWithNoData();
	}
}
