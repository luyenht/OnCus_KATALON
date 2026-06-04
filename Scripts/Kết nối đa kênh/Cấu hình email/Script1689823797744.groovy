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

WebUI.click(findTestObject('Quản lý hội thoại/a_Kết nối đa kênh'))

WebUI.click(findTestObject('Quản lý hội thoại/Div_Email'))

WebUI.click(findTestObject('Quản lý hội thoại/button_Sao chép'))

WebUI.openBrowser('')

WebUI.maximizeWindow()

WebUI.navigateToUrl('https://www.google.com/intl/vi/gmail/about/')

WebUI.click(findTestObject('Quản lý hội thoại/a_Đăng nhập'))

WebUI.setText(findTestObject('Quản lý hội thoại/input_Nhập email gmail'), 'thanhhang.ng3008@gmail.com')

WebUI.click(findTestObject('Quản lý hội thoại/span_Tiếp theo'))

WebUI.click(findTestObject('Quản lý hội thoại/a_Try again'))

WebUI.setText(findTestObject('Quản lý hội thoại/input_Nhập email gmail'), 'thanhhang.ng3008@gmail.com')

WebUI.click(findTestObject('Quản lý hội thoại/span_Tiếp theo'))

WebUI.setText(findTestObject('Quản lý hội thoại/input_Nhập mật khẩu gmail'), 'thanhhang3008')

WebUI.click(findTestObject('Quản lý hội thoại/span_Tiếp theo'))

WebUI.click(findTestObject('Quản lý hội thoại/a_Cài đặt'))

WebUI.click(findTestObject('Quản lý hội thoại/button_Xem tất cả chế độ cài đặt'))

WebUI.click(findTestObject('Quản lý hội thoại/a_Chuyển tiếp'))

WebUI.click(findTestObject('Quản lý hội thoại/input_Thêm địa chỉ'))

WebUI.setText(findTestObject('Quản lý hội thoại/input_Thêm địa chỉ chuyển tiếp'), '50d5be@oncustomer-app-4559b8.mail.oncustomer.asia')

WebUI.click(findTestObject('Quản lý hội thoại/button_Tiếp theo'))

WebUI.click(findTestObject('Quản lý hội thoại/input_Tiếp tục'))

WebUI.click(findTestObject('Quản lý hội thoại/button_Ok'))

WebUI.callTestCase(findTestCase('Login oncus/Login'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.click(findTestObject('Quản lý hội thoại/div_Tất cả hội thoại'))

WebUI.verifyElementText(findTestObject('span_Gmail nhóm'), 'Gmail Nhóm')

WebUI.click(findTestObject('span_Gmail nhóm'))

