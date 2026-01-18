package com.assureIQ.pages.mc;

import com.assureIQ.utils.ActionUtils;
import com.assureIQ.utils.JsonProcessor;

public class MarketComplaints extends ActionUtils {

	String filePath = System.getenv("TEST_DATA_PATH") + "\\MarketComplaints.json";

	// Login Initiation
	public void mcLoginInitiationTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "MCLoginInitiation");
	}

	// Login QA Review Return
	public void mcLoginQAReviewReturnTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "MCLoginQAReviewReturn");
	}

	// Login Re Initiation
	public void mcLoginReInitiationTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "MCLoginReInitiation");
	}

	// Login QA Review
	public void mcLoginQAReviewTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "MCLoginQAReview");
	}

	// Login QA Re Review
	public void mcLoginReQAReviewTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "MCLoginReQAReview");
	}

	// Login MC - PI Initiation
	public void mcPIInitiationTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "MCPreliminaryInvestigationInitiation");
	}

	// Login MC - PI Re Initiation
	public void mcPIReInitiationTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "MCPreliminaryInvestigationReInitiation");
	}

	// Login MC - PI OTD Comments
	public void mcPIOTDInitiationTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "MCPreliminaryInvestigationOTD");
	}

	// Login MC - PI Re OTD Comments
	public void mcPIOTDReInitiationTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "MCPreliminaryInvestigationReOTD");
	}

	// Login MC - PI Approval
	public void mcPIApprovalTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "MCPreliminaryInvestigationApproval");
	}

	// Login MC - PI Re Approval
	public void mcPIReApprovalTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "MCPreliminaryInvestigationReApproval");
	}

	// Login MC - OTD Initiation
	public void mcOTDInitiationTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "MCOtherDepartmentComments");
	}

	// Login MC - OTD Initiation
	public void mcOTDReInitiationTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "MCReOtherDepartmentComments");
	}

	// Login MC - QAD Initiation
	public void mcQADInitiationTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "MCQADecisionComments");
	}

	public void mcQADReInitiationTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "MCReQADecisionComments");
	}

	// Login MC Closure Initiation
	public void mcClosureInitiationTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "MCClosureInitiation");
	}

	// Login MC Closure Initiation
	public void mcClosureApprovalTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "MCClosureApproval");
	}
}
