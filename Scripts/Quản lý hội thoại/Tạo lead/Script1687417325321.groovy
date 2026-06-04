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

WebUI.scrollToElement(findTestObject('Quản lý hội thoại/span_Chọn hội thoại'), 3)

WebUI.click(findTestObject('Quản lý hội thoại/span_Tất cả hội thoại'))

WebUI.verifyElementText(findTestObject('Quản lý hội thoại/Span_hội thoại'), 'Trang Anh')

WebUI.click(findTestObject('Quản lý hội thoại/Span_hội thoại'))

WebUI.click(findTestObject('Quản lý hội thoại/button_Lead mới'))

WebUI.click(findTestObject('Quản lý hội thoại/button_Lưu lead'))

WebUI.verifyElementText(findTestObject('Quản lý hội thoại/div_Vui lòng không để trống'), 'Vui lòng không để trống')

WebUI.scrollToElement(findTestObject('Quản lý hội thoại/Verify_Trạng thái'), 3)

'Press Ctrl+A to select all text in txt_Comment'
WebUI.sendKeys(findTestObject('Quản lý hội thoại/input_Nhập số diện thoại'), Keys.chord(Keys.CONTROL, 'a'))

WebUI.sendKeys(findTestObject('Quản lý hội thoại/input_Nhập số diện thoại'), Keys.chord(Keys.DELETE))

WebUI.setText(findTestObject('Quản lý hội thoại/input_Nhập số diện thoại'), '0983659877')

WebUI.click(findTestObject('Quản lý hội thoại/div_Chọn nguồn'))

WebUI.click(findTestObject('Quản lý hội thoại/li_Form đăng ký'))

WebUI.click(findTestObject('Quản lý hội thoại/div_Chọn người sở hữu'), FailureHandling.STOP_ON_FAILURE)

WebUI.click(findTestObject('Quản lý hội thoại/li_Chọn người sở hữu'))

WebUI.scrollToElement(findTestObject('Quản lý hội thoại/li_Chọn người sở hữu'), 3)

WebUI.click(findTestObject('Quản lý hội thoại/div_Chọn trạng thái'))

WebUI.click(findTestObject('Quản lý hội thoại/li_Bắt đầu'))

WebUI.click(findTestObject('Quản lý hội thoại/div_Chọn nhu cầu'))

WebUI.click(findTestObject('Quản lý hội thoại/li_Chọn nhu cầu'))

WebUI.click(findTestObject('Quản lý hội thoại/button_Lưu lead'))

WebUI.verifyElementText(findTestObject('Quản lý hội thoại/div_Verify tạo lead thành công'), 'Tạo Lead thành công')

