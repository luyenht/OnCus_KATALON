import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import org.openqa.selenium.Keys
import org.openqa.selenium.WebDriver
import org.openqa.selenium.WebElement

import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.webui.common.WebUiCommonHelper
import com.kms.katalon.core.webui.driver.DriverFactory
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

WebElement

WebUI.callTestCase(findTestCase('Login oncus/Login'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.click(findTestObject('Cài đặt/Thành viên/a_Cài đặt'))

WebUI.click(findTestObject('Cài đặt/Giờ làm việc/div_Giờ làm việc'))

WebUI.click(findTestObject('Cài đặt/Giờ làm việc/button_Cài đặt'))

WebUI.click(findTestObject('Cài đặt/Giờ làm việc/li_Chỉnh sửa'))

'Press Ctrl+A to select all text in txt_Comment'
WebUI.sendKeys(findTestObject('Cài đặt/Giờ làm việc/id_Tên giờ làm việc'), Keys.chord(Keys.CONTROL, 'a'))

WebUI.sendKeys(findTestObject('Cài đặt/Giờ làm việc/id_Tên giờ làm việc'), Keys.chord(Keys.DELETE))

WebUI.setText(findTestObject('Cài đặt/Giờ làm việc/id_Tên giờ làm việc'), 'Làm thêm')

WebUI.click(findTestObject('Cài đặt/Giờ làm việc/div_nghỉ lễ'))

WebUI.click(findTestObject('Cài đặt/Giờ làm việc/button_Thêm ngày nghỉ'))

WebUI.click(findTestObject('Cài đặt/Giờ làm việc/input_Chọn ngày'), FailureHandling.STOP_ON_FAILURE)

WebUI.click(findTestObject('Cài đặt/Giờ làm việc/Chọn ngày nghỉ'))

WebUI.setText(findTestObject('Cài đặt/Giờ làm việc/input_Nhập tên ngày nghỉ'), 'Giải phóng')

WebUI.click(findTestObject('Cài đặt/Giờ làm việc/button_Thêm'))

WebDriver driver = DriverFactory.getWebDriver()

WebElement element = WebUiCommonHelper.findWebElement(findTestObject('Cài đặt/Giờ làm việc/button_Xác nhận'), 5)

System.out.println(element)

WebUI.executeJavaScript('arguments[0].click();', [element])

WebUI.delay(2)

WebUI.verifyElementText(findTestObject('Cài đặt/Giờ làm việc/div_Lưu thành công'), 'Lưu thành công')

