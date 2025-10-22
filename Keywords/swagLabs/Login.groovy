package swagLabs

import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject

import com.kms.katalon.core.annotation.Keyword
import com.kms.katalon.core.checkpoint.Checkpoint
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.testcase.TestCase
import com.kms.katalon.core.testdata.TestData
import com.kms.katalon.core.testdata.TestDataFactory
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows

import internal.GlobalVariable

public class Login {

	/*@Keyword
	 def login() {
	 def data = TestDataFactory.findTestData('Data Files/LoginData')
	 int totalRows = data.getRowNumbers()
	 for (int row = 1; row <= totalRows; row++) {
	 String Username = data.getValue('Username', row)
	 String Password = data.getValue('Password',row)
	 WebUI.click(findTestObject('Object Repository/Page_Swag Labs/input_Swag Labs_user-name'))
	 WebUI.setText(findTestObject('Object Repository/Page_Swag Labs/input_Swag Labs_user-name'), Username)
	 WebUI.click(findTestObject('Object Repository/Page_Swag Labs/input_Swag Labs_password'))
	 WebUI.setText(findTestObject('Object Repository/Page_Swag Labs/input_Swag Labs_password'), Password)
	 WebUI.click(findTestObject('Object Repository/Page_Swag Labs/input_Swag Labs_login-button'))
	 WebUI.comment("Logged in with USER + ${Username}")
	 WebUI.verifyElementPresent(findTestObject('Object Repository/Page_Swag Labs/Page_Swag Labs/span_Swag Labs_title'), 5)
	 break
	 }
	 }
	 */

	@Keyword
	def LOGIN(String testDataFile, String Usernameobjpath, String Passwordobjpath, String Loginbtnobj, String Verifyobj) {
		def data = TestDataFactory.findTestData(testDataFile)
		int totalRows = data.getRowNumbers()

		for(int row = 1; row <= totalRows; row++) {
			String Username = data.getValue('Username', row)
			String Password = data.getValue('Password',row)

			WebUI.click(findTestObject(Usernameobjpath))

			WebUI.setText(findTestObject(Usernameobjpath), Username)

			WebUI.click(findTestObject(Passwordobjpath))

			WebUI.setText(findTestObject(Passwordobjpath), Password)

			WebUI.click(findTestObject(Loginbtnobj))

			WebUI.comment("Logged in with USER + ${Username}")

			WebUI.verifyElementPresent(findTestObject(Verifyobj), 5)
		}
	}
}

