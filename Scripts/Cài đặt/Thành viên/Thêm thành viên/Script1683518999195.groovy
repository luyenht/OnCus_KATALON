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

WebUI.openBrowser('')

WebUI.maximizeWindow()

WebUI.navigateToUrl('https://livechat.oncustomer.asia/login')

WebUI.verifyElementText(findTestObject('Login/h3_Verify link đăng nhập'), 'Giúp bạn mang đến sự hài lòng')

WebUI.setText(findTestObject('Login/input_Email'), 'thanhhangnguyen3008@gmail.com')

WebUI.setText(findTestObject('Login/input_Password'), 'thanhhang3008')

WebUI.click(findTestObject('Login/button_Login'))

WebUI.verifyElementText(findTestObject('Login/h1_Verify trang hội thoại'), 'Hội thoại')

WebUI.click(findTestObject('Cài đặt/Thành viên/a_Cài đặt'))

WebUI.click(findTestObject('Cài đặt/Thành viên/img_Chọn thành viên'))

WebUI.click(findTestObject('Cài đặt/Thành viên/button_Thêm thành viên'))

WebUI.setText(findTestObject('Cài đặt/Thành viên/input_Điền họ và tên đệm'), '')

WebUI.setText(findTestObject('Cài đặt/Thành viên/input_Email'), 'a')

WebUI.setText(findTestObject('Cài đặt/Thành viên/input_Số điện thoại'), '0986547052')

WebUI.click(findTestObject('Cài đặt/Thành viên/button_Lưu lại'))

WebUI.verifyElementText(findTestObject('Cài đặt/Thành viên/div_Verify điền tên'), 'Vui lòng điền tên')

WebUI.verifyElementText(findTestObject('Cài đặt/Thành viên/div_Verify điền họ và tên đệm'), 'Vui lòng điền họ và tên đệm')

WebUI.setText(findTestObject('Cài đặt/Thành viên/input_Điền tên'), 'Hân')

WebUI.setText(findTestObject('Cài đặt/Thành viên/input_Điền họ và tên đệm'), 'Nguyễn Gia')

WebUI.click(findTestObject('Cài đặt/Thành viên/button_Lưu lại'))

WebUI.setText(findTestObject('Cài đặt/Thành viên/input_Email'), 'a')

WebUI.click(findTestObject('Cài đặt/Thành viên/button_Lưu lại'))

'Press Ctrl+A to select all text in txt_Comment'
WebUI.sendKeys(findTestObject('Cài đặt/Thành viên/input_Email'), Keys.chord(Keys.CONTROL, 'a'))

WebUI.sendKeys(findTestObject('Cài đặt/Thành viên/input_Email'), Keys.chord(Keys.DELETE))

WebUI.setText(findTestObject('Cài đặt/Thành viên/input_Email'), 'anh@gmail.com')

WebUI.click(findTestObject('Cài đặt/Thành viên/button_Lưu lại'))

WebUI.scrollToElement(findTestObject('Cài đặt/Thành viên/li_Thành viên được mời'), 10)

WebUI.click(findTestObject('Cài đặt/Thành viên/li_Thành viên được mời'))

WebUI.verifyElementText(findTestObject('Cài đặt/Thành viên/div_Verify title thành viên được mời'), 'Thành viên được mời')

WebUI.verifyElementText(findTestObject('Cài đặt/Thành viên/div_Verify thành viên vừa thêm'), 'Nguyễn Gia Hân')

WebUI.closeBrowser()

