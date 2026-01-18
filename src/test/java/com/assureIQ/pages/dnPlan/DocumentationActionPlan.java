package com.assureIQ.pages.dnPlan;

import com.assureIQ.utils.ActionUtils;
import com.assureIQ.utils.JsonProcessor;

public class DocumentationActionPlan extends ActionUtils {

	String filePath = System.getenv("TEST_DATA_PATH") + "\\DNActionPlan.json";

	public void dnACPLoginReviewReturnTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "DocumentationACPLoginReviewReturn");
	}

	public void dnACPLoginReviewReInitiationTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "DocumentationACPLoginReviewReInitiation");
	}

	public void dnACPLoginReviewTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "DocumentationACPLoginReview");
	}

	public void dnACPLoginApprovalTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "DocumentationACPLoginApproval");
	}

	public void dnACPTaskAllocationTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "DocumentationACPTaskAlllocation");
	}

	public void dnACPTExecutionTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "DocumentationACPExecution");
	}

	public void dnACPClosureTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "DocumentationACPClosure");
	}

	public void dnACPLoginReviewMyTaskWithNoData() {

		JsonProcessor.readJsonDataFromFile(filePath, "DocumentationACPLoginReviewWithNoData");
	}

	public void dnACPTaskAllocationMyTaskWithNoData() {

		JsonProcessor.readJsonDataFromFile(filePath, "DocumentationACPTaskAlllocationWithNoData");
	}

	public void verifyCCDNAcpLoginReInitiation() {

		JsonProcessor.readJsonDataFromFile(filePath, "VerifyCC_DNACPLoginReInitiationAfterETDRaised");
	}

	public void verifyCCDNAcpLoginReInitiationAfterDrop() {

		JsonProcessor.readJsonDataFromFile(filePath, "VerifyCC_DNACPLoginReInitiationAfterETDDrop");
	}

	public void verifyDevDNAcpLoginReInitiation() {

		JsonProcessor.readJsonDataFromFile(filePath, "VerifyDev_DNACPLoginReInitiationAfterETDRaised");
	}

	public void verifyDevDNAcpLoginReInitiationAfterDrop() {

		JsonProcessor.readJsonDataFromFile(filePath, "VerifyDev_DNACPLoginReInitiationAfterETDDrop");
	}

	public void verifyCAPADNAcpLoginReInitiation() {

		JsonProcessor.readJsonDataFromFile(filePath, "VerifyCAPA_DNACPLoginReInitiationAfterETDRaised");
	}

	public void verifyCAPADNAcpLoginReInitiationAfterDrop() {

		JsonProcessor.readJsonDataFromFile(filePath, "VerifyCAPA_DNACPLoginReInitiationAfterETDDrop");
	}
}
