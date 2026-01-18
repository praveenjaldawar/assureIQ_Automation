package com.assureIQ.pages.swPlan;

import com.assureIQ.utils.ActionUtils;
import com.assureIQ.utils.JsonProcessor;

public class SoftwareRelatedActionPlan extends ActionUtils {

	String filePath = System.getenv("TEST_DATA_PATH") + "\\SWActionPlan.json";

	public void swACPLoginReviewTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "SoftwareRelatedACPLoginReview");
	}

	public void swACPLoginApprovalTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "SoftwareRelatedACPLoginApproval");
	}

	public void swACPTaskAllocationTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "SoftwareRelatedACPTaskAlllocation");
	}

	public void swACPTExecutionTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "SoftwareRelatedACPExecution");
	}

	public void swACPClosureTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "SoftwareRelatedACPClosure");
	}
}
