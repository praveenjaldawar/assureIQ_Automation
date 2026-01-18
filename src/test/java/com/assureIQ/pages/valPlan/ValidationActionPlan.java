package com.assureIQ.pages.valPlan;

import com.assureIQ.utils.ActionUtils;
import com.assureIQ.utils.JsonProcessor;

public class ValidationActionPlan extends ActionUtils {

	String filePath = System.getenv("TEST_DATA_PATH") + "\\VALActionPlan.json";

	public void valACPLoginReviewTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "ValidationACPLoginReview");
	}

	public void valACPLoginApprovalTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "ValidationACPLoginApproval");
	}

	public void valACPTaskAllocationTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "ValidationACPTaskAlllocation");
	}

	public void valACPTExecutionTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "ValidationACPExecution");
	}

	public void valACPClosureTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "ValidationACPClosure");
	}
}
