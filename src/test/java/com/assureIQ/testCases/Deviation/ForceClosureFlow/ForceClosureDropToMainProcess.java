package com.assureIQ.testCases.Deviation.ForceClosureFlow;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.assureIQ.pages.deviation.Deviation;
import com.assureIQ.pages.deviation.ForceClosure;
import com.assureIQ.utils.ActionUtils;

public class ForceClosureDropToMainProcess extends ActionUtils {

	private Deviation deviation;
	private ForceClosure forceClosure;

	@BeforeTest
	public void initillizeObjects() {

		deviation = new Deviation();
		forceClosure = new ForceClosure();

		reportConfiguration("DevFCExecutionReportName", "ProductName", "ProductVersion_310", "ProductCode",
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
	public void tcFoceClosureInitiation() {

		test = reports.createTest("The following steps check the 'Initiation' transaction of Deviationn Force closure")
				.assignAuthor(prop.getProperty("deviationClsUserName"))
				.assignCategory(prop.getProperty("TestCaseName"));

		forceClosure.mainProcessFCInitiationTransaction();
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 5)
	public void tcFoceClosureDrop() {

		test = reports.createTest("The following steps check the 'Drop' transaction of Deviationn Force closure")
				.assignAuthor(prop.getProperty("deviationClsApproverUserName"))
				.assignCategory(prop.getProperty("TestCaseName"));

		forceClosure.mainProcessFCDropTransaction();
	}

	// -------------------------------------------------------------------------- //

	@Test(priority = 6)
	public void tcDevDept1Initiation() {

		test = reports
				.createTest("The following steps check the 'Other Department Comments-Manufacturing' task execution")
				.assignAuthor(prop.getProperty("deviationDept1UserName"))
				.assignCategory(prop.getProperty("TestCaseName"));

		deviation.devOTDMyTaskWithData();
	}
}
