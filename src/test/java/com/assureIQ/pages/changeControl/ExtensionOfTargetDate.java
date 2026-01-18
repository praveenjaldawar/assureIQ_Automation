package com.assureIQ.pages.changeControl;

import com.assureIQ.utils.ActionUtils;
import com.assureIQ.utils.JsonProcessor;

public class ExtensionOfTargetDate extends ActionUtils {

	String filePath = System.getenv("TEST_DATA_PATH") + "\\CC_ETD.json";

	// Main Process - ETD Initiation Transaction
	public void mainProcessETDInitiationTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "ETD_MainProcessInitiation");
	}

	// Review Return Transaction
	public void mainProcessETDReviewReturnTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "ETD_MainProcess1stApprovalReturn");
	}

	// Re Initiation Transaction
	public void mainProcessETDReInitiationTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "ETD_MainProcessReInitiation");
	}

	// Review Transaction
	public void mainProcessETDReviewTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "ETD_MainProcess1stApproval");
	}

	// Approval Return Transaction
	public void mainProcessETDApproveReturnTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "ETD_MainProcess2ndApprovalReturn");
	}

	// Re Initiation Transaction
	public void mainProcessETDAgainReInitiationTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "ETD_MainProcessAgainReInitiation");
	}

	// Review Transaction
	public void mainProcessETDReReviewTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "ETD_MainProcess1stReApproval");
	}

	// Approval Transaction
	public void mainProcessETDApproveTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "ETD_MainProcess2ndApproval");
	}

	// Main Process - Transaction
	public void etd1stApprovalDropTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "ETD_1stApprovalDrop");
	}

	public void etd2ndApprovalDropTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "ETD_2ndApprovalDrop");
	}

	// DN Action Plan
	public void dnActionPlanETDInitiationTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "ETD_DNActionPlanInitiation");
	}

	public void dnActionPlanETDReviewTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "ETD_DNActionPlan1stApproval");
	}

	public void dnActionPlanETDApproveTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "ETD_DNActionPlan2ndApproval");
	}

	// TG Action Plan
	public void tgActionPlanETDInitiationTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "ETD_TGActionPlanInitiation");
	}

	public void tgActionPlanETDReviewTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "ETD_TGActionPlan1stApproval");
	}

	public void tgActionPlanETDApproveTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "ETD_TGActionPlan2ndApproval");
	}

	// OA Action Plan
	public void oaActionPlanETDInitiationTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "ETD_OAActionPlanInitiation");
	}

	public void oaActionPlanETDReviewTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "ETD_OAActionPlan1stApproval");
	}

	public void oaActionPlanETDApproveTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "ETD_OAActionPlan2ndApproval");
	}

	// AR Action Plan
	public void arActionPlanETDInitiationTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "ETD_ARActionPlanInitiation");
	}

	public void arActionPlanETDReviewTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "ETD_ARActionPlan1stApproval");
	}

	public void arActionPlanETDApproveTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "ETD_ARActionPlan2ndApproval");
	}

	// SS Action Plan
	public void ssActionPlanETDInitiationTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "ETD_SSActionPlanInitiation");
	}

	public void ssActionPlanETDReviewTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "ETD_SSActionPlan1stApproval");
	}

	public void ssActionPlanETDApproveTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "ETD_SSActionPlan2ndApproval");
	}

	// PM Action Plan
	public void pmActionPlanETDInitiationTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "ETD_PMActionPlanInitiation");
	}

	public void pmActionPlanETDReviewTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "ETD_PMActionPlan1stApproval");
	}

	public void pmActionPlanETDApproveTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "ETD_PMActionPlan2ndApproval");
	}

	// VN Action Plan
	public void vnActionPlanETDInitiationTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "ETD_VNActionPlanInitiation");
	}

	public void vnActionPlanETDReviewTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "ETD_VNActionPlan1stApproval");
	}

	public void vnActionPlanETDApproveTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "ETD_VNActionPlan2ndApproval");
	}

	// VAL Action Plan
	public void valActionPlanETDInitiationTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "ETD_VALActionPlanInitiation");
	}

	public void valActionPlanETDReviewTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "ETD_VALActionPlan1stApproval");
	}

	public void valActionPlanETDApproveTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "ETD_VALActionPlan2ndApproval");
	}

	// QN Action Plan
	public void qnActionPlanETDInitiationTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "ETD_QNActionPlanInitiation");
	}

	public void qnActionPlanETDReviewTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "ETD_QNActionPlan1stApproval");
	}

	public void qnActionPlanETDApproveTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "ETD_QNActionPlan2ndApproval");
	}

	// SW Action Plan
	public void swActionPlanETDInitiationTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "ETD_SWActionPlanInitiation");
	}

	public void swActionPlanETDReviewTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "ETD_SWActionPlan1stApproval");
	}

	public void swActionPlanETDApproveTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "ETD_SWActionPlan2ndApproval");
	}

	// CL Action Plan
	public void clActionPlanETDInitiationTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "ETD_CLActionPlanInitiation");
	}

	public void clActionPlanETDReviewTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "ETD_CLActionPlan1stApproval");
	}

	public void clActionPlanETDApproveTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "ETD_CLActionPlan2ndApproval");
	}

	// DS Action Plan
	public void dsActionPlanETDInitiationTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "ETD_DSActionPlanInitiation");
	}

	public void dsActionPlanETDReviewTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "ETD_DSActionPlan1stApproval");
	}

	public void dsActionPlanETDApproveTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "ETD_DSActionPlan2ndApproval");
	}

	// TS Action Plan
	public void tsActionPlanETDInitiationTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "ETD_TSActionPlanInitiation");
	}

	public void tsActionPlanETDReviewTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "ETD_TSActionPlan1stApproval");
	}

	public void tsActionPlanETDApproveTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "ETD_TSActionPlan2ndApproval");
	}

	// UT Action Plan
	public void utActionPlanETDInitiationTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "ETD_UTActionPlanInitiation");
	}

	public void utActionPlanETDReviewTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "ETD_UTActionPlan1stApproval");
	}

	public void utActionPlanETDApproveTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "ETD_UTActionPlan2ndApproval");
	}

	// PR Action Plan
	public void prActionPlanETDInitiationTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "ETD_PRActionPlanInitiation");
	}

	public void prActionPlanETDReviewTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "ETD_PRActionPlan1stApproval");
	}

	public void prActionPlanETDApproveTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "ETD_PRActionPlan2ndApproval");
	}

	// INV Action Plan
	public void invActionPlanETDInitiationTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "ETD_INVActionPlanInitiation");
	}

	public void invActionPlanETDReviewTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "ETD_INVActionPlan1stApproval");
	}

	public void invActionPlanETDApproveTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "ETD_INVActionPlan2ndApproval");
	}

	// QRM Action Plan
	public void qrmActionPlanETDInitiationTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "ETD_QRMActionPlanInitiation");
	}

	public void qrmActionPlanETDReviewTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "ETD_QRMActionPlan1stApproval");
	}

	public void qrmActionPlanETDApproveTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "ETD_QRMActionPlan2ndApproval");
	}

	// Both - Main Process and Action Plan
	public void bothETDInitiationTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "ETD_MainProcess_ActionPlanInitiation");
	}

	public void bothETDReviewTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "ETD_MainProcess_ActionPlan1stApproval");
	}

	public void bothETDApproveTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "ETD_MainProcess_ActionPlan2ndApproval");
	}
}
