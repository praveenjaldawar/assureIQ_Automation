package com.assureIQ.pages.changeControl;

import com.assureIQ.utils.ActionUtils;
import com.assureIQ.utils.JsonProcessor;

public class ChangeControl extends ActionUtils {

	String filePath = System.getenv("TEST_DATA_PATH") + "\\EUGIA\\ChangeControl.json";

	// Login Initiation
	public void ccLoginInitiationTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "ChangeControlLoginInitiation");
	}

	// Login IHOD Return
	public void ccLoginIHODReturnTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "CCLoginIHODReturn");
	}

	// Login Re Initiation
	public void ccLoginReInitiationTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "CCLoginReInitiation");
	}

	// Login IHOD Review
	public void ccLoginIHODTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "CCLoginIHODReview");
	}

	// Login QA Review Return
	public void ccLoginQAReviewReturnTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "CCLoginQAReviewReturn");
	}

	// Login Again Re Initiation
	public void ccLoginAgainReInitiationTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "CCLoginAgainReInitiation");
	}

	// Login IHOD Re Review
	public void ccLoginReIHODTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "CCLoginIHODReReview");
	}

	// Login QA Review
	public void ccLoginQAReviewTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "CCLoginQAReview");
	}

	// Login QA Re Review
	public void ccLoginReQAReviewTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "CCLoginQAReReview");
	}

	// Login IHOD - DN Action Plan
	public void ccLoginIHodTransactionWithDN() {

		JsonProcessor.readJsonDataFromFile(filePath, "CCLoginIHODReviewWithDNActionPlan");
	}

	// Login IHOD - TG Action Plan
	public void ccLoginIHodTransactionWithTG() {

		JsonProcessor.readJsonDataFromFile(filePath, "CCLoginIHODReviewWithTGActionPlan");
	}

	// Login IHOD - OA Action Plan
	public void ccLoginIHodTransactionWithOA() {

		JsonProcessor.readJsonDataFromFile(filePath, "CCLoginIHODReviewWithOAActionPlan");
	}

	// Login IHOD - AR Action Plan
	public void ccLoginIHodTransactionWithAR() {

		JsonProcessor.readJsonDataFromFile(filePath, "CCLoginIHODReviewWithARActionPlan");
	}

	// Login IHOD - SS Action Plan
	public void ccLoginIHodTransactionWithSS() {

		JsonProcessor.readJsonDataFromFile(filePath, "CCLoginIHODReviewWithSSActionPlan");
	}

	// Login IHOD - PM Action Plan
	public void ccLoginIHodTransactionWithPM() {

		JsonProcessor.readJsonDataFromFile(filePath, "CCLoginIHODReviewWithPMActionPlan");
	}

	// Login IHOD - VN Action Plan
	public void ccLoginIHodTransactionWithVN() {

		JsonProcessor.readJsonDataFromFile(filePath, "CCLoginIHODReviewWithVNActionPlan");
	}

	// Login IHOD - VAL Action Plan
	public void ccLoginIHodTransactionWithVAL() {

		JsonProcessor.readJsonDataFromFile(filePath, "CCLoginIHODReviewWithVALActionPlan");
	}

	// Login IHOD - QN Action Plan
	public void ccLoginIHodTransactionWithQN() {

		JsonProcessor.readJsonDataFromFile(filePath, "CCLoginIHODReviewWithQNActionPlan");
	}

	// Login IHOD - SW Action Plan
	public void ccLoginIHodTransactionWithSW() {

		JsonProcessor.readJsonDataFromFile(filePath, "CCLoginIHODReviewWithSWActionPlan");
	}

	// Login IHOD - CL Action Plan
	public void ccLoginIHodTransactionWithCL() {

		JsonProcessor.readJsonDataFromFile(filePath, "CCLoginIHODReviewWithCLActionPlan");
	}

	// Login IHOD - DS Action Plan
	public void ccLoginIHodTransactionWithDS() {

		JsonProcessor.readJsonDataFromFile(filePath, "CCLoginIHODReviewWithDSActionPlan");
	}

	// Login IHOD - TS Action Plan
	public void ccLoginIHodTransactionWithTS() {

		JsonProcessor.readJsonDataFromFile(filePath, "CCLoginIHODReviewWithTSActionPlan");
	}

	// Login IHOD - UT Action Plan
	public void ccLoginIHodTransactionWithUT() {

		JsonProcessor.readJsonDataFromFile(filePath, "CCLoginIHODReviewWithUTActionPlan");
	}

	// Login IHOD - PR Action Plan
	public void ccLoginIHodTransactionWithPR() {

		JsonProcessor.readJsonDataFromFile(filePath, "CCLoginIHODReviewWithPRActionPlan");
	}

	// Login IHOD - INV Action Plan
	public void ccLoginIHodTransactionWithINV() {

		JsonProcessor.readJsonDataFromFile(filePath, "CCLoginIHODReviewWithINVActionPlan");
	}

	// Login IHOD - QRM Action Plan
	public void ccLoginIHodTransactionWithQRM() {

		JsonProcessor.readJsonDataFromFile(filePath, "CCLoginIHODReviewWithQRMActionPlan");
	}

	// Login IHOD - CNT Action Plan
	public void ccLoginIHodTransactionWithCNT() {

		JsonProcessor.readJsonDataFromFile(filePath, "CCLoginIHODReviewWithCNTActionPlan");
	}

	// Login IHOD - DN and TG Action Plan
	public void ccLoginIHodTransactionWithDNTG() {

		JsonProcessor.readJsonDataFromFile(filePath, "CCLoginIHODReviewWithDNTGActionPlan");
	}

	// Login IHOD - DN and TG Action Plan
	public void ccLoginIHodTransactionWithTGDependentDN() {

		JsonProcessor.readJsonDataFromFile(filePath, "CCLoginIHODReviewWithTGDependentOnDNActionPlan");
	}

	// Login IHOD Drop
	public void ccLoginIHodDropTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "CCLoginIHODReviewDrop");
	}

	// Login QA Review Drop
	public void ccLoginQAReviewDropTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "CCLoginQAReviewDrop");
	}

	// Verify Login Re Initiation after ETD raised
	public void ccVerifyLoginReInitiation() {

		JsonProcessor.readJsonDataFromFile(filePath, "VerifyCCLoginReInitiationAfterETDRaised");
	}

	public void ccVerifyLoginReInitiationAfterDrop() {

		JsonProcessor.readJsonDataFromFile(filePath, "VerifyCCLoginReInitiationAfterETDDrop");
	}

	// Login QA Review with No Data
	public void ccLoginQAReviewMyTaskWithNoData() {

		JsonProcessor.readJsonDataFromFile(filePath, "CCLoginQAReviewMyTaskWithNoData");
	}

	// Other Department Comments - Initiation
	public void ccOTDTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "CCOtherDepartmentComments");
	}

	// Other Department Comments - Re Initiation
	public void ccOTDReInitiationTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "CCOtherReDepartmentComments");
	}

	public void ccOTDMyTaskWithNoData() {

		JsonProcessor.readJsonDataFromFile(filePath, "CCOTDMyTaskWithNoData");
	}

	public void ccOTDMyTaskWithData() {

		JsonProcessor.readJsonDataFromFile(filePath, "CCOTDMyTaskWithData");
	}

	// QA Decision and Comments - Approved
	public void ccQADTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "CCQADecisionComments");
	}

	// QA Decision and Comments - Rejected
	public void ccQADRejectTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "CCQADecisionReject");
	}

	// Closure Initiation
	public void ccClosureInitiationTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "ChangeControlClosureInitiation");
	}

	// CLosure Approval Return
	public void ccClosureApprovalReturnTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "ChangeControlClosureApprovalReturn");
	}

	// Closure Re Initiation
	public void ccClosureReInitiationTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "ChangeControlClosureReInitiation");
	}

	// CLosure Approval
	public void ccClosureApprovalTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "ChangeControlClosureApproval");
	}

	// CLosure Approval
	public void ccClosure2ApprovalTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "ChangeControlClosure2Approval");
	}

	public void ccClosureMyTaskWithNoData() {

		JsonProcessor.readJsonDataFromFile(filePath, "ChangeControlClosureMyTaskWithNoData");
	}

	public void ccClosureMyTaskWithData() {

		JsonProcessor.readJsonDataFromFile(filePath, "ChangeControlClosureMyTaskWithData");
	}
}
