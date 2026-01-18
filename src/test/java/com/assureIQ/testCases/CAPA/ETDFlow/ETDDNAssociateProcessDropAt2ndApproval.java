package com.assureIQ.testCases.CAPA.ETDFlow;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.assureIQ.pages.capa.CAPA;
import com.assureIQ.pages.capa.ExtensionOfTargetDate;
import com.assureIQ.pages.dnPlan.DocumentationActionPlan;
import com.assureIQ.utils.ActionUtils;

public class ETDDNAssociateProcessDropAt2ndApproval extends ActionUtils {

	private CAPA capa;
	private ExtensionOfTargetDate extensionOfTargetDate;
	private DocumentationActionPlan documentationActionPlan;

	@BeforeTest
	public void initillizeObjects() {

		capa = new CAPA();
		extensionOfTargetDate = new ExtensionOfTargetDate();
		documentationActionPlan = new DocumentationActionPlan();

		reportConfiguration("CAPAETDExecutionReportName", "ProductName", "ProductVersion_310", "ProductCode",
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
	public void tcAcpETDInitiation() {

		test = reports.createTest(
				"The following steps check Extension of Target Date for 'Associate Process (Documentation Action Plan)’")
				.assignAuthor(prop.getProperty("capaLoginUserName")).assignCategory(prop.getProperty("TestCaseName"));

		extensionOfTargetDate.dnActionPlanETDInitiationTransaction();
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 7)
	public void tcAcpETD1stApproval() {

		test = reports.createTest(
				"The following steps check the 'Review’ transaction at 'Extension of Target Date 1st Approval’ transaction")
				.assignAuthor(prop.getProperty("capaLoginIHODReview")).assignCategory(prop.getProperty("TestCaseName"));

		extensionOfTargetDate.dnActionPlanETDReviewTransaction();
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 8)
	public void tcAcpETD2ndApprovalDrop() {

		test = reports.createTest(
				"The following steps check the 'Approve’ transaction at 'Extension of Target Date 2nd Approval’ transaction")
				.assignAuthor(prop.getProperty("capaLoginQAReview")).assignCategory(prop.getProperty("TestCaseName"));

		extensionOfTargetDate.etd2ndApprovalDropTransaction();
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 9)
	public void tcCAPADNAcpLoginReviewedReturn() {

		test = reports.createTest(
				"The following steps check the 'Return' transaction at 'Documentation Action Plan Login 1st approval'")
				.assignAuthor(prop.getProperty("acpLogin1stUserName")).assignCategory(prop.getProperty("TestCaseName"));

		documentationActionPlan.dnACPLoginReviewReturnTransaction();
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 10)
	public void tcCAPADNAcpLoginReInitiation() {

		test = reports
				.createTest(
						"The following steps check the 'ReInitiation' transaction at 'Documentation Action Plan Login'")
				.assignAuthor(prop.getProperty("capaLoginUserName")).assignCategory(prop.getProperty("TestCaseName"));

		documentationActionPlan.verifyCAPADNAcpLoginReInitiationAfterDrop();
	}
}
