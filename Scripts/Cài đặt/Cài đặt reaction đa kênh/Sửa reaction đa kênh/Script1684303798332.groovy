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

WebUI.click(findTestObject('Cài đặt/Cài đặt reaction đa kênh/div_Cài đặt reaction đa kênh'))

WebUI.verifyElementText(findTestObject('Cài đặt/Cài đặt reaction đa kênh/span_verify nguyên tắc'), 'Nguyên tắc đa kênh 1')

WebUI.click(findTestObject('Cài đặt/Cài đặt reaction đa kênh/button_Cài đặt'))

WebUI.click(findTestObject('Cài đặt/Cài đặt reaction đa kênh/li_Chỉnh sửa'))

'Press Ctrl+A to select all text in txt_Comment'
WebUI.sendKeys(findTestObject('Cài đặt/Cài đặt reaction đa kênh/input_Đặt tên cho nguyên tắc'), Keys.chord(Keys.CONTROL, 
        'a'))

WebUI.sendKeys(findTestObject('Cài đặt/Cài đặt reaction đa kênh/input_Đặt tên cho nguyên tắc'), Keys.chord(Keys.DELETE))

WebUI.setText(findTestObject('Cài đặt/Cài đặt reaction đa kênh/input_Đặt tên cho nguyên tắc'), 'Nguyên tắc đa kênh')

WebUI.click(findTestObject('Cài đặt/Cài đặt reaction đa kênh/button_Kích hoạt'))

