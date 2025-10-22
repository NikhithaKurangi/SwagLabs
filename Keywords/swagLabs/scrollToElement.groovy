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

public class scrollToElement {

	@Keyword
	def ScrollToElementAndClick(TestObject testObject1,TestObject testObject2, int timeout) {
		try {
			WebUI.delay(5)
			WebUI.scrollToElement(testObject1, timeout)
			WebUI.verifyElementText(testObject1, 'Test.allTheThings() T-Shirt (Red)')
			WebUI.comment("testObject1 text is verified")
			WebUI.click(testObject1)
			WebUI.comment("Successfully clicked on element: " + testObject1.getObjectId())

			WebUI.waitForElementVisible(testObject2, timeout)
			WebUI.verifyElementText(testObject2, 'Test.allTheThings() T-Shirt (Red)')
			WebUI.comment("testObject2 text is verified")
		}catch(Exception e) {
			WebUI.comment("Element not found or not clickable: " + testObject1.getObjectId())
		}
	}
}
