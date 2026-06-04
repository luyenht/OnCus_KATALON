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

WebUI.click(findTestObject('Ticket/li_Chọn ticket'))

WebUI.click(findTestObject('Ticket/h4_Service task'))

WebUI.click(findTestObject('Ticket/button_Mới'))

WebUI.click(findTestObject('Ticket/li_Chọn service task'))

WebUI.click(findTestObject('Ticket/button_Tạo mới'))

WebUI.verifyElementText(findTestObject('Ticket/div_Verify để trống sđt'), 'Vui lòng không để trống')

WebUI.verifyElementText(findTestObject('Ticket/div_Verify để trống địa chỉ công trình'), 'Vui lòng không để trống')

WebUI.verifyElementText(findTestObject('Ticket/div_Verify để trống mô tả'), 'Vui lòng không để trống')

WebUI.click(findTestObject('Ticket/div_Thêm mới khách hàng'), FailureHandling.STOP_ON_FAILURE)

WebUI.click(findTestObject('Ticket/button_Tạo mới'))

WebUI.verifyElementText(findTestObject('Ticket/div_verify trống tên khách hàng'), 'Vui lòng điền tên')

WebUI.setText(findTestObject('Ticket/input_Nhập tên khách hàng'), 'Vanh')

WebUI.setText(findTestObject('Ticket/input_Nhập SĐT'), '0978456123')

WebUI.setText(findTestObject('Ticket/input_Nhập trường địa chỉ công trình'), 'Hà Nội')

WebUI.click(findTestObject('Ticket/li_Chọn địa chỉ công trình'))

WebUI.setText(findTestObject('Ticket/div_Mô tả'), 'Nhập mô tả')

WebUI.click(findTestObject('Ticket/button_Tạo mới'))

