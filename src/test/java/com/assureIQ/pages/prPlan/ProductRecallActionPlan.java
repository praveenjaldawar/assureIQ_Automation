package com.assureIQ.pages.prPlan;

import com.assureIQ.utils.ActionUtils;
import com.assureIQ.utils.JsonProcessor;

public class ProductRecallActionPlan extends ActionUtils {
	
	String filePath = System.getenv("TEST_DATA_PATH") + "\\EUGIA\\PRActionPlan.json";

	public void prACPLoginReviewTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "ProductRecallACPLoginReview");
	}

	public void prACPLoginApprovalTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "ProductRecallACPLoginApproval");
	}

	public void prACPTaskAllocationTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "ProductRecallACPTaskAlllocation");
	}

	public void prACPTExecutionTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "ProductRecallACPExecution");
	}

	public void prACPClosureTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "ProductRecallACPClosure");
	}
}
