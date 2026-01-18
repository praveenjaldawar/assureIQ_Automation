package com.assureIQ.pages.changeControl;

import com.assureIQ.utils.ActionUtils;
import com.assureIQ.utils.JsonProcessor;

public class SelectiveReturn extends ActionUtils {
	
	String filePath = System.getenv("TEST_DATA_PATH") + "\\EUGIA\\CC_SelectiveReturn.json";

	// Selective Return From Other Department Comments
	public void ccOTDSRLoginInitiationTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "CCOTDSelectiveReturnToLoginInitiation");
	}

	public void ccOTDSRLoginIHODTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "CCOTDSelectiveReturnToLoginIHOD");
	}

	public void ccOTDSRLoginQAReviewTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "CCOTDSelectiveReturnToLoginQAReview");
	}

	// Selective Return From QA Decision and Comments
	public void ccQADSRLoginInitiationTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "CCQADSelectiveReturnToLoginInitiation");
	}

	public void ccQADSRLoginIHODTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "CCQADSelectiveReturnToLoginIHOD");
	}

	public void ccQADSRLoginQAReviewTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "CCQADSelectiveReturnToLoginQAReview");
	}

	public void ccQADSROtherDepartmentTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "CCQADSelectiveReturnToOTDInitiation");
	}
}
