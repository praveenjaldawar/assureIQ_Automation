package com.assureIQ.pages.deviation;

import com.assureIQ.utils.ActionUtils;
import com.assureIQ.utils.JsonProcessor;

public class SelectiveReturn extends ActionUtils {
	
	String filePath = System.getenv("TEST_DATA_PATH") + "\\DEV_SelectiveReturn.json";

	// Selective Return From Other Department Comments
	public void devOTDSRLoginInitiationTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "DEVOTDSelectiveReturnToLoginInitiation");
	}

	public void devOTDSRLoginIHODTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "DEVOTDSelectiveReturnToLoginIHOD");
	}

	public void devOTDSRLoginQAReviewTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "DEVOTDSelectiveReturnToLoginQAReview");
	}

	// Selective Return From QA Decision and Comments
	public void devQADSRLoginInitiationTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "DEVQADSelectiveReturnToLoginInitiation");
	}

	public void devQADSRLoginIHODTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "DEVQADSelectiveReturnToLoginIHOD");
	}

	public void devQADSRLoginQAReviewTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "DEVQADSelectiveReturnToLoginQAReview");
	}

	public void devQADSROtherDepartmentTransaction() {

		JsonProcessor.readJsonDataFromFile(filePath, "DEVQADSelectiveReturnToOTDInitiation");
	}
}
