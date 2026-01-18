package com.assureIQ.pages.oaPlan;

import com.assureIQ.utils.ActionUtils;
import com.assureIQ.utils.JsonProcessor;

public class OtherActionPlan extends ActionUtils {
	
	String filePath = System.getenv("TEST_DATA_PATH") + "\\EUGIA\\OAActionPlan.json";

	public void oaACPLoginReviewTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "OtherACPLoginReview");
	}

	public void oaACPLoginApprovalTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "OtherACPLoginApproval");
	}

	public void oaACPTaskAllocationTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "OtherACPTaskAlllocation");
	}

	public void oaACPExecutionInitiationTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "OtherACPExecutionInitiation");
	}

	public void oaACPExecutionApprovlTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "OtherACPExecutionApproval");
	}

	public void oaACPClosureTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "OtherACPClosure");
	}
}
