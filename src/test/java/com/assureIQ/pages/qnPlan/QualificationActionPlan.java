package com.assureIQ.pages.qnPlan;

import com.assureIQ.utils.ActionUtils;
import com.assureIQ.utils.JsonProcessor;

public class QualificationActionPlan extends ActionUtils {
	
	String filePath = System.getenv("TEST_DATA_PATH") + "\\QNActionPlan.json";

	public void qnACPLoginReviewTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "QualificationACPLoginReview");
	}

	public void qnACPLoginApprovalTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "QualificationACPLoginApproval");
	}

	public void qnACPTaskAllocationTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "QualificationACPTaskAlllocation");
	}

	public void qnACPTExecutionTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "QualificationACPExecution");
	}

	public void qnACPClosureTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "QualificationACPClosure");
	}
}
