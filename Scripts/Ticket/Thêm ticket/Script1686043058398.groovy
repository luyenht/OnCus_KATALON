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

WebUI.click(findTestObject('Ticket/button_Mới'))

WebUI.click(findTestObject('Ticket/li_Ticket'))

WebUI.click(findTestObject('Ticket/div_Thêm mới'))

WebUI.click(findTestObject('Ticket/button_Tạo mới'))

WebUI.verifyElementText(findTestObject('Ticket/div_Verify tên khách hàng'), 'Vui lòng điền tên')

WebUI.verifyElementText(findTestObject('Ticket/div_Verify điện thoại'), 'Vui lòng không để trống')

WebUI.setText(findTestObject('Ticket/input_Tên khách hàng'), 'Nguyễn Văn A')

WebUI.setText(findTestObject('Ticket/input_Nhập điện thoại'), '09')

WebUI.verifyElementText(findTestObject('Ticket/div_Verify SĐT sai định dạng'), 'Số điện thoại không đúng định dạng')

'Press Ctrl+A to select all text in txt_Comment'
WebUI.sendKeys(findTestObject('Ticket/input_Nhập điện thoại'), Keys.chord(Keys.CONTROL, 'a'))

WebUI.sendKeys(findTestObject('Ticket/input_Nhập điện thoại'), Keys.chord(Keys.DELETE))

WebUI.setText(findTestObject('Ticket/input_Nhập điện thoại'), '0987564123')

WebUI.click(findTestObject('Ticket/button_Tạo mới'))

WebUI.verifyElementText(findTestObject('Ticket/div_Verify lưu thành công'), 'Lưu thành công')

WebUI.click(findTestObject('Ticket/li_Chọn ticket'))

WebUI.click(findTestObject('Ticket/div_Chọn tickets'))

WebUI.setText(findTestObject('Ticket/input_Tìm kiếm'), 'A Nguyễn Văn')

WebUI.delay(3)

WebUI.verifyElementText(findTestObject('Ticket/div_Verify tên khách hàng ticket'), 'A Nguyễn Văn')

WebUI.click(findTestObject('Ticket/div_Verify tên khách hàng ticket'))

