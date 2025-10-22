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
import CustomKeywords
import cucumber.api.java.en.Given
import cucumber.api.java.en.And
import cucumber.api.java.en.Then
import cucumber.api.java.en.When

public class Flow {

	@Given("I launch the browser and navigate to the Login page of Swag Labs")
	def launch() {
		CustomKeywords.'swagLabs.BrowserInvoke.website'('https://www.saucedemo.com/')
		//CustomKeywords.'swagLabs.BrowserInvoke.LaunchWebsite'()
	}

	@When("i login into swaglabs")
	def login() {
		CustomKeywords.'swagLabs.Login.LOGIN'('Data Files/LoginData', 'Object Repository/Page_Swag Labs/input_Swag Labs_user-name', 'Object Repository/Page_Swag Labs/input_Swag Labs_password', 'Object Repository/Page_Swag Labs/input_Swag Labs_login-button', 'Object Repository/Page_Swag Labs/Page_Swag Labs/span_Swag Labs_title')
		//CustomKeywords.'swagLabs.Login.login'()
	}

	@And("add product to cart and click on cart")
	def cart() {
		CustomKeywords.'swagLabs.scrollToElement.ScrollToElementAndClick'(findTestObject('Object Repository/Page_Swag Labs/div_Add to cart_inventory_item'),findTestObject('Object Repository/Page_Swag Labs/div_Add to cart_inventory_item_name'), 5)
		WebUI.click(findTestObject('Object Repository/Page_Swag Labs/button_15.99_add-to-cart'))
	}

	@And("click on checkout button")
	def checkout() {
		WebUI.click(findTestObject('Object Repository/Page_Swag Labs/a_Swag Labs_shopping_cart_link'))
		WebUI.click(findTestObject('Object Repository/Page_Swag Labs/button_Continue Shopping_checkout'))
	}

	@And("enter details in checkout page, click continue and finish buttons")
	def productpurchased() {
		CustomKeywords.'swagLabs.checkoutDetails.fillCheckoutDetailsFromExcel'()
		WebUI.click(findTestObject('Object Repository/finish/Page_Swag Labs/button_Cancel_finish'))
	}

	@And("order should be placed successfully, click on home page button and navigate to products page")
	def orderplaced() {
		WebUI.click(findTestObject('Object Repository/finish/Page_Swag Labs/button_Your order has been dispatched, and _4011f3'))
		WebUI.verifyElementPresent(findTestObject('Object Repository/Page_Swag Labs/Page_Swag Labs/span_Swag Labs_title'), 3)
		WebUI.comment("Order is placed successfully")
	}
	@Then("Log out")
	def logout() {
		WebUI.click(findTestObject('Object Repository/finish/Page_Swag Labs/button_About_react-burger-menu-btn'))
		WebUI.click(findTestObject('Object Repository/finish/Page_Swag Labs/a_About_logout_sidebar_link'))
		WebUI.verifyElementPresent(findTestObject('Object Repository/finish/Page_Swag Labs/div_standard_userlocked_out_userproblem_use_68c467'), 5)
		WebUI.comment("User logged out successfully")
		WebUI.closeBrowser()
	}
}
