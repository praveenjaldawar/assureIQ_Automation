package com.assureIQ.pages.dsPlan;

import com.assureIQ.utils.ActionUtils;
import com.assureIQ.utils.JsonProcessor;

public class DossierSubmissionActionPlan extends ActionUtils {
	
	String filePath = System.getenv("TEST_DATA_PATH") + "\\DSActionPlan.json";

	public void dsACPLoginReviewTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "DossierSubmissionACPLoginReview");
	}

	public void dsACPLoginApprovalTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "DossierSubmissionACPLoginApproval");
	}

	public void dsACPTaskAllocationTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "DossierSubmissionACPTaskAlllocation");
	}

	public void dsACPTExecutionTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "DossierSubmissionACPExecution");
	}

	public void dsACPClosureTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "DossierSubmissionACPClosure");
	}
}
