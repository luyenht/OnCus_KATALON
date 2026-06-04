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

WebUI.click(findTestObject('Quản lý khách hàng/Xuất dữ liệu/a_Khách hàng'))

WebUI.click(findTestObject('Quản lý khách hàng/Thêm tag khách hàng/button_Thêm tag'))

WebUI.click(findTestObject('Quản lý khách hàng/div_VIP'))

WebUI.click(findTestObject('Quản lý khách hàng/button_Lưu tag 1 Khách hàng'))

WebUI.click(findTestObject('Quản lý khách hàng/span_Chọn Khách hàng'))

WebUI.delay(3)

WebUI.scrollToElement(findTestObject('Quản lý khách hàng/h3_Tag'), 3)

WebUI.delay(3)

WebUI.verifyElementText(findTestObject('Quản lý khách hàng/h3_Tag'), 'Tag')

WebUI.delay(3)

WebUI.verifyElementText(findTestObject('Quản lý khách hàng/Thêm tag khách hàng/Verify tag vừa thêm'), 'VIP')

