package com.assureIQ.pages.invPlan;

import com.assureIQ.utils.ActionUtils;
import com.assureIQ.utils.JsonProcessor;

public class InvestigationActionPlan extends ActionUtils {

	String filePath = System.getenv("TEST_DATA_PATH") + "\\INVActionPlan.json";

	public void invACPLoginReviewTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "InvestigationACPLoginReview");
	}

	public void invACPLoginApprovalTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "InvestigationACPLoginApproval");
	}

	public void invACPTaskAllocationTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "InvestigationACPTaskAlllocation");
	}

	public void invACPTExecutionTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "InvestigationACPExecution");
	}

	public void invACPClosureTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "InvestigationACPClosure");
	}
}
