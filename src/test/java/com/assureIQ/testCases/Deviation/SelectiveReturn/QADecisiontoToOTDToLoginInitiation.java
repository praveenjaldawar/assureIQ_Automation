package com.assureIQ.testCases.Deviation.SelectiveReturn;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.assureIQ.pages.deviation.Deviation;
import com.assureIQ.pages.deviation.SelectiveReturn;
import com.assureIQ.utils.ActionUtils;

public class QADecisiontoToOTDToLoginInitiation extends ActionUtils {

	private Deviation deviation;
	private SelectiveReturn selectiveReturn;

	@BeforeTest
	public void initillizeObjects() {

		deviation = new Deviation();
		selectiveReturn = new SelectiveReturn();

		reportConfiguration("DevExecutionReportName", "ProductName", "ProductVersion_310", "ProductCode",
				"maintenanceUrl");
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 1)
	public void tcDevLoginInitiation() {

		n = 0;
		screenshotCounter = 0;

		test = reports.createTest("The following steps check the Deviation Registration Initiation")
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

		deviation.devLoginIHODTransaction();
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
	public void tcDevQADSROtherDepartment() {

		test = reports.createTest("The following steps check 'QA Decision and Comments' execution")
				.assignAuthor(prop.getProperty("devitionQADUserName")).assignCategory(prop.getProperty("TestCaseName"));

		selectiveReturn.devQADSROtherDepartmentTransaction();
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 6)
	public void tcDevDept1SRLoginInitiation() {

		test = reports
				.createTest("The following steps check the 'Other Department Comments-Manufacturing' task execution")
				.assignAuthor(prop.getProperty("deviationDept1UserName"))
				.assignCategory(prop.getProperty("TestCaseName"));

		selectiveReturn.devOTDSRLoginInitiationTransaction();
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 7)
	public void tcDevLoginReInitiation() {

		test = reports.createTest("The following steps check the 'Deviation Login Re-Initiation' transaction")
				.assignAuthor(prop.getProperty("deviationLoginUserName"))
				.assignCategory(prop.getProperty("TestCaseName"));

		deviation.devLoginReInitiationTransaction();
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 8)
	public void tcDevLoginReIHODReview() {

		test = reports
				.createTest("The following steps check the 'Review' transaction at 'Deviation Login 1st Approval'")
				.assignAuthor(prop.getProperty("deviationLoginIHODReview"))
				.assignCategory(prop.getProperty("TestCaseName"));

		deviation.devLoginReIHODTransaction();
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 9)
	public void tcDevLoginReQAReviewComments() {

		test = reports
				.createTest("The following steps check the 'Approve' transaction at 'Deviation Login 2nd Approval'")
				.assignAuthor(prop.getProperty("deviationLoginQAReview"))
				.assignCategory(prop.getProperty("TestCaseName"));

		deviation.devLoginReQAReviewTransaction();
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 10)
	public void tcDevDept1ReInitiation() {

		test = reports
				.createTest("The following steps check the 'Other Department Comments-Manufacturing' task execution")
				.assignAuthor(prop.getProperty("deviationDept1UserName"))
				.assignCategory(prop.getProperty("TestCaseName"));

		deviation.devOTDReInitiationTransaction();
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 11)
	public void tcDevQADInitiaton() {

		test = reports.createTest("The following steps check 'QA Decision and Comments' execution")
				.assignAuthor(prop.getProperty("devitionQADUserName")).assignCategory(prop.getProperty("TestCaseName"));

		deviation.devQADTransaction();
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 12)
	public void tcDevClosureInitiation() {

		test = reports
				.createTest("The following steps check the Deviation Closure Registration Initiation' transaction")
				.assignAuthor(prop.getProperty("deviationClsUserName"))
				.assignCategory(prop.getProperty("TestCaseName"));

		deviation.devClosureInitiationTransaction();
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 13)
	public void tcDevClosureQAApproval() {

		test = reports.createTest("The following steps check the Approve' transaction at Deviation Closure Approval'")
				.assignAuthor(prop.getProperty("deviationClsApproverUserName"))
				.assignCategory(prop.getProperty("TestCaseName"));

		deviation.devClosureApprovalTransaction();
	}
}
