package com.assureIQ.testCases.CAPA.ETDFlow;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.assureIQ.pages.capa.CAPA;
import com.assureIQ.pages.capa.ExtensionOfTargetDate;
import com.assureIQ.utils.ActionUtils;

public class ETDReturnReInitiation extends ActionUtils {

	private CAPA capa;
	private ExtensionOfTargetDate extensionOfTargetDate;

	@BeforeTest
	public void initillizeObjects() {

		capa = new CAPA();
		extensionOfTargetDate = new ExtensionOfTargetDate();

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

		capa.capaLoginInitiationTransaction();
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 2)
	public void tcMainProcessETDInitiation() {

		test = reports.createTest("The following steps check Extension of Target Date for 'Main Process (CAPA)'")
				.assignAuthor(prop.getProperty("capaLoginUserName")).assignCategory(prop.getProperty("TestCaseName"));

		extensionOfTargetDate.mainProcessETDInitiationTransaction();
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 3)
	public void tcMainProcessETDReturn1stApproval() {

		test = reports.createTest(
				"The following steps check the 'Review' transaction at 'Extension of Target Date 1st Approval' transaction")
				.assignAuthor(prop.getProperty("capaLoginIHODReview")).assignCategory(prop.getProperty("TestCaseName"));

		extensionOfTargetDate.mainProcessETDReviewReturnTransaction();
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 4)
	public void tcMainProcessETDReInitiation() {

		test = reports.createTest(
				"The following steps check the 'Review' transaction at 'Extension of Target Date 1st Approval' transaction")
				.assignAuthor(prop.getProperty("capaLoginUserName")).assignCategory(prop.getProperty("TestCaseName"));

		extensionOfTargetDate.mainProcessETDReInitiationTransaction();
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 5)
	public void tcMainProcessETD1stApproval() {

		test = reports.createTest(
				"The following steps check the 'Review' transaction at 'Extension of Target Date 1st Approval' transaction")
				.assignAuthor(prop.getProperty("capaLoginIHODReview")).assignCategory(prop.getProperty("TestCaseName"));

		extensionOfTargetDate.mainProcessETDReviewTransaction();
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 6)
	public void tcMainProcessETDReturn2ndApproval() {

		test = reports.createTest(
				"The following steps check the 'Approve' transaction at 'Extension of Target Date 2nd Approval' transaction")
				.assignAuthor(prop.getProperty("capaLoginQAReview")).assignCategory(prop.getProperty("TestCaseName"));

		extensionOfTargetDate.mainProcessETDApproveReturnTransaction();
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 7)
	public void tcMainProcessETDAgainReInitiation() {

		test = reports.createTest(
				"The following steps check the 'Review' transaction at 'Extension of Target Date 1st Approval' transaction")
				.assignAuthor(prop.getProperty("capaLoginUserName")).assignCategory(prop.getProperty("TestCaseName"));

		extensionOfTargetDate.mainProcessETDAgainReInitiationTransaction();
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 8)
	public void tcMainProcessETD1stReApproval() {

		test = reports.createTest(
				"The following steps check the 'Review' transaction at 'Extension of Target Date 1st Approval' transaction")
				.assignAuthor(prop.getProperty("capaLoginIHODReview")).assignCategory(prop.getProperty("TestCaseName"));

		extensionOfTargetDate.mainProcessETDReReviewTransaction();
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 9)
	public void tcMainProcessETD2ndApproval() {

		test = reports.createTest(
				"The following steps check the 'Approve' transaction at 'Extension of Target Date 2nd Approval' transaction")
				.assignAuthor(prop.getProperty("capaLoginQAReview")).assignCategory(prop.getProperty("TestCaseName"));

		extensionOfTargetDate.mainProcessETDApproveTransaction();
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 10)
	public void tcCAPAIHODReturn() {

		test = reports.createTest("The following steps check the CAPA Login 'Return' at I-HOD Review (1st Approval)")
				.assignAuthor(prop.getProperty("capaLoginIHODReview")).assignCategory(prop.getProperty("TestCaseName"));

		capa.capaLoginIHODReturnTransaction();
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 11)
	public void tcCAPALoginReInit() {

		test = reports.createTest("The following steps check the 'CAPA Login Re-Initiation' transaction")
				.assignAuthor(prop.getProperty("capaLoginUserName")).assignCategory(prop.getProperty("TestCaseName"));

		capa.capaVerifyLoginReInitiation();
	}
}
