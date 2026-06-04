import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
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

WebUI.click(findTestObject('Cài đặt/Giờ làm việc/div_Giờ làm việc'))

WebUI.click(findTestObject('Cài đặt/Giờ làm việc/div_Thêm giờ làm việc'))

WebUI.setText(findTestObject('Cài đặt/Giờ làm việc/id_Tên giờ làm việc'), 'Giờ làm việc')

WebUI.click(findTestObject('Cài đặt/Giờ làm việc/span_Hội thoại'))

WebUI.scrollToElement(findTestObject('Cài đặt/Giờ làm việc/span_Ticket'), 5)

WebUI.click(findTestObject('Cài đặt/Giờ làm việc/span_Ticket'))

WebDriver driver = DriverFactory.getWebDriver()

WebElement element = WebUiCommonHelper.findWebElement(findTestObject('Cài đặt/Giờ làm việc/button_Xác nhận'), 5)

System.out.println(element)

WebUI.executeJavaScript('arguments[0].click();', [element])

WebUI.delay(2)

WebUI.verifyElementText(findTestObject('Cài đặt/Giờ làm việc/div_Lưu thành công'), 'Lưu thành công')

WebUI.verifyElementText(findTestObject('Cài đặt/Giờ làm việc/a_Verify tên giờ làm'), 'Giờ làm việc')

