package com.assureIQ.pages.capa;

import com.assureIQ.utils.ActionUtils;
import com.assureIQ.utils.JsonProcessor;

public class CAPA extends ActionUtils {

	String filePath = System.getenv("TEST_DATA_PATH") + "\\HF\\CAPA.json";

	// Login Initiation
	public void capaLoginInitiationTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "CAPALoginInitiation");
	}

	// Login IHOD Return
	public void capaLoginIHODReturnTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "CAPALoginIHODReturn");
	}

	// Login Re Initiation
	public void capaLoginReInitiationTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "CAPALoginReInitiation");
	}

	// Login IHOD Review
	public void capaLoginIHODTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "CAPALoginIHODReview");
	}

	// Login QA Review Return
	public void capaLoginQAReviewReturnTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "CAPALoginQAReviewReturn");
	}

	// Login Again Re Initiation
	public void capaLoginAgainReInitiationTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "CAPALoginAgainReInitiation");
	}

	// Login IHOD Re Review
	public void capaLoginReIHODTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "CAPALoginIHODReReview");
	}

	// Login QA Review Return
	public void capaLoginQAReviewTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "CAPALoginQAReview");
	}

	// Login QA Re Review
	public void capaLoginReQAReviewTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "CAPALoginQAReReview");
	}

	// Login Initiation - Mandatory_DN Action Plan
	public void capaLoginInitiationWithMandatoryDNActionPlan() {

		JsonProcessor.readJsonDataFromFile(filePath, "CAPALoginInitiationWithMandatoryDNActionPlan");
	}

	// Login Initiation - Mandatory_Dependent Actions Plan
	public void capaLoginInitiationWithMandatoryTGDependentDN() {

		JsonProcessor.readJsonDataFromFile(filePath, "CAPALoginInitiationWithMandatoryTGDependentOnDN");
	}

	// Login Initiation - Mandatory_TG Action Plan
	public void capaLoginInitiationWithMandatoryTGActionPlan() {

		JsonProcessor.readJsonDataFromFile(filePath, "CAPALoginInitiationWithMandatoryTGActionPlan");
	}

	// Login Initiation - Mandatory_OA Action Plan
	public void capaLoginInitiationWithMandatoryOAActionPlan() {

		JsonProcessor.readJsonDataFromFile(filePath, "CAPALoginInitiationWithMandatoryOAActionPlan");
	}

	// Login Initiation - Mandatory_AR Action Plan
	public void capaLoginInitiationWithMandatoryARActionPlan() {

		JsonProcessor.readJsonDataFromFile(filePath, "CAPALoginInitiationWithMandatoryARActionPlan");
	}

	// Login Initiation - Mandatory_SS Action Plan
	public void capaLoginInitiationWithMandatorySSActionPlan() {

		JsonProcessor.readJsonDataFromFile(filePath, "CAPALoginInitiationWithMandatorySSActionPlan");
	}

	// Login Initiation - Mandatory_PM Action Plan
	public void capaLoginInitiationWithMandatoryPMActionPlan() {

		JsonProcessor.readJsonDataFromFile(filePath, "CAPALoginInitiationWithMandatoryPMActionPlan");
	}

	// Login Initiation - Mandatory_VN Action Plan
	public void capaLoginInitiationWithMandatoryVNActionPlan() {

		JsonProcessor.readJsonDataFromFile(filePath, "CAPALoginInitiationWithMandatoryVNActionPlan");
	}

	// Login Initiation - Mandatory_VAL Action Plan
	public void capaLoginInitiationWithMandatoryVALActionPlan() {

		JsonProcessor.readJsonDataFromFile(filePath, "CAPALoginInitiationWithMandatoryVALActionPlan");
	}

	// Login Initiation - Mandatory_QN Action Plan
	public void capaLoginInitiationWithMandatoryQNActionPlan() {

		JsonProcessor.readJsonDataFromFile(filePath, "CAPALoginInitiationWithMandatoryQNActionPlan");
	}

	// Login Initiation - Mandatory_SW Action Plan
	public void capaLoginInitiationWithMandatorySWActionPlan() {

		JsonProcessor.readJsonDataFromFile(filePath, "CAPALoginInitiationWithMandatorySWActionPlan");
	}

	// Login Initiation - Mandatory_CL Action Plan
	public void capaLoginInitiationWithMandatoryCLActionPlan() {

		JsonProcessor.readJsonDataFromFile(filePath, "CAPALoginInitiationWithMandatoryCLActionPlan");
	}

	// Login Initiation - Mandatory_DS Action Plan
	public void capaLoginInitiationWithMandatoryDSActionPlan() {

		JsonProcessor.readJsonDataFromFile(filePath, "CAPALoginInitiationWithMandatoryDSActionPlan");
	}

	// Login Initiation - Mandatory_TS Action Plan
	public void capaLoginInitiationWithMandatoryTSActionPlan() {

		JsonProcessor.readJsonDataFromFile(filePath, "CAPALoginInitiationWithMandatoryTSActionPlan");
	}

	// Login Initiation - Mandatory_UT Action Plan
	public void capaLoginInitiationWithMandatoryUTActionPlan() {

		JsonProcessor.readJsonDataFromFile(filePath, "CAPALoginInitiationWithMandatoryUTActionPlan");
	}

	// Login Initiation - Mandatory_PR Action Plan
	public void capaLoginInitiationWithMandatoryPRActionPlan() {

		JsonProcessor.readJsonDataFromFile(filePath, "CAPALoginInitiationWithMandatoryPRActionPlan");
	}

	// Login Initiation - Mandatory_INV Action Plan
	public void capaLoginInitiationWithMandatoryINVActionPlan() {

		JsonProcessor.readJsonDataFromFile(filePath, "CAPALoginInitiationWithINVActionPlan");
	}

	// Login Initiation - Mandatory_QRM Action Plan
	public void capaLoginInitiationWithMandatoryQRMActionPlan() {

		JsonProcessor.readJsonDataFromFile(filePath, "CAPALoginInitiationWithQRMActionPlan");
	}

	// Login Initiation - Non-Mandatory_DN Action Plan
	public void capaLoginInitiationWithNonMandatoryDNActionPlan() {

		JsonProcessor.readJsonDataFromFile(filePath, "CAPALoginInitiationWithNonMandatoryDN");
	}

	// Login IHOD Drop
	public void capaLoginIHodDropTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "CAPALoginIHODReviewDrop");
	}

	// Login QA Review Drop
	public void capaLoginQAReviewDropTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "CAPALoginQAReviewDrop");
	}

	// Verify Login Re Initiation after ETD raised
	public void capaVerifyLoginReInitiation() {

		JsonProcessor.readJsonDataFromFile(filePath, "VerifyCAPALoginReInitiationAfterETDRaised");
	}

	public void capaVerifyLoginReInitiationAfterDrop() {

		JsonProcessor.readJsonDataFromFile(filePath, "VerifyCAPALoginReInitiationAfterETDDrop");
	}

	// Login QA Review with No Data
	public void capaLoginQAReviewMyTaskWithNoData() {

		JsonProcessor.readJsonDataFromFile(filePath, "CAPALoginQAReviewMyTaskWithNoData");
	}

	// Other Department Comments
	public void capaOTDTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "CAPAOtherDepartmentComments");
	}

	// Other Department Comments - Re Initiation
	public void capaOTDReInitiationTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "CAPAOtherReDepartmentComments");
	}

	public void capaOTDMyTaskWithNoData() {

		JsonProcessor.readJsonDataFromFile(filePath, "CAPAOTDMyTaskWithNoData");
	}

	public void capaOTDMyTaskWithData() {

		JsonProcessor.readJsonDataFromFile(filePath, "CAPAOTDMyTaskWithData");
	}

	// QA Decision and Comments - Approved
	public void capaQADTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "CAPAQADecisionComments");
	}

	// QA Decision and Comments - Rejected
	public void capaQADRejectTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "CAPAQADecisionReject");
	}

	// Closure Initiation
	public void capaClosureInitiationTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "CAPAClosureInitiation");
	}

	// CLosure Approval Return
	public void capaClosureApprovalReturnTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "CAPAClosureApprovalReturn");
	}

	// Closure Re Initiation
	public void capaClosureReInitiationTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "CAPAClosureReInitiation");
	}

	// CLosure Approval
	public void capaClosureApprovalTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "CAPAClosureApproval");
	}

	// CLosure Approval - 2
	public void capaClosureApproval2Transaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "CAPAClosureApproval2");
	}

	public void capaClosureMyTaskWithNoData() {

		JsonProcessor.readJsonDataFromFile(filePath, "CAPAClosureMyTaskWithNoData");
	}

	public void capaClosureMyTaskWithData() {

		JsonProcessor.readJsonDataFromFile(filePath, "CAPAClosureMyTaskWithData");
	}
}
