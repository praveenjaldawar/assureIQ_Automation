package com.assureIQ.pages.mc;

import com.assureIQ.utils.ActionUtils;
import com.assureIQ.utils.JsonProcessor;

public class SelectiveReturn extends ActionUtils {

	String filePath = System.getenv("TEST_DATA_PATH") + "\\MC_SelectiveReturn.json";

	// Selective Return From Preliminary Investigation - Initiation
	public void mcPISRLoginInitiationTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "MCPISelectiveReturnToLoginInitiation");
	}

	public void mcPISRLoginQAReviewTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "MCPISelectiveReturnToLoginQAReview");
	}

	// Selective Return From Preliminary Investigation - Approval
	public void mcPIApprovalSRLoginInitiationTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "MCPISelectiveReturnToLoginInitiation");
	}

	public void mcPIApprovalSRLoginQAReviewTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "MCPISelectiveReturnToLoginQAReview");
	}

	public void mcPIApprovalSRPIOTDTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "MCPISelectiveReturnToLoginQAReview");
	}

	// Selective Return From Other Department Comments
	public void mcOTDSRLoginInitiationTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "MCOTDSelectiveReturnToLoginInitiation");
	}

	public void mcOTDSRLoginQAReviewTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "MCOTDSelectiveReturnToLoginQAReview");
	}

	public void mcOTDSRPreliminaryInitiationTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "MCOTDSelectiveReturnToPreliminaryInitiation");
	}

	public void mcOTDSRPreliminaryApprovalTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "MCOTDSelectiveReturnToPreliminaryApproval");
	}

	public void mcOTDSRPreliminaryOTDTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "MCOTDSelectiveReturnToPreliminaryOTD");
	}

	// Selective Return From QA Decision and Comments
	public void mcQADSRLoginInitiationTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "MCQADSelectiveReturnToLoginInitiation");
	}

	public void mcQADSRLoginQAReviewTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "MCQADSelectiveReturnToLoginQAReview");
	}

	public void mcQADSRPreliminaryInitiationTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "MCQADSelectiveReturnToPreliminaryInitiation");
	}

	public void mcQADSRPreliminaryApprovalTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "MCQADSelectiveReturnToPreliminaryApproval");
	}

	public void mcQADSRPreliminaryOTDTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "MCQADSelectiveReturnToPreliminaryOTD");
	}

	public void mcQADSRDept1Transaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "MCQADSelectiveReturnToDept1");
	}

	// Selective Return From Additional Information
	public void mcAdditionalInfoSRLoginInitiationTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "MCQADSelectiveReturnToLoginInitiation");
	}

	public void mcAdditionalInfoSRLoginQAReviewTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "MCQADSelectiveReturnToLoginQAReview");
	}

	public void mcAdditionalInfoSRPreliminaryInitiationTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "MCQADSelectiveReturnToPreliminaryInitiation");
	}

	public void mcAdditionalInfoSRPreliminaryApprovalTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "MCQADSelectiveReturnToPreliminaryApproval");
	}

	public void mcAdditionalInfoSRPreliminaryOTDTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "MCQADSelectiveReturnToPreliminaryOTD");
	}

	public void mcAdditionalInfoSRDept1Transaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "MCQADSelectiveReturnToDept1");
	}

	public void mcAdditionalInfoSRQADTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "MCQADSelectiveReturnToQAD");
	}

}
