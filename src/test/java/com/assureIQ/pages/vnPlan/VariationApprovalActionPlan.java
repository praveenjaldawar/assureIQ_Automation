package com.assureIQ.pages.vnPlan;

import com.assureIQ.utils.ActionUtils;
import com.assureIQ.utils.JsonProcessor;

public class VariationApprovalActionPlan extends ActionUtils {

	String filePath = System.getenv("TEST_DATA_PATH") + "\\VNActionPlan.json";

	public void vnACPLoginReviewTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "VariationApprovalACPLoginReview");
	}

	public void vnACPLoginApprovalTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "VariationApprovalACPLoginApproval");
	}

	public void vnACPTaskAllocationTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "VariationApprovalACPTaskAlllocation");
	}

	public void vnACPTExecutionTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "VariationApprovalACPExecution");
	}

	public void vnACPClosureTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "VariationApprovalACPClosure");
	}
}
