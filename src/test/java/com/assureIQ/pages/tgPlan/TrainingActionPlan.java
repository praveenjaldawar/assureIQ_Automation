package com.assureIQ.pages.tgPlan;

import com.assureIQ.utils.ActionUtils;
import com.assureIQ.utils.JsonProcessor;

public class TrainingActionPlan extends ActionUtils {

	String filePath = System.getenv("TEST_DATA_PATH") + "\\TGActionPlan.json";

	public void tgACPLoginReviewTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "TrainingACPLoginReview");
	}

	public void tgACPLoginApprovalTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "TrainingACPLoginApproval");
	}

	public void tgACPTaskAllocationTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "TrainingACPTaskAlllocation");
	}

	public void tgACPTExecutionInitiationTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "TrainingACPExecutionInitiation");
	}
	
	public void tgACPTExecutionReviewTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "TrainingACPExecutionReview");
	}

	public void tgACPTExecutionApprovalTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "TrainingACPExecutionApproval");
	}

	public void tgACPClosureTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "TrainingACPClosure");
	}

	public void tgACPLoginReviewWithData() {

		JsonProcessor.readJsonDataFromFile(filePath, "TrainingACPLoginReviewWithData");
	}
}
