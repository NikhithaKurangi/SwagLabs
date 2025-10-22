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
import com.kms.katalon.keyword.excel.ExcelKeywords

import internal.GlobalVariable

public class checkoutDetails {

	@Keyword
	def fillCheckoutDetailsFromExcel() {

		def data = TestDataFactory.findTestData('Data Files/LoginData')
		int totalRows = data.getRowNumbers()

		String excelPath = "C:/Users/nikhitha.kurangi/Katalon Studio/SWAGLABS1/Data Files/Login.xlsx"

		def workbook = ExcelKeywords.getWorkbook(excelPath)
		def sheet = ExcelKeywords.getExcelSheet(workbook, workbook.getSheetName(0))

		for (int row = 1; row <= totalRows; row++) {

			String firstName = "user_" + getRandomString(5)
			ExcelKeywords.setValueToCellByIndex(sheet, row, 2, firstName)

			String lastName = "user_" + getRandomString(5)
			ExcelKeywords.setValueToCellByIndex(sheet, row, 3, lastName)

			String postalCode = getRandomPostalCode()
			ExcelKeywords.setValueToCellByIndex(sheet, row, 4, postalCode)

			WebUI.comment("Using Checkout Data => ${firstName}, ${lastName}, ${postalCode}")

			WebUI.setText(findTestObject('Object Repository/Page_Swag Labs/Page_Swag Labs/input_Checkout Your Information_first-name'), firstName)
			WebUI.setText(findTestObject('Object Repository/Page_Swag Labs/Page_Swag Labs/input_Checkout Your Information_last-name'), lastName)
			WebUI.setText(findTestObject('Object Repository/Page_Swag Labs/Page_Swag Labs/input_Checkout Your Information_postal-code'), postalCode)
			WebUI.click(findTestObject('Object Repository/Page_Swag Labs/Page_Swag Labs/input_Cancel_continue'))

			WebUI.comment("Checkout details submitted for ${firstName}, ${lastName}, ${postalCode}")
			break
		}

		ExcelKeywords.saveWorkbook(excelPath, workbook)
		workbook.close()
		WebUI.comment("Excel file updated successfully with generated values!")
	}


	def getRandomString(int length) {
		String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz"
		String result = ""
		Random random = new Random()

		for (int i = 0; i < length; i++) {
			int index = random.nextInt(chars.length())
			result = result + chars.charAt(index)
		}

		return result
	}

	def getRandomPostalCode() {
		Random random = new Random()
		int postal = 100000 + random.nextInt(900000)
		return "${postal}"
	}
}
