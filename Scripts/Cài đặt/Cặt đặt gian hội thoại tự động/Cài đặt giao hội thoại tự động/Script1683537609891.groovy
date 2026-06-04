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

WebUI.click(findTestObject('Cài đặt/Cài đặt giao hội thoại tự động/img_Hội thoại tự động'))

WebUI.click(findTestObject('Cài đặt/Cài đặt giao hội thoại tự động/button_Thêm nguyên tắc'))

WebUI.click(findTestObject('Cài đặt/Cài đặt giao hội thoại tự động/Button_Lưu và áp dụng'))

WebUI.verifyElementText(findTestObject('Cài đặt/Cài đặt giao hội thoại tự động/div_Verify điền tên'), 'Vui lòng điền tên nguyên tắc')

WebUI.verifyElementText(findTestObject('Cài đặt/Cài đặt giao hội thoại tự động/div_Vui lòng chọn đối tượng được giao'), 
    'Vui lòng chọn đối tượng được giao')

WebUI.setText(findTestObject('Cài đặt/Cài đặt giao hội thoại tự động/input_Tên nguyên tắc'), 'Nguyên tắc 1')

WebUI.mouseOver(findTestObject('Cài đặt/Cài đặt giao hội thoại tự động/button_Thêm điều kiện'))

WebUI.click(findTestObject('Cài đặt/Cài đặt giao hội thoại tự động/li_Nội dung tin nhắn'))

WebUI.click(findTestObject('Cài đặt/Cài đặt giao hội thoại tự động/span_bất kì giá trị nào'))

WebUI.click(findTestObject('Cài đặt/Cài đặt giao hội thoại tự động/span_Áp dụng'))

WebUI.mouseOver(findTestObject('Cài đặt/Cài đặt giao hội thoại tự động/button_Thêm điều kiện'))

WebUI.click(findTestObject('Cài đặt/Cài đặt giao hội thoại tự động/span_Gửi từ FB'))

WebUI.click(findTestObject('Cài đặt/Cài đặt giao hội thoại tự động/span_giao cho nhân viên'))

WebUI.click(findTestObject('Cài đặt/Cài đặt giao hội thoại tự động/div_Chọn nhân viên'))

WebUI.click(findTestObject('Cài đặt/Cài đặt giao hội thoại tự động/li_giao cho owner'))

WebUI.click(findTestObject('Cài đặt/Cài đặt giao hội thoại tự động/button_Lưu và đóng'))

WebUI.verifyElementText(findTestObject('Cài đặt/Cài đặt giao hội thoại tự động/span_Verify nguyên tắc vừa thêm'), 'Nguyên tắc 1')

WebUI.click(findTestObject('Cài đặt/Cài đặt giao hội thoại tự động/button_Thêm nguyên tắc'))

WebUI.setText(findTestObject('Cài đặt/Cài đặt giao hội thoại tự động/input_Tên nguyên tắc'), 'Nguyên tắc 2')

WebUI.mouseOver(findTestObject('Cài đặt/Cài đặt giao hội thoại tự động/button_Thêm điều kiện'))

WebUI.click(findTestObject('Cài đặt/Cài đặt giao hội thoại tự động/li_Nội dung tin nhắn'))

WebUI.click(findTestObject('Cài đặt/Cài đặt giao hội thoại tự động/span_bất kì giá trị nào'))

WebUI.click(findTestObject('Cài đặt/Cài đặt giao hội thoại tự động/span_Áp dụng'))

WebUI.mouseOver(findTestObject('Cài đặt/Cài đặt giao hội thoại tự động/button_Thêm điều kiện'))

WebUI.click(findTestObject('Cài đặt/Cài đặt giao hội thoại tự động/span_Gửi từ FB'))

WebUI.click(findTestObject('Cài đặt/Cài đặt giao hội thoại tự động/span_giao cho nhân viên'))

WebUI.click(findTestObject('Cài đặt/Cài đặt giao hội thoại tự động/div_Chọn nhân viên'))

WebUI.click(findTestObject('Cài đặt/Cài đặt giao hội thoại tự động/li_giao cho owner'))

WebUI.click(findTestObject('Cài đặt/Cài đặt giao hội thoại tự động/Button_Lưu và áp dụng'))

