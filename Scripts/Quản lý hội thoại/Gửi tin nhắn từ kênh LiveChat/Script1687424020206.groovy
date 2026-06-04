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

WebUI.navigateToUrl('https://monngon.onshop.asia/')

WebUI.click(findTestObject('Quản lý hội thoại/div_Oncus'))

WebUI.click(findTestObject('Quản lý hội thoại/span_Hội thoại mới'))

WebUI.setText(findTestObject('Quản lý hội thoại/textarea_Tin nhắn'), 'Tôi cần hỗ trợ')

WebUI.sendKeys(findTestObject('Quản lý hội thoại/textarea_Tin nhắn'), Keys.chord(Keys.ENTER))

WebUI.callTestCase(findTestCase('Login oncus/Login'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.click(findTestObject('Quản lý hội thoại/div_Tất cả hội thoại'))

WebUI.verifyElementText(findTestObject('Quản lý hội thoại/span_hội thoại mới 1'), '5996 từ Hanoi')

WebUI.click(findTestObject('Quản lý hội thoại/span_hội thoại mới 1'))

WebUI.setText(findTestObject('Quản lý hội thoại/textarea_Nhập tin nhắn tl'), 'Tôi có thể giúp gì cho bạn')

WebUI.click(findTestObject('Quản lý hội thoại/div_Oncus'))

WebUI.verifyElementText(findTestObject('Quản lý hội thoại/h4_Xem tin nhắn'), 'App của Hằng')

WebUI.click(findTestObject('Quản lý hội thoại/h4_Xem tin nhắn'))

WebUI.setText(findTestObject('Quản lý hội thoại/textarea_Tin nhắn'), 'Tôi cần hỗ trợ về oncus')

WebUI.sendKeys(findTestObject('Quản lý hội thoại/textarea_Tin nhắn'), Keys.chord(Keys.ENTER))

