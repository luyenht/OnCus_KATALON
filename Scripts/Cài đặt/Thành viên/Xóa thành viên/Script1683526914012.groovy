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

WebUI.click(findTestObject('Cài đặt/Thành viên/img_Chọn thành viên'))

WebUI.scrollToElement(findTestObject('Cài đặt/Thành viên/li_Thành viên được mời'), 10)

WebUI.click(findTestObject('Cài đặt/Thành viên/li_Thành viên được mời'))

WebUI.verifyElementText(findTestObject('Cài đặt/Thành viên/div_Verify title thành viên được mời'), 'Thành viên được mời')

WebUI.verifyElementText(findTestObject('Cài đặt/Thành viên/div_Verify sửa thành viên'), 'Nguyễn Hữu Giang')

WebUI.click(findTestObject('Cài đặt/Thành viên/button_Cài đặt'))

WebUI.click(findTestObject('Cài đặt/Thành viên/span_Xóa thành viên'))

WebUI.verifyElementText(findTestObject('Cài đặt/Thành viên/div_Verify xác nhận xóa lời mời'), 'Xác nhận xóa lời mời')

WebUI.click(findTestObject('Cài đặt/Thành viên/button_Hủy xóa'))

WebUI.click(findTestObject('Cài đặt/Thành viên/button_Cài đặt'))

WebUI.click(findTestObject('Cài đặt/Thành viên/span_Xóa thành viên'))

WebUI.verifyElementText(findTestObject('Cài đặt/Thành viên/div_Verify xác nhận xóa lời mời'), 'Xác nhận xóa lời mời')

WebUI.click(findTestObject('Cài đặt/Thành viên/button_Xác nhận xóa'))

