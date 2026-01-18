package com.assureIQ.pages.utPlan;

import com.assureIQ.utils.ActionUtils;
import com.assureIQ.utils.JsonProcessor;

public class UtilityActionPlan extends ActionUtils {

	String filePath = System.getenv("TEST_DATA_PATH") + "\\UTActionPlan.json";

	public void utACPLoginReviewTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "UtilityACPLoginReview");
	}

	public void utACPLoginApprovalTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "UtilityACPLoginApproval");
	}

	public void utACPTaskAllocationTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "UtilityACPTaskAlllocation");
	}

	public void utACPTExecutionTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "UtilityACPExecution");
	}

	public void utACPClosureTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "UtilityACPClosure");
	}
}
