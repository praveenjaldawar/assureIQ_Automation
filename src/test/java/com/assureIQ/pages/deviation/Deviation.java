package com.assureIQ.pages.deviation;

import com.assureIQ.utils.ActionUtils;
import com.assureIQ.utils.JsonProcessor;

public class Deviation extends ActionUtils {

	String filePath = System.getenv("TEST_DATA_PATH") + "\\EUGIA\\Deviation.json";

	// Login Initiation
	public void devLoginInitiationTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "DEVLoginInitiation");
	}

	// Login IHOD Return
	public void devLoginIHODReturnTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "DEVLoginIHODReturn");
	}

	// Login Re Initiation
	public void devLoginReInitiationTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "DEVLoginReInitiation");
	}

	// Login IHOD Review
	public void devLoginIHODTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "DEVLoginIHODReview");
	}

	// Login QA Review Return
	public void devLoginQAReviewReturnTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "DEVLoginQAReviewReturn");
	}

	// Login Again Re Initiation
	public void devLoginAgainReInitiationTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "DEVLoginAgainReInitiation");
	}

	// Login IHOD Re Review
	public void devLoginReIHODTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "DEVLoginIHODReReview");
	}

	// Login QA Review Return
	public void devLoginQAReviewTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "DEVLoginQAReview");
	}

	// Login QA Re Review
	public void devLoginReQAReviewTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "DEVLoginQAReReview");
	}

	// Login IHOD - DN Action Plan Mandatory
	public void devLoginIHodTransactionWithMandatoryDN() {

		JsonProcessor.readJsonDataFromFile(filePath, "DEVLoginIHODReviewWithMandatoryDNActionPlan");
	}
	
	// Login IHOD - DN Action Plan Non- Mandatory
		public void devLoginIHodTransactionWithNonMandatoryDN() {

			JsonProcessor.readJsonDataFromFile(filePath, "DEVLoginIHODReviewWithNonMandatoryDNActionPlan");
		}

	// Login IHOD - TG Action Plan
	public void devLoginIHodTransactionWithTG() {

		JsonProcessor.readJsonDataFromFile(filePath, "DEVLoginIHODReviewWithTGActionPlan");
	}

	// Login IHOD - OA Action Plan
	public void devLoginIHodTransactionWithOA() {

		JsonProcessor.readJsonDataFromFile(filePath, "DEVLoginIHODReviewWithOAActionPlan");
	}

	// Login IHOD - AR Action Plan
	public void devLoginIHodTransactionWithAR() {

		JsonProcessor.readJsonDataFromFile(filePath, "DEVLoginIHODReviewWithARActionPlan");
	}

	// Login IHOD - SS Action Plan
	public void devLoginIHodTransactionWithSS() {

		JsonProcessor.readJsonDataFromFile(filePath, "DEVLoginIHODReviewWithSSActionPlan");
	}

	// Login IHOD - PM Action Plan
	public void devLoginIHodTransactionWithPM() {

		JsonProcessor.readJsonDataFromFile(filePath, "DEVLoginIHODReviewWithPMActionPlan");
	}

	// Login IHOD - VN Action Plan
	public void devLoginIHodTransactionWithVN() {

		JsonProcessor.readJsonDataFromFile(filePath, "DEVLoginIHODReviewWithVNActionPlan");
	}

	// Login IHOD - VAL Action Plan
	public void devLoginIHodTransactionWithVAL() {

		JsonProcessor.readJsonDataFromFile(filePath, "DEVLoginIHODReviewWithVALActionPlan");
	}

	// Login IHOD - QN Action Plan
	public void devLoginIHodTransactionWithQN() {

		JsonProcessor.readJsonDataFromFile(filePath, "DEVLoginIHODReviewWithQNActionPlan");
	}

	// Login IHOD - SW Action Plan
	public void devLoginIHodTransactionWithSW() {

		JsonProcessor.readJsonDataFromFile(filePath, "DEVLoginIHODReviewWithSWActionPlan");
	}

	// Login IHOD - CL Action Plan
	public void devLoginIHodTransactionWithCL() {

		JsonProcessor.readJsonDataFromFile(filePath, "DEVLoginIHODReviewWithCLActionPlan");
	}

	// Login IHOD - DS Action Plan
	public void devLoginIHodTransactionWithDS() {

		JsonProcessor.readJsonDataFromFile(filePath, "DEVLoginIHODReviewWithDSActionPlan");
	}

	// Login IHOD - TS Action Plan
	public void devLoginIHodTransactionWithTS() {

		JsonProcessor.readJsonDataFromFile(filePath, "DEVLoginIHODReviewWithTSActionPlan");
	}

	// Login IHOD - UT Action Plan
	public void devLoginIHodTransactionWithUT() {

		JsonProcessor.readJsonDataFromFile(filePath, "DEVLoginIHODReviewWithUTActionPlan");
	}

	// Login IHOD - PR Action Plan
	public void devLoginIHodTransactionWithPR() {

		JsonProcessor.readJsonDataFromFile(filePath, "DEVLoginIHODReviewWithPRActionPlan");
	}

	// Login IHOD - INV Action Plan
	public void devLoginIHodTransactionWithINV() {

		JsonProcessor.readJsonDataFromFile(filePath, "DEVLoginIHODReviewWithINVActionPlan");
	}

	// Login IHOD - QRM Action Plan
	public void devLoginIHodTransactionWithQRM() {

		JsonProcessor.readJsonDataFromFile(filePath, "DEVLoginIHODReviewWithQRMActionPlan");
	}

	// Login IHOD - CNT Action Plan
	public void devLoginIHodTransactionWithCNT() {

		JsonProcessor.readJsonDataFromFile(filePath, "DEVLoginIHODReviewWithCNTActionPlan");
	}

	// Login IHOD - DN and TG Action Plan
	public void devLoginIHodTransactionWithTGDependentDN() {

		JsonProcessor.readJsonDataFromFile(filePath, "DEVLoginIHODReviewWithTGDependentOnDNActionPlan");
	}

	// Login IHOD Drop
	public void devLoginIHodDropTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "DEVLoginIHODReviewDrop");
	}

	// Login QA Review Drop
	public void devLoginQAReviewDropTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "DEVLoginQAReviewDrop");
	}

	// Verify Login Re Initiation after ETD raised
	public void devVerifyLoginReInitiation() {

		JsonProcessor.readJsonDataFromFile(filePath, "VerifyDEVLoginReInitiationAfterETDRaised");
	}

	public void devVerifyLoginReInitiationAfterDrop() {

		JsonProcessor.readJsonDataFromFile(filePath, "VerifyDEVLoginReInitiationAfterETDDrop");
	}

	// Login QA Review with No Data
	public void devLoginQAReviewMyTaskWithNoData() {

		JsonProcessor.readJsonDataFromFile(filePath, "DEVLoginQAReviewMyTaskWithNoData");
	}

	// Other Department Comments
	public void devOTDTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "DEVOtherDepartmentComments");
	}

	// Other Department Comments - Re Initiation
	public void devOTDReInitiationTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "DEVOtherReDepartmentComments");
	}

	public void devOTDMyTaskWithNoData() {

		JsonProcessor.readJsonDataFromFile(filePath, "DEVOTDMyTaskWithNoData");
	}

	public void devOTDMyTaskWithData() {

		JsonProcessor.readJsonDataFromFile(filePath, "DEVOTDMyTaskWithData");
	}

	// QA Decision and Comments - Approved
	public void devQADTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "DEVQADecisionComments");
	}

	// QA Decision and Comments - Rejected
	public void devQADRejectTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "DEVQADecisionReject");
	}

	// Closure Initiation
	public void devClosureInitiationTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "DEVClosureInitiation");
	}

	// CLosure Approval Return
	public void devClosureApprovalReturnTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "DEVClosureApprovalReturn");
	}

	// Closure Re Initiation
	public void devClosureReInitiationTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "DEVClosureReInitiation");
	}

	// CLosure Approval
	public void devClosureApprovalTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "DEVClosureApproval");
	}

	public void devClosureMyTaskWithNoData() {

		JsonProcessor.readJsonDataFromFile(filePath, "VerifyDEVClosureMyTaskWithNoData");
	}
}
