import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import org.openqa.selenium.WebDriver as WebDriver
import org.openqa.selenium.WebElement as WebElement
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.webui.common.WebUiCommonHelper as WebUiCommonHelper
import com.kms.katalon.core.webui.driver.DriverFactory as DriverFactory
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

WebUI.callTestCase(findTestCase('Login oncus/Login'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.click(findTestObject('Cài đặt/Thành viên/a_Cài đặt'))

WebUI.click(findTestObject('Cài đặt/SLA/Div_SLA'))

WebUI.click(findTestObject('Cài đặt/SLA/button_THêm SLA'))

WebUI.setText(findTestObject('Cài đặt/SLA/input_Nhập tên'), 'Lead service')

WebUI.click(findTestObject('Cài đặt/SLA/div_hội thoại'))

WebUI.click(findTestObject('Cài đặt/SLA/li_Chọn Service'))

WebDriver driver = DriverFactory.getWebDriver()

WebElement element = WebUiCommonHelper.findWebElement(findTestObject('Object Repository/Cài đặt/SLA/button_Lưu lại'), 5)

System.out.println(element)

WebUI.executeJavaScript('arguments[0].click();', [element])

WebUI.delay(2)

