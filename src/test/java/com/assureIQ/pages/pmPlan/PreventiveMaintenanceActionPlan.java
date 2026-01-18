package com.assureIQ.pages.pmPlan;

import com.assureIQ.utils.ActionUtils;
import com.assureIQ.utils.JsonProcessor;

public class PreventiveMaintenanceActionPlan extends ActionUtils {

	String filePath = System.getenv("TEST_DATA_PATH") + "\\PMActionPlan.json";

	public void pmACPLoginReviewTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "PreventiveMaintenanceACPLoginReview");
	}

	public void pmACPLoginApprovalTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "PreventiveMaintenanceACPLoginApproval");
	}

	public void pmACPTaskAllocationTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "PreventiveMaintenanceACPTaskAlllocation");
	}

	public void pmACPTExecutionTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "PreventiveMaintenanceACPExecution");
	}

	public void pmACPClosureTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "PreventiveMaintenanceACPClosure");
	}
}
