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

WebUI.click(findTestObject('Cài đặt/Cài đặt nhóm/img_Cài đặt nhóm'))

WebUI.click(findTestObject('Cài đặt/Cài đặt nhóm/button_thêm nhóm'))

WebUI.click(findTestObject('Cài đặt/Cài đặt nhóm/button_Lưu lại'))

WebUI.verifyElementText(findTestObject('Cài đặt/Cài đặt nhóm/div_Verify vui lòng điền tên nhóm'), 'Vui lòng điền tên nhóm')

WebUI.setText(findTestObject('Cài đặt/Cài đặt nhóm/input_Mô tả'), '')

WebUI.verifyElementText(findTestObject('Cài đặt/Cài đặt nhóm/div_Verify vui lòng điền mô tả nhóm'), 'Vui lòng điền mô tả nhóm')

WebUI.click(findTestObject('Cài đặt/Cài đặt nhóm/button_Lưu lại'))

WebUI.setText(findTestObject('Cài đặt/Cài đặt nhóm/input_Tên nhóm'), 'Nhóm X8')

WebUI.setText(findTestObject('Cài đặt/Cài đặt nhóm/input_Mô tả'), 'Hỗ trợ vấn đề')

WebUI.click(findTestObject('Cài đặt/Cài đặt nhóm/span_hội thoại'))

WebUI.scrollToElement(findTestObject('Cài đặt/Cài đặt nhóm/input_nguyên tắc'), 0)

WebUI.click(findTestObject('Cài đặt/Cài đặt nhóm/input_nguyên tắc'))

WebUI.click(findTestObject('Cài đặt/Cài đặt nhóm/div_Ticket'))

WebUI.scrollToElement(findTestObject('Cài đặt/Cài đặt nhóm/input_Cài nguyên tắc ticket'), 2)

WebUI.click(findTestObject('Cài đặt/Cài đặt nhóm/input_Cài nguyên tắc ticket'))

WebUI.click(findTestObject('Cài đặt/Cài đặt nhóm/button_Lưu lại'))

WebUI.verifyElementText(findTestObject('Cài đặt/Cài đặt nhóm/div_Verify lưu nhóm thành công'), 'Lưu nhóm thành công')

WebUI.scrollToElement(findTestObject('Cài đặt/Cài đặt nhóm/span_Verify nhóm vừa thêm'), 3)

WebUI.verifyElementText(findTestObject('Cài đặt/Cài đặt nhóm/span_Verify nhóm vừa thêm'), 'Nhóm X8')

