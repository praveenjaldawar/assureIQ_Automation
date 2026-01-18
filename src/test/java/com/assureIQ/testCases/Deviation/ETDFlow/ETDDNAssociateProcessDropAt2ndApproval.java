package com.assureIQ.testCases.Deviation.ETDFlow;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.assureIQ.pages.deviation.Deviation;
import com.assureIQ.pages.deviation.ExtensionOfTargetDate;
import com.assureIQ.pages.dnPlan.DocumentationActionPlan;
import com.assureIQ.utils.ActionUtils;

public class ETDDNAssociateProcessDropAt2ndApproval extends ActionUtils {

	private Deviation deviation;
	private ExtensionOfTargetDate extensionOfTargetDate;
	private DocumentationActionPlan documentationActionPlan;

	@BeforeTest
	public void initillizeObjects() {

		deviation = new Deviation();
		documentationActionPlan = new DocumentationActionPlan();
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
	public void tcDevLoginIHODReview() {

		test = reports
				.createTest("The following steps check the 'Review' transaction at 'Deviation Login 1st Approval'")
				.assignAuthor(prop.getProperty("deviationLoginIHODReview"))
				.assignCategory(prop.getProperty("TestCaseName"));

		deviation.devLoginIHodTransactionWithMandatoryDN();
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
	public void tcDevQADInitiaton() {

		test = reports.createTest("The following steps check 'QA Decision and Comments' execution")
				.assignAuthor(prop.getProperty("devitionQADUserName")).assignCategory(prop.getProperty("TestCaseName"));

		deviation.devQADTransaction();
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 6)
	public void tcAcpETDInitiation() {

		test = reports.createTest(
				"The following steps check Extension of Target Date for 'Associate Process (Documentation Action Plan)’")
				.assignAuthor(prop.getProperty("deviationLoginUserName"))
				.assignCategory(prop.getProperty("TestCaseName"));

		extensionOfTargetDate.dnActionPlanETDInitiationTransaction();
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 7)
	public void tcAcpETD1stApproval() {

		test = reports
				.createTest(
						"The following steps check the 'Review’ transaction at 'Extension of Target Date 1st Approval’")
				.assignAuthor(prop.getProperty("deviationLoginIHODReview"))
				.assignCategory(prop.getProperty("TestCaseName"));

		extensionOfTargetDate.dnActionPlanETDReviewTransaction();
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 8)
	public void tcAcpETD2ndApprovalDrop() {

		test = reports
				.createTest(
						"The following steps check the 'Drop’ transaction at 'Extension of Target Date 2nd Approval’")
				.assignAuthor(prop.getProperty("deviationLoginQAReview"))
				.assignCategory(prop.getProperty("TestCaseName"));

		extensionOfTargetDate.etd2ndApprovalDropTransaction();
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 9)
	public void tcDevDNActionPlanLoginReviewReturn() {

		test = reports
				.createTest("The following steps check the 'Review' transaction at 'Documentation Action Plan Login'")
				.assignAuthor(prop.getProperty("acpLogin1stUserName")).assignCategory(prop.getProperty("TestCaseName"));

		documentationActionPlan.dnACPLoginReviewReturnTransaction();
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 10)
	public void tcDevDNActionPlanLoginReInitiation() {

		test = reports.createTest(
				"The following steps check the 'Re-Initiation' transaction at 'Documentation Action Plan Login'")
				.assignAuthor(prop.getProperty("deviationLoginIHODReview"))
				.assignCategory(prop.getProperty("TestCaseName"));

		documentationActionPlan.verifyDevDNAcpLoginReInitiationAfterDrop();
	}
}
