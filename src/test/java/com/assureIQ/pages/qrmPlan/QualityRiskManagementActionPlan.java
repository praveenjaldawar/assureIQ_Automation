package com.assureIQ.pages.qrmPlan;

import com.assureIQ.utils.ActionUtils;
import com.assureIQ.utils.JsonProcessor;

public class QualityRiskManagementActionPlan extends ActionUtils {
	
	String filePath = System.getenv("TEST_DATA_PATH") + "\\QRMActionPlan.json";

	public void qrmACPLoginReviewTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "QualityRiskManagementACPLoginReview");
	}

	public void qrmACPLoginApprovalTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "QualityRiskManagementACPLoginApproval");
	}

	public void qrmACPTaskAllocationTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "QualityRiskManagementACPTaskAlllocation");
	}

	public void qrmACPTExecutionTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "QualityRiskManagementACPExecution");
	}

	public void qrmACPClosureTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "QualityRiskManagementACPClosure");
	}
}