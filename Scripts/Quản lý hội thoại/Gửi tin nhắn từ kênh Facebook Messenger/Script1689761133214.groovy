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

WebUI.click(findTestObject('Object Repository/Page_Danh sch tin nhn - OnCustomer.asia/a_Kt ni a knh'))

WebUI.click(findTestObject('Object Repository/Page_Kt ni a knh - OnCustomer/div_Messenger'))

WebUI.click(findTestObject('Object Repository/Page_Kt ni a knh Facebook - OnCustomer/button_Thm page'))

WebUI.switchToWindowTitle('Facebook')

WebUI.setText(findTestObject('Object Repository/Page_Facebook/input_Email address or phone number_email'), 'anhmtv1@novaon.asia')

WebUI.setEncryptedText(findTestObject('Object Repository/Page_Facebook/input_Password_pass'), 'l/jtsOrWiV8Oj2h66bN5sw==')

WebUI.click(findTestObject('Object Repository/Page_Facebook/label_Password_loginbutton'))

WebUI.click(findTestObject('Object Repository/Page_ng nhp bng Facebook/span_Tip tc di tn Trang Anh'))

WebUI.switchToWindowTitle('Kết nối đa kênh Facebook - OnCustomer')

WebUI.click(findTestObject('Object Repository/Page_Kt ni a knh Facebook - OnCustomer/p_Novaon Tech'))

WebUI.switchToWindowTitle('Facebook')

WebUI.click(findTestObject('Quản lý hội thoại/div_Nhắn tin'))

WebUI.setText(findTestObject('Quản lý hội thoại/p_Nhắn tin'), 'Hello')

WebUI.sendKeys(findTestObject('Quản lý hội thoại/p_Nhắn tin'), Keys.chord(Keys.ENTER))

WebUI.callTestCase(findTestCase('Login oncus/Login'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.click(findTestObject('Quản lý hội thoại/span_tất cả'))

WebUI.verifyElementText(findTestObject('Quản lý hội thoại/span_Verify hội thoại'), 'Trang Anh')

WebUI.click(findTestObject('Quản lý hội thoại/span_Verify hội thoại'))

WebUI.setText(findTestObject('Quản lý hội thoại/textarea'), 'Xin chào')

WebUI.sendKeys(findTestObject('Quản lý hội thoại/textarea'), Keys.chord(Keys.ENTER))

WebUI.click(findTestObject('Object Repository/Page_Danh sch tin nhn - OnCustomer.asia/a_Kt ni a knh'))

WebUI.click(findTestObject('Object Repository/Page_Kt ni a knh - OnCustomer/div_Messenger'))

WebUI.switchToWindowTitle('Kết nối đa kênh Facebook - OnCustomer')

WebUI.callTestCase(findTestCase('Login oncus/Login facebook'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.click(findTestObject('Quản lý hội thoại/span_Novaon Tech'))

WebUI.click(findTestObject('Quản lý hội thoại/div_Nhắn tin'))

WebUI.verifyElementText(findTestObject('Quản lý hội thoại/div_verify trả lời tin nhắn'), 'Xin chào')

WebUI.setText(findTestObject('Quản lý hội thoại/p_Nhắn tin'), 'Tôi cần hỗ trợ')

WebUI.sendKeys(findTestObject('Quản lý hội thoại/p_Nhắn tin'), Keys.chord(Keys.ENTER))

WebUI.callTestCase(findTestCase('Login oncus/Login'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.click(findTestObject('Quản lý hội thoại/span_tất cả'))

WebUI.verifyElementText(findTestObject('Quản lý hội thoại/span_Verify hội thoại'), 'Trang Anh')

WebUI.click(findTestObject('Quản lý hội thoại/span_Verify hội thoại'))

