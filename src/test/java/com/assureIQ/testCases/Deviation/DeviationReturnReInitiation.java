package com.assureIQ.testCases.Deviation;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.assureIQ.pages.deviation.Deviation;
import com.assureIQ.utils.ActionUtils;

public class DeviationReturnReInitiation extends ActionUtils {

	private Deviation deviation;

	@BeforeTest
	public void initillizeObjects() {

		deviation = new Deviation();

		reportConfiguration("DevExecutionReportName", "ProductName", "ProductVersion_310", "ProductCode",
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
	public void tcDevIHODReturn() {

		test = reports.createTest(
				"The following steps check the Deviation Login 'Return' at I-HOD Review (1st Approval) for the Change Control record")
				.assignAuthor(prop.getProperty("deviationLoginIHODReview"))
				.assignCategory(prop.getProperty("TestCaseName"));

		deviation.devLoginIHODReturnTransaction();
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 3)
	public void tcDevLoginReInitiation() {

		test = reports.createTest("The following steps check the 'Deviation Login Re-Initiation' transaction")
				.assignAuthor(prop.getProperty("deviationLoginUserName"))
				.assignCategory(prop.getProperty("TestCaseName"));

		deviation.devLoginReInitiationTransaction();
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 4)
	public void tcDevLoginIHODReview() {

		test = reports
				.createTest("The following steps check the 'Review' transaction at 'Deviation Login 1st Approval'")
				.assignAuthor(prop.getProperty("deviationLoginIHODReview"))
				.assignCategory(prop.getProperty("TestCaseName"));

		deviation.devLoginIHODTransaction();
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 5)
	public void tcDevQAReviewReturn() {

		test = reports.createTest("The following steps check the Deviation Login 'Return' at QA Review (2nd Approval)")
				.assignAuthor(prop.getProperty("deviationLoginQAReview"))
				.assignCategory(prop.getProperty("TestCaseName"));

		deviation.devLoginQAReviewReturnTransaction();
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 6)
	public void tcDevLoginAgainReInitiation() {

		test = reports.createTest("The following steps check the 'Deviation Login Re-Initiation' transaction")
				.assignAuthor(prop.getProperty("deviationLoginUserName"))
				.assignCategory(prop.getProperty("TestCaseName"));

		deviation.devLoginAgainReInitiationTransaction();
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 7)
	public void tcDevLoginIHODReReview() {

		test = reports
				.createTest("The following steps check the 'Review' transaction at 'Deviation Login 1st Approval'")
				.assignAuthor(prop.getProperty("deviationLoginIHODReview"))
				.assignCategory(prop.getProperty("TestCaseName"));

		deviation.devLoginReIHODTransaction();
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 8)
	public void tcDevLoginQAReviewComments() {

		test = reports
				.createTest("The following steps check the 'Approve' transaction at 'Deviation Login 2nd Approval'")
				.assignAuthor(prop.getProperty("deviationLoginQAReview"))
				.assignCategory(prop.getProperty("TestCaseName"));

		deviation.devLoginQAReviewTransaction();
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 9)
	public void tcDevDept1Initiation() {

		test = reports
				.createTest("The following steps check the 'Other Department Comments-Manufacturing' task execution")
				.assignAuthor(prop.getProperty("deviationDept1UserName"))
				.assignCategory(prop.getProperty("TestCaseName"));

		deviation.devOTDTransaction();
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 10)
	public void tcDevQADInitiaton() {

		test = reports.createTest("The following steps check 'QA Decision and Comments' execution")
				.assignAuthor(prop.getProperty("devitionQADUserName")).assignCategory(prop.getProperty("TestCaseName"));

		deviation.devQADTransaction();
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 11)
	public void tcDevClosureInitiation() {

		test = reports
				.createTest("The following steps check the Deviation Closure Registration Initiation' transaction")
				.assignAuthor(prop.getProperty("deviationClsUserName"))
				.assignCategory(prop.getProperty("TestCaseName"));

		deviation.devClosureInitiationTransaction();
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 12)
	public void tcDevClosureQAApprovalReturn() {

		test = reports.createTest("The following steps check the Approve' transaction at Deviation Closure Approval'")
				.assignAuthor(prop.getProperty("deviationClsApproverUserName"))
				.assignCategory(prop.getProperty("TestCaseName"));

		deviation.devClosureApprovalReturnTransaction();
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 13)
	public void tcDevClosureReInitiation() {

		test = reports
				.createTest("The following steps check the Deviation Closure Registration Initiation' transaction")
				.assignAuthor(prop.getProperty("deviationClsUserName"))
				.assignCategory(prop.getProperty("TestCaseName"));

		deviation.devClosureReInitiationTransaction();
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 14)
	public void tcDevClosureQAApproval() {

		test = reports.createTest("The following steps check the Approve' transaction at Deviation Closure Approval'")
				.assignAuthor(prop.getProperty("deviationClsApproverUserName"))
				.assignCategory(prop.getProperty("TestCaseName"));

		deviation.devClosureApprovalTransaction();
	}
}
