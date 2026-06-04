import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import org.openqa.selenium.Keys as Keys
import org.openqa.selenium.WebDriver as WebDriver
import org.openqa.selenium.WebElement as WebElement
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.webui.common.WebUiCommonHelper as WebUiCommonHelper
import com.kms.katalon.core.webui.driver.DriverFactory as DriverFactory
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import com.kms.katalon.core.testcase.TestCase as TestCase
import com.kms.katalon.core.testdata.TestData as TestData
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint
import internal.GlobalVariable as GlobalVariable

WebUI.callTestCase(findTestCase('Login oncus/Login'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.click(findTestObject('Cài đặt/Thành viên/a_Cài đặt'))

WebUI.click(findTestObject('Cài đặt/SLA/Div_SLA'))

WebUI.click(findTestObject('Cài đặt/SLA/button_Cài đặt'))

WebUI.click(findTestObject('Cài đặt/SLA/li_Chỉnh sửa'))

WebUI.delay(5)

'Press Ctrl+A to select all text in txt_Comment'
WebUI.sendKeys(findTestObject('Cài đặt/SLA/input_Nhập tên'), Keys.chord(Keys.CONTROL, 'a'))

WebUI.sendKeys(findTestObject('Cài đặt/SLA/input_Nhập tên'), Keys.chord(Keys.DELETE))

WebUI.setText(findTestObject('Cài đặt/SLA/input_Nhập tên'), 'Lead hội thoại')

WebUI.click(findTestObject('Cài đặt/SLA/div_Nguồn'))

WebUI.click(findTestObject('Cài đặt/SLA/li_Nhóm'))

WebUI.click(findTestObject('Cài đặt/SLA/div_Vui lòng chọn'))

WebUI.click(findTestObject('Cài đặt/SLA/li_Nhóm A'))

WebDriver driver = DriverFactory.getWebDriver()

WebElement element = WebUiCommonHelper.findWebElement(findTestObject('Object Repository/Cài đặt/SLA/button_Lưu lại'), 5)

System.out.println(element)

WebUI.executeJavaScript('arguments[0].click();', [element])

WebUI.delay(2)

