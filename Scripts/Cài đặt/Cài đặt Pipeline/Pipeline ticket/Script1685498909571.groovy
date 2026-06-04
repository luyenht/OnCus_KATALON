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

WebUI.click(findTestObject('Cài đặt/Pipeline/Pipeline'))

WebUI.click(findTestObject('Cài đặt/Pipeline/button_Thêm trạng thái khác'))

WebUI.click(findTestObject('Cài đặt/Pipeline/button_Lưu lại'))

WebUI.verifyElementText(findTestObject('Cài đặt/Pipeline/div_Vui lòng đặt tên cho trạng thái'), 'Vui lòng đặt tên cho trạng thái')

WebUI.setText(findTestObject('Cài đặt/Pipeline/input_Nhập tên trạng thái'), 'Thất bại')

WebUI.click(findTestObject('Cài đặt/Pipeline/button_Thêm trạng thái khác'))

WebUI.setText(findTestObject('Cài đặt/Pipeline/input_Nhập tên trạng thái'), 'Thất bại')

WebUI.verifyElementText(findTestObject('Cài đặt/Pipeline/div_Verify trùng tên trạng thái'), 'Tên trạng thái phải là duy nhất trong pipeline')

WebUI.mouseOver(findTestObject('Cài đặt/Pipeline/div_Verify trùng tên trạng thái'))

WebUI.click(findTestObject('Cài đặt/Pipeline/Div_Xóa trạng thái'))

WebUI.click(findTestObject('Cài đặt/Pipeline/button_Lưu lại'))

WebUI.verifyElementText(findTestObject('Cài đặt/Pipeline/div_Verify lưu thành công'), 'Lưu thành công')

