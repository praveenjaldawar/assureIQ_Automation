package com.assureIQ.pages.ssPlan;

import com.assureIQ.utils.ActionUtils;
import com.assureIQ.utils.JsonProcessor;

public class StabilityStudyActionPlan extends ActionUtils {
	
	String filePath = System.getenv("TEST_DATA_PATH") + "\\SSActionPlan.json";

	public void ssACPLoginReviewTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "StabilityStudyACPLoginReview");
	}

	public void ssACPLoginApprovalTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "StabilityStudyACPLoginApproval");
	}

	public void ssACPTaskAllocationTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "StabilityStudyACPTaskAlllocation");
	}

	public void ssACPTExecutionTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "StabilityStudyACPExecution");
	}

	public void ssACPClosureTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "StabilityStudyACPClosure");
	}
}
