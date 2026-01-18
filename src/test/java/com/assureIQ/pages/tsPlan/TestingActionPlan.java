package com.assureIQ.pages.tsPlan;

import com.assureIQ.utils.ActionUtils;
import com.assureIQ.utils.JsonProcessor;

public class TestingActionPlan extends ActionUtils {
	
	String filePath = System.getenv("TEST_DATA_PATH") + "\\TSActionPlan.json";

	public void tsACPLoginReviewTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "TestingACPLoginReview");
	}

	public void tsACPLoginApprovalTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "TestingACPLoginApproval");
	}

	public void tsACPTaskAllocationTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "TestingACPTaskAlllocation");
	}

	public void tsACPTExecutionTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "TestingACPExecution");
	}

	public void tsACPClosureTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "TestingACPClosure");
	}
}
