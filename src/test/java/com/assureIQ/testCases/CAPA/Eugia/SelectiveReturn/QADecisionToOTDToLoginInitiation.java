package com.assureIQ.testCases.CAPA.Eugia.SelectiveReturn;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.assureIQ.pages.capa.CAPA;
import com.assureIQ.pages.capa.SelectiveReturn;
import com.assureIQ.utils.ActionUtils;

public class QADecisionToOTDToLoginInitiation extends ActionUtils {

	private CAPA capa;
	private SelectiveReturn selectiveReturn;

	@BeforeTest
	public void initillizeObjects() {

		capa = new CAPA();
		selectiveReturn = new SelectiveReturn();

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

		capa.capaLoginInitiationTransaction();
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
	public void tcCAPAQADSROtherDepartment() {

		test = reports.createTest("The following steps check 'QA Decision and Comments' execution")
				.assignAuthor(prop.getProperty("capaQADUserName")).assignCategory(prop.getProperty("TestCaseName"));

		selectiveReturn.capaQADSROtherDepartmentTransaction();
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 6)
	public void tcCAPADept1SRLoginInitiation() {

		test = reports
				.createTest("The following steps check the 'Other Department Comments-Manufacturing' task execution")
				.assignAuthor(prop.getProperty("capaDept1UserName")).assignCategory(prop.getProperty("TestCaseName"));

		selectiveReturn.capaOTDSRLoginInitiationTransaction();
	}

	@Test(priority = 7)
	public void tcCAPALoginReInitiation() {

		test = reports.createTest("The following steps check the 'CAPA Login Re-Initiation' transaction")
				.assignAuthor(prop.getProperty("capaLoginUserName")).assignCategory(prop.getProperty("TestCaseName"));

		capa.capaLoginReInitiationTransaction();
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 8)
	public void tcCAPALoginReIHODReview() {

		test = reports.createTest("The following steps check the 'Re Review' transaction at 'CAPA Login 1st Approval'")
				.assignAuthor(prop.getProperty("capaLoginIHODReview")).assignCategory(prop.getProperty("TestCaseName"));

		capa.capaLoginReIHODTransaction();
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 9)
	public void tcCAPALoginReQAReviewComments() {

		test = reports.createTest("The following steps check the 'Approve' transaction at 'CAPA Login 2nd Approval'")
				.assignAuthor(prop.getProperty("capaLoginQAReview")).assignCategory(prop.getProperty("TestCaseName"));

		capa.capaLoginReQAReviewTransaction();
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 10)
	public void tcCAPADept1ReInitiation() {

		test = reports
				.createTest("The following steps check the 'Other Department Comments-Manufacturing' task execution")
				.assignAuthor(prop.getProperty("capaDept1UserName")).assignCategory(prop.getProperty("TestCaseName"));

		capa.capaOTDTransaction();
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 11)
	public void tcCAPAQADInitiaton() {

		test = reports.createTest("The following steps check 'QA Decision and Comments' execution")
				.assignAuthor(prop.getProperty("capaQADUserName")).assignCategory(prop.getProperty("TestCaseName"));

		capa.capaQADTransaction();
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 12)
	public void tcCAPAClosureInitiation() {

		test = reports.createTest("The following steps check the CAPA Closure Registration Initiation' transaction")
				.assignAuthor(prop.getProperty("capaClsUserName")).assignCategory(prop.getProperty("TestCaseName"));

		capa.capaClosureInitiationTransaction();
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 13)
	public void tcCAPAClosureQAApproval() {

		test = reports.createTest("The following steps check the Approve' transaction at CAPA Closure Approval'")
				.assignAuthor(prop.getProperty("capaClsApproverUserName"))
				.assignCategory(prop.getProperty("TestCaseName"));

		capa.capaClosureApprovalTransaction();
	}
}
