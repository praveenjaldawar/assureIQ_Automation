package com.assureIQ.pages.clPlan;

import com.assureIQ.utils.ActionUtils;
import com.assureIQ.utils.JsonProcessor;

public class CalibrationActionPlan extends ActionUtils {
	
	String filePath = System.getenv("TEST_DATA_PATH") + "\\CLActionPlan.json";

	public void clACPLoginReviewTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "CalibrationACPLoginReview");
	}

	public void clACPLoginApprovalTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "CalibrationACPLoginApproval");
	}

	public void clACPTaskAllocationTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "CalibrationACPTaskAlllocation");
	}

	public void clACPTExecutionTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "CalibrationACPExecution");
	}

	public void clACPClosureTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "CalibrationACPClosure");
	}
}