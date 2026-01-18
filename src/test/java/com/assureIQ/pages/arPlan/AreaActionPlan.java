package com.assureIQ.pages.arPlan;

import com.assureIQ.utils.ActionUtils;
import com.assureIQ.utils.JsonProcessor;

public class AreaActionPlan extends ActionUtils {

	String filePath = System.getenv("TEST_DATA_PATH") + "\\ARActionPlan.json";

	public void arACPLoginReviewTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "AreaACPLoginReview");
	}

	public void arACPLoginApprovalTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "AreaACPLoginApproval");
	}

	public void arACPTaskAllocationTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "AreaACPTaskAlllocation");
	}

	public void arACPTExecutionTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "AreaACPExecution");
	}

	public void arACPClosureTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "AreaACPClosure");
	}
}
