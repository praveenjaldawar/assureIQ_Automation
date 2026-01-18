package com.assureIQ.testCases.MC.SelectiveReturn;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.assureIQ.pages.mc.MarketComplaints;
import com.assureIQ.pages.mc.SelectiveReturn;
import com.assureIQ.utils.ActionUtils;

public class Additional_InformationToLoginInitiation extends ActionUtils {

	private MarketComplaints marketComplaints;
	private SelectiveReturn selectiveReturn;

	@BeforeTest
	public void initillizeObjects() {

		marketComplaints = new MarketComplaints();
		selectiveReturn = new SelectiveReturn();

		reportConfiguration("MCExecutionReportName", "ProductName", "ProductVersion_310", "ProductCode",
				"maintenanceUrl");
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 1)
	public void tcMCLoginInitiation() {

		n = 0;
		screenshotCounter = 0;

		test = reports.createTest("The following steps check the Market Complaints Registration Initiation")
				.assignAuthor(prop.getProperty("mcLoginInitionUserName"))
				.assignCategory(prop.getProperty("TestCaseName"));

		marketComplaints.mcLoginInitiationTransaction();
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 2)
	public void tcMCLoginQAReviewApproval() {

		test = reports
				.createTest(
						"The following steps check the 'Approve' transaction at 'Market Complaints Login 1st Approval'")
				.assignAuthor(prop.getProperty("mcLoginApproverUserName"))
				.assignCategory(prop.getProperty("TestCaseName"));

		marketComplaints.mcLoginQAReviewTransaction();
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 3)
	public void tcMC_PIInitiation() {

		test = reports.createTest("The following steps check the 'Preliminary Investigation Initiation' task execution")
				.assignAuthor(prop.getProperty("mcPI_InitiationUserName"))
				.assignCategory(prop.getProperty("TestCaseName"));

		marketComplaints.mcPIInitiationTransaction();
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 4)
	public void tcMC_PIOTDInitiation() {

		test = reports.createTest(
				"The following steps check the 'Preliminary Investigation - Other Department Comments' task execution")
				.assignAuthor(prop.getProperty("mcPI_OTDUserName")).assignCategory(prop.getProperty("TestCaseName"));

		marketComplaints.mcPIOTDInitiationTransaction();
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 5)
	public void tcMC_PIApproval() {

		test = reports.createTest("The following steps check the 'Preliminary Investigation Approval' task execution")
				.assignAuthor(prop.getProperty("mcPI_ApproverUserName"))
				.assignCategory(prop.getProperty("TestCaseName"));

		marketComplaints.mcPIApprovalTransaction();
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 6)
	public void tcMCDept1Initiation() {

		test = reports
				.createTest("The following steps check the 'Other Department Comments-Manufacturing' task execution")
				.assignAuthor(prop.getProperty("mcDept1UserName")).assignCategory(prop.getProperty("TestCaseName"));

		marketComplaints.mcOTDInitiationTransaction();
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 7)
	public void tcMCQADInitiaton() {

		test = reports.createTest("The following steps check 'QA Decision and Comments' execution")
				.assignAuthor(prop.getProperty("mcQADUserName")).assignCategory(prop.getProperty("TestCaseName"));

		marketComplaints.mcQADInitiationTransaction();
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 8)
	public void tcMCAdditionalInfoSRLoginInitiation() {

		test = reports.createTest("The following steps check 'QA Decision and Comments' execution")
				.assignAuthor(prop.getProperty("mcAdditionalInfoUserName"))
				.assignCategory(prop.getProperty("TestCaseName"));

		selectiveReturn.mcAdditionalInfoSRLoginInitiationTransaction();
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 9)
	public void tcMCLoginReInitiation() {

		test = reports.createTest("The following steps check the Market Complaints Registration Initiation")
				.assignAuthor(prop.getProperty("mcLoginInitionUserName"))
				.assignCategory(prop.getProperty("TestCaseName"));

		marketComplaints.mcLoginReInitiationTransaction();
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 10)
	public void tcMCLoginReQAReviewComments1() {

		test = reports
				.createTest("The following steps check the 'Approve' transaction at 'Market Complaints Login Approval'")
				.assignAuthor(prop.getProperty("mcLoginApproverUserName"))
				.assignCategory(prop.getProperty("TestCaseName"));

		marketComplaints.mcLoginReQAReviewTransaction();
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 11)
	public void tcMC_PIReInitiation() {

		test = reports
				.createTest("The following steps check the 'Preliminary Investigation Re Initiation' task execution")
				.assignAuthor(prop.getProperty("mcPI_InitiationUserName"))
				.assignCategory(prop.getProperty("TestCaseName"));

		marketComplaints.mcPIReInitiationTransaction();
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 12)
	public void tcMC_PIReApproval() {

		test = reports.createTest("The following steps check the 'Preliminary Investigation Approval' task execution")
				.assignAuthor(prop.getProperty("mcPI_ApproverUserName"))
				.assignCategory(prop.getProperty("TestCaseName"));

		marketComplaints.mcPIReApprovalTransaction();
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 13)
	public void tcMCDept1ReInitiation() {

		test = reports
				.createTest("The following steps check the 'Other Department Comments-Manufacturing' task execution")
				.assignAuthor(prop.getProperty("mcDept1UserName")).assignCategory(prop.getProperty("TestCaseName"));

		marketComplaints.mcOTDReInitiationTransaction();
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 14)
	public void tcMCQADReInitiaton() {

		test = reports.createTest("The following steps check 'QA Decision and Comments' execution")
				.assignAuthor(prop.getProperty("mcQADUserName")).assignCategory(prop.getProperty("TestCaseName"));

		marketComplaints.mcQADReInitiationTransaction();
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 15)
	public void tcMCClosureInitiation() {

		test = reports
				.createTest(
						"The following steps check the Market Complaints Closure Registration Initiation' transaction")
				.assignAuthor(prop.getProperty("mcClsInitiationUserName"))
				.assignCategory(prop.getProperty("TestCaseName"));

		marketComplaints.mcClosureInitiationTransaction();
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 16)
	public void tcMCClosureQAApproval() {

		test = reports
				.createTest(
						"The following steps check the 'Approve' transaction at Market Complaints Closure Approval'")
				.assignAuthor(prop.getProperty("mcClsApproverUserName"))
				.assignCategory(prop.getProperty("TestCaseName"));

		marketComplaints.mcClosureApprovalTransaction();
	}
}
