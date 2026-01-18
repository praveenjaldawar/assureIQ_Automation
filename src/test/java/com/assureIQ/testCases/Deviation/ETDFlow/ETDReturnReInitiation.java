package com.assureIQ.testCases.Deviation.ETDFlow;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.assureIQ.pages.deviation.Deviation;
import com.assureIQ.pages.deviation.ExtensionOfTargetDate;
import com.assureIQ.utils.ActionUtils;

public class ETDReturnReInitiation extends ActionUtils {

	private Deviation deviation;
	private ExtensionOfTargetDate extensionOfTargetDate;

	@BeforeTest
	public void initillizeObjects() {

		deviation = new Deviation();
		extensionOfTargetDate = new ExtensionOfTargetDate();

		reportConfiguration("DevETDExecutionReportName", "ProductName", "ProductVersion_310", "ProductCode",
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
	public void tcMainProcessETDInitiation() {

		test = reports.createTest(
				"The following steps check 'Initiation' transaction at Extension of Target Date for 'Main Process (Deviation)'")
				.assignAuthor(prop.getProperty("deviationLoginUserName"))
				.assignCategory(prop.getProperty("TestCaseName"));

		extensionOfTargetDate.mainProcessETDInitiationTransaction();
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 3)
	public void tcMainProcessETDReturn1stApproval() {

		test = reports
				.createTest(
						"The following steps check the 'Return' transaction at 'Extension of Target Date 1st Approval'")
				.assignAuthor(prop.getProperty("deviationLoginIHODReview"))
				.assignCategory(prop.getProperty("TestCaseName"));

		extensionOfTargetDate.mainProcessETDReviewReturnTransaction();
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 4)
	public void tcMainProcessETDReInitiation() {

		test = reports.createTest(
				"The following steps check the 'Re Initiate' transaction at 'Extension of Target Date 1st Approval'")
				.assignAuthor(prop.getProperty("deviationLoginUserName"))
				.assignCategory(prop.getProperty("TestCaseName"));

		extensionOfTargetDate.mainProcessETDReInitiationTransaction();
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 5)
	public void tcMainProcessETD1stApproval() {

		test = reports
				.createTest(
						"The following steps check the 'Review' transaction at 'Extension of Target Date 1st Approval'")
				.assignAuthor(prop.getProperty("deviationLoginIHODReview"))
				.assignCategory(prop.getProperty("TestCaseName"));

		extensionOfTargetDate.mainProcessETDReviewTransaction();
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 6)
	public void tcMainProcessETDReturn2ndApproval() {

		test = reports
				.createTest(
						"The following steps check the 'Return' transaction at 'Extension of Target Date 2nd Approval'")
				.assignAuthor(prop.getProperty("deviationLoginQAReview"))
				.assignCategory(prop.getProperty("TestCaseName"));

		extensionOfTargetDate.mainProcessETDApproveReturnTransaction();
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 7)
	public void tcMainProcessETDAgainReInitiation() {

		test = reports.createTest(
				"The following steps check the 'Re Initiate' transaction at 'Extension of Target Date 1st Approval' transaction")
				.assignAuthor(prop.getProperty("deviationLoginUserName"))
				.assignCategory(prop.getProperty("TestCaseName"));

		extensionOfTargetDate.mainProcessETDAgainReInitiationTransaction();
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 8)
	public void tcMainProcessETD1stReApproval() {

		test = reports
				.createTest(
						"The following steps check the 'Review' transaction at 'Extension of Target Date 1st Approval'")
				.assignAuthor(prop.getProperty("deviationLoginIHODReview"))
				.assignCategory(prop.getProperty("TestCaseName"));

		extensionOfTargetDate.mainProcessETDReReviewTransaction();
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 9)
	public void tcMainProcessETD2ndApproval() {

		test = reports.createTest(
				"The following steps check the 'Approve' transaction at 'Extension of Target Date 2nd Approval'")
				.assignAuthor(prop.getProperty("deviationLoginQAReview"))
				.assignCategory(prop.getProperty("TestCaseName"));

		extensionOfTargetDate.mainProcessETDApproveTransaction();
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 10)
	public void tcDevIHODReturn() {

		test = reports.createTest(
				"The following steps check the 'Return' at I-HOD Review (1st Approval) for the Deviation record")
				.assignAuthor(prop.getProperty("deviationLoginIHODReview"))
				.assignCategory(prop.getProperty("TestCaseName"));

		deviation.devLoginIHODReturnTransaction();
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 11)
	public void tcDevLoginReInit() {

		test = reports.createTest("The following steps check the 'Deviation Login Re-Initiation' transaction")
				.assignAuthor(prop.getProperty("deviationLoginUserName"))
				.assignCategory(prop.getProperty("TestCaseName"));

		deviation.devVerifyLoginReInitiation();
	}
}
