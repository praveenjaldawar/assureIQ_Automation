package com.assureIQ.strings;

public enum CommonStrings {

	// Unauthorized User
	UNAUTHORIZED_USERNAME_STEP_DESC("Enter valid userID for the <b>userID</b> field who doesn't "),

	UNAUTHORIZED_USERNAME_ACCEPTANCE("Entered userID should be displayed in protected mode"),

	UNAUTHORIZED_PWD_STEP_DESC("Enter valid password for the <b>Password</b> field who doesn't "),

	UNAUTHORIZED_PWD_ACCEPTANCE("Entered password should be displayed in protected mode"),

	// Authorized User
	AUTHORIZED_COMPANY_STEP_DESC("Enter valid company code for the <b>company</b> field who "),

	AUTHORIZED_COMPANY_ACCEPTANCE("Entered company should be displayed in visible mode"),

	AUTHORIZED_USERNAME_STEP_DESC("Enter valid userID for the <b>userID</b> field who "),

	AUTHORIZED_USERNAME_ACCEPTANCE("Entered userID should be displayed in protected mode"),

	AUTHORIZED_PWD_STEP_DESC("Enter valid password for the <b>Password</b> field who "),

	AUTHORIZED_PWD_ACCEPTANCE("Entered password should be displayed in protected mode"),

	PROCEED_STEP_DESC("Click on Login button"),

	PROCEED_ACCEPTANCE("Home Page should be displayed"),

	LOGOUT_STEP_DESC("Click on Logout button"),

	LOGOUT_ACCEPTANCE("Login Page should be displayed"),

	LOGOUT_ACTUAL_ACCEPTANCE("Login Page is displayed."),

	OPENING_CURLY_BRACKET("("),

	CLOSING_CURLY_BRACKET(")"),

	EMPTY("");

	private final String commonStrings;

	CommonStrings(String CommonStrings) {
		this.commonStrings = CommonStrings;
	}

	public String getCommonStrings() {
		return commonStrings;
	}
}
