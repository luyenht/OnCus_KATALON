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

WebUI.click(findTestObject('Cài đặt/Trường tùy chỉnh/div_Trường tùy chỉnh'))

WebUI.click(findTestObject('Cài đặt/Trường tùy chỉnh/button_Thêm trường'))

WebUI.click(findTestObject('Cài đặt/Trường tùy chỉnh/button_Tạo mới'))

WebUI.verifyElementText(findTestObject('Cài đặt/Trường tùy chỉnh/div_Verify nhập tên trường'), 'Vui lòng nhập tên trường')

WebUI.verifyElementText(findTestObject('Cài đặt/Trường tùy chỉnh/div_Vui lòng chọn loại dữ liệu'), 'Vui lòng chọn loại dữ liệu')

WebUI.setText(findTestObject('Cài đặt/Trường tùy chỉnh/input_Tên trường'), 'Tổng doanh thu')

WebUI.setText(findTestObject('Cài đặt/Trường tùy chỉnh/input_mã trường'), 'TDT_7')

WebUI.click(findTestObject('Cài đặt/Trường tùy chỉnh/div_loại dữ liệu'))

WebUI.click(findTestObject('Cài đặt/Trường tùy chỉnh/li_Văn bản'))

WebUI.click(findTestObject('Cài đặt/Trường tùy chỉnh/button_Tạo mới'))

WebUI.setText(findTestObject('Cài đặt/Trường tùy chỉnh/input_Tìm kiếm'), 'Tổng doanh thu')

