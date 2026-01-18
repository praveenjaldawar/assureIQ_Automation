package com.assureIQ.pages.changeControl;

import com.assureIQ.utils.ActionUtils;
import com.assureIQ.utils.JsonProcessor;

public class ForceClosure extends ActionUtils {

	String filePath = System.getenv("TEST_DATA_PATH") + "\\CC_ForceClosure.json";

	public void mainProcessFCInitiationTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "FC_MainProcessInitiation");
	}

	public void mainProcessFCApprovalTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "FC_MainProcessApproval");
	}

	public void mainProcessFCDropTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "FC_MainProcessApprovalDrop");
	}

	// DN Action Plan
	public void dnActionPlanFCInitiationTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "FC_DNActionPlanInitiation");
	}

	public void dnActionPlanFCApprovalTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "FC_DNActionPlanApproval");
	}

	// TG Action Plan
	public void tgActionPlanFCInitiationTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "FC_TGActionPlanInitiation");
	}

	public void tgActionPlanFCApprovalTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "FC_TGActionPlanInitiation");
	}

	// OA Action Plan
	public void oaActionPlanFCInitiationTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "FC_OAActionPlanInitiation");
	}

	public void oaActionPlanFCApprovalTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "FC_OAActionPlanInitiation");
	}

	// AR Action Plan
	public void arActionPlanFCInitiationTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "FC_ARActionPlanInitiation");
	}

	public void arActionPlanFCApprovalTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "FC_ARActionPlanInitiation");
	}

	// SS Action Plan
	public void ssActionPlanFCInitiationTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "FC_SSActionPlanInitiation");
	}

	public void ssActionPlanFCApprovalTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "FC_SSActionPlanInitiation");
	}

	// PM Action Plan
	public void pmActionPlanFCInitiationTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "FC_PMActionPlanInitiation");
	}

	public void pmActionPlanFCApprovalTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "FC_PMActionPlanInitiation");
	}

	// VN Action Plan
	public void vnActionPlanFCInitiationTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "FC_VNActionPlanInitiation");
	}

	public void vnActionPlanFCApprovalTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "FC_VNActionPlanInitiation");
	}

	// VAL Action Plan
	public void valActionPlanFCInitiationTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "FC_VALActionPlanInitiation");
	}

	public void valActionPlanFCApprovalTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "FC_VALActionPlanInitiation");
	}

	// QN Action Plan
	public void qnActionPlanFCInitiationTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "FC_QNActionPlanInitiation");
	}

	public void qnActionPlanFCApprovalTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "FC_QNActionPlanInitiation");
	}

	// SW Action Plan
	public void swActionPlanFCInitiationTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "FC_SWActionPlanInitiation");
	}

	public void swActionPlanFCApprovalTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "FC_SWActionPlanInitiation");
	}

	// CL Action Plan
	public void clActionPlanFCInitiationTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "FC_CLActionPlanInitiation");
	}

	public void clActionPlanFCApprovalTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "FC_CLActionPlanInitiation");
	}

	// DS Action Plan
	public void dsActionPlanFCInitiationTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "FC_DSActionPlanInitiation");
	}

	public void dsActionPlanFCApprovalTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "FC_DSActionPlanInitiation");
	}

	// TS Action Plan
	public void tsActionPlanFCInitiationTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "FC_TSActionPlanInitiation");
	}

	public void tsActionPlanFCApprovalTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "FC_TSActionPlanInitiation");
	}

	// UT Action Plan
	public void utActionPlanFCInitiationTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "FC_UTActionPlanInitiation");
	}

	public void utActionPlanFCApprovalTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "FC_UTActionPlanInitiation");
	}

	// PR Action Plan
	public void prActionPlanFCInitiationTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "FC_PRActionPlanInitiation");
	}

	public void prActionPlanFCApprovalTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "FC_PRActionPlanInitiation");
	}

	// INV Action Plan
	public void invActionPlanFCInitiationTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "FC_INVActionPlanInitiation");
	}

	public void invActionPlanFCApprovalTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "FC_INVActionPlanInitiation");
	}

	// QRM Action Plan
	public void qrmActionPlanFCInitiationTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "FC_QRMActionPlanInitiation");
	}

	public void qrmActionPlanFCApprovalTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "FC_QRMActionPlanInitiation");
	}
}
