package com.assureIQ.pages.cntPlan;

import com.assureIQ.utils.ActionUtils;
import com.assureIQ.utils.JsonProcessor;

public class ContainmentActionPlan extends ActionUtils {
	
	String filePath = System.getenv("TEST_DATA_PATH") + "\\CNTActionPlan.json";

	public void cntACPLoginReviewTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "ContainmentACPLoginReview");
	}

	public void cntACPLoginApprovalTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "ContainmentACPLoginApproval");
	}

	public void cntACPTaskAllocationTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "ContainmentACPTaskAlllocation");
	}

	public void cntACPTExecutionTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "ContainmentACPExecution");
	}

	public void cntACPClosureTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "ContainmentACPClosure");
	}
}
