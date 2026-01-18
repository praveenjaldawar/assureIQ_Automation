package com.assureIQ.testCases.CAPA.ETDFlow;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.assureIQ.pages.capa.CAPA;
import com.assureIQ.pages.capa.ExtensionOfTargetDate;
import com.assureIQ.utils.ActionUtils;

public class ETDDuringProvisionalCode extends ActionUtils {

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
	public void tcMainProcessETD1stApproval() {

		test = reports.createTest(
				"The following steps check the 'Review' transaction at 'Extension of Target Date 1st Approval' transaction")
				.assignAuthor(prop.getProperty("capaLoginIHODReview")).assignCategory(prop.getProperty("TestCaseName"));

		extensionOfTargetDate.mainProcessETDReviewTransaction();
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 4)
	public void tcMainProcessETD2ndApproval() {

		test = reports.createTest(
				"The following steps check the 'Approve' transaction at 'Extension of Target Date 2nd Approval' transaction")
				.assignAuthor(prop.getProperty("capaLoginQAReview")).assignCategory(prop.getProperty("TestCaseName"));

		extensionOfTargetDate.mainProcessETDApproveTransaction();
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 5)
	public void tcCAPAIHODReturn() {

		test = reports.createTest("The following steps check the CAPA Login 'Return' at I-HOD Review (1st Approval)")
				.assignAuthor(prop.getProperty("capaLoginIHODReview")).assignCategory(prop.getProperty("TestCaseName"));

		capa.capaLoginIHODReturnTransaction();
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 6)
	public void tcCAPALoginReInit() {

		test = reports.createTest("The following steps check the 'CAPA Login Re-Initiation' transaction")
				.assignAuthor(prop.getProperty("capaLoginUserName")).assignCategory(prop.getProperty("TestCaseName"));

		capa.capaVerifyLoginReInitiation();
	}
}
