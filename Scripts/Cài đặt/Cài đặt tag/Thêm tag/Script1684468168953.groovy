import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testcase.TestCase as TestCase
import com.kms.katalon.core.testdata.TestData as TestData
import com.kms.katalon.core.testng.keyword.TestNGBuiltinKeywords as TestNGKW
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.Keys as Keys

WebUI.callTestCase(findTestCase('Login oncus/Login'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.click(findTestObject('Cài đặt/Thành viên/a_Cài đặt'))

WebUI.click(findTestObject('Cài đặt/Cài đặt tag/div_tag'))

WebUI.click(findTestObject('Cài đặt/Cài đặt tag/button_thêm tag'))

WebUI.click(findTestObject('Cài đặt/Cài đặt tag/button_tạo tag'))

WebUI.verifyElementText(findTestObject('Cài đặt/Cài đặt tag/div_Verify chọn tag'), 'Vui lòng điền tên tag')

WebUI.setText(findTestObject('Cài đặt/Cài đặt tag/input_Điền tên tag vào đây'), 'Deal')

WebUI.click(findTestObject('Cài đặt/Cài đặt tag/button_huy'))

WebUI.click(findTestObject('Cài đặt/Cài đặt tag/button_hủy'))

WebUI.click(findTestObject('Cài đặt/Cài đặt tag/button_tạo tag'))

WebUI.click(findTestObject('Cài đặt/Cài đặt tag/button_thêm tag'))

WebUI.click(findTestObject('Cài đặt/Cài đặt tag/button_tạo tag'))

WebUI.setText(findTestObject('Cài đặt/Cài đặt tag/input_Điền tên tag vào đây'), 'Deal')

WebUI.verifyElementText(findTestObject('Cài đặt/Cài đặt tag/div_Verify tên tag tồn tại'), 'Tag đã tồn tại')

