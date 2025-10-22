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
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows

import internal.GlobalVariable

public class BrowserInvoke {
	/*@Keyword
	 def LaunchWebsite() {
	 WebUI.openBrowser('')
	 WebUI.navigateToUrl('https://www.saucedemo.com/')
	 WebUI.maximizeWindow()
	 WebUI.verifyElementPresent(findTestObject('Object Repository/Page_Swag Labs/div_standard_userlocked_out_userproblem_userperformance_glitch_usererror_uservisual_user_login_logo'),5)
	 }*/

	@Keyword
	def website(url) {
		try {
			WebUI.openBrowser('')
			WebUI.navigateToUrl(url)
			WebUI.maximizeWindow()
			WebUI.comment("Successfully launced the browser : ${url}")
		}catch(Exception e) {
			WebUI.comment("Unable to invoke/launch browser : ${url}")
		}
	}
}


