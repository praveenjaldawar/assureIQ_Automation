package com.assureIQ.pages.capa;

import com.assureIQ.utils.ActionUtils;
import com.assureIQ.utils.JsonProcessor;

public class SelectiveReturn extends ActionUtils {

	String filePath = System.getenv("TEST_DATA_PATH") + "\\HF\\CAPA_SelectiveReturn.json";

	// Selective Return From Other Department Comments
	public void capaOTDSRLoginInitiationTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "CAPAOTDSelectiveReturnToLoginInitiation");
	}

	public void capaOTDSRLoginIHODTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "CAPAOTDSelectiveReturnToLoginIHOD");
	}

	public void capaOTDSRLoginQAReviewTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "CAPAOTDSelectiveReturnToLoginQAReview");
	}

	// Selective Return From QA Decision and Comments
	public void capaQADSRLoginInitiationTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "CAPAQADSelectiveReturnToLoginInitiation");
	}

	public void capaQADSRLoginIHODTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "CAPAQADSelectiveReturnToLoginIHOD");
	}

	public void capaQADSRLoginQAReviewTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "CAPAQADSelectiveReturnToLoginQAReview");
	}

	public void capaQADSROtherDepartmentTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "CAPAQADSelectiveReturnToOTDInitiation");
	}
}
