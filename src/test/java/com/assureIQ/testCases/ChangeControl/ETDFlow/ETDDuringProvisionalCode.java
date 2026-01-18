package com.assureIQ.testCases.ChangeControl.ETDFlow;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.assureIQ.pages.changeControl.ChangeControl;
import com.assureIQ.pages.changeControl.ExtensionOfTargetDate;
import com.assureIQ.utils.ActionUtils;

public class ETDDuringProvisionalCode extends ActionUtils {

	private ChangeControl changeControl;
	private ExtensionOfTargetDate extensionOfTargetDate;

	@BeforeTest
	public void initillizeObjects() {

		changeControl = new ChangeControl();
		extensionOfTargetDate = new ExtensionOfTargetDate();

		reportConfiguration("CCETDExecutionReportName", "ProductName", "ProductVersion_310", "ProductCode",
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
	public void tcMainProcessETDInitiation() {

		test = reports
				.createTest("The following steps check Extension of Target Date for 'Main Process (Change Control)'")
				.assignAuthor(prop.getProperty("changeControlLoginUserName"))
				.assignCategory(prop.getProperty("TestCaseName"));

		extensionOfTargetDate.mainProcessETDInitiationTransaction();
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 3)
	public void tcMainProcessETD1stApproval() {

		test = reports.createTest(
				"The following steps check the 'Review' transaction at 'Extension of Target Date 1st Approval' transaction")
				.assignAuthor(prop.getProperty("changeControlLoginIHODReview"))
				.assignCategory(prop.getProperty("TestCaseName"));

		extensionOfTargetDate.mainProcessETDReviewTransaction();
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 4)
	public void tcMainProcessETD2ndApproval() {

		test = reports.createTest(
				"The following steps check the 'Approve' transaction at 'Extension of Target Date 2nd Approval' transaction")
				.assignAuthor(prop.getProperty("changeControlLoginQAReview"))
				.assignCategory(prop.getProperty("TestCaseName"));

		extensionOfTargetDate.mainProcessETDApproveTransaction();
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 5)
	public void tcCCIHODReturn() {

		test = reports.createTest(
				"The following steps check the Change Control Login 'Return' at I-HOD Review (1st Approval) for the Change Control record")
				.assignAuthor(prop.getProperty("changeControlLoginIHODReview"))
				.assignCategory(prop.getProperty("TestCaseName"));

		changeControl.ccLoginIHODReturnTransaction();
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 6)
	public void tcCCLoginReInit() {

		test = reports.createTest("The following steps check the 'Change Control Login Re-Initiation' transaction")
				.assignAuthor(prop.getProperty("changeControlLoginUserName"))
				.assignCategory(prop.getProperty("TestCaseName"));

		changeControl.ccVerifyLoginReInitiation();
	}
}
