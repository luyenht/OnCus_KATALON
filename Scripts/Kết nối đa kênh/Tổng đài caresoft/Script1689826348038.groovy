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

WebUI.click(findTestObject('Quản lý hội thoại/div_Tổng đài caresoft'))

WebUI.click(findTestObject('Quản lý hội thoại/button_Chỉnh sửa kết nối'))

'Press Ctrl+A to select all text in txt_Comment'
WebUI.sendKeys(findTestObject('Quản lý hội thoại/input_domain'), Keys.chord(Keys.CONTROL, 'a'))

WebUI.sendKeys(findTestObject('Quản lý hội thoại/input_domain'), Keys.chord(Keys.DELETE))

WebUI.setText(findTestObject('Quản lý hội thoại/input_domain'), 'salefunnel')

'Press Ctrl+A to select all text in txt_Comment'
WebUI.sendKeys(findTestObject('Quản lý hội thoại/input_Api token'), Keys.chord(Keys.CONTROL, 'a'))

WebUI.sendKeys(findTestObject('Quản lý hội thoại/input_Api token'), Keys.chord(Keys.DELETE))

WebUI.setText(findTestObject('Quản lý hội thoại/input_Api token'), 'C5Gc-_JbLNhesW4')

'Press Ctrl+A to select all text in txt_Comment'
WebUI.sendKeys(findTestObject('Quản lý hội thoại/input_Voice token'), Keys.chord(Keys.CONTROL, 'a'))

WebUI.sendKeys(findTestObject('Quản lý hội thoại/input_Voice token'), Keys.chord(Keys.DELETE))

WebUI.setText(findTestObject('Quản lý hội thoại/input_Voice token'), 'ZJtFcYR-e5cu6tA')

WebUI.click(findTestObject('Quản lý hội thoại/button_Cập nhật'))

WebUI.click(findTestObject('Quản lý hội thoại/button_Thêm mapping'))

WebUI.click(findTestObject('Quản lý hội thoại/div_Chọn caresoft'))

WebUI.click(findTestObject('Quản lý hội thoại/li_Sale admin'))

WebUI.click(findTestObject('Quản lý hội thoại/input_Để trống'))

WebUI.click(findTestObject('Quản lý hội thoại/li_Nguyễn hằng'))

