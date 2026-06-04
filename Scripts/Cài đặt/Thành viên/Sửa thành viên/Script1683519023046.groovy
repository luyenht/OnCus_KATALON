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

WebUI.click(findTestObject('Cài đặt/Thành viên/img_Chọn thành viên'))

WebUI.scrollToElement(findTestObject('Cài đặt/Thành viên/li_Thành viên được mời'), 10)

WebUI.click(findTestObject('Cài đặt/Thành viên/li_Thành viên được mời'))

WebUI.verifyElementText(findTestObject('Cài đặt/Thành viên/div_Verify title thành viên được mời'), 'Thành viên được mời')

WebUI.verifyElementText(findTestObject('Cài đặt/Thành viên/div_Verify thành viên vừa thêm'), 'Nguyễn Gia Hân')

WebUI.click(findTestObject('Cài đặt/Thành viên/button_Cài đặt'))

WebUI.click(findTestObject('Cài đặt/Thành viên/span_Chỉnh sửa'))

WebUI.verifyElementText(findTestObject('Cài đặt/Thành viên/input_Verify vai trò'), 'Agent')

'Press Ctrl+A to select all text in txt_Comment'
WebUI.sendKeys(findTestObject('Cài đặt/Thành viên/input_Điền tên'), Keys.chord(Keys.CONTROL, 'a'))

WebUI.sendKeys(findTestObject('Cài đặt/Thành viên/input_Điền tên'), Keys.chord(Keys.DELETE))

WebUI.setText(findTestObject('Cài đặt/Thành viên/input_Điền tên'), 'Giang')

'Press Ctrl+A to select all text in txt_Comment'
WebUI.sendKeys(findTestObject('Cài đặt/Thành viên/input_Điền họ và tên đệm'), Keys.chord(Keys.CONTROL, 'a'))

WebUI.sendKeys(findTestObject('Cài đặt/Thành viên/input_Điền họ và tên đệm'), Keys.chord(Keys.DELETE))

WebUI.setText(findTestObject('Cài đặt/Thành viên/input_Điền họ và tên đệm'), 'Nguyễn Hữu')

WebUI.click(findTestObject('Cài đặt/Thành viên/button_Lưu lại'))

WebUI.verifyElementText(findTestObject('Cài đặt/Thành viên/div_Verify sửa thành viên'), 'Nguyễn Hữu Giang')

//div[@class='ant-comment-content-detail']/textarea[text()='Thêm ghi chú liên hệ_Tester01']

Xóa ghi chú thành công

(//*[name()='svg'][@class='svg-inline--fa fa-clipboard-check fa-w-12 '])[3]

svg-inline--fa fa-trash fa-w-14 delete font-12

//span[@class='ant-select-selection-placeholder'][normalize-space()='Nhập để tìm kiếm']