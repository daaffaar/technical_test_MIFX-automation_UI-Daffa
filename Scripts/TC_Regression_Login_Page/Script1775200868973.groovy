import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import internal.GlobalVariable


WebUI.openBrowser('')
WebUI.maximizeWindow()
WebUI.navigateToUrl(GlobalVariable.G_URL)

def data = findTestData('Data Files/SauceDemo/Test Data')

for (def i = 1; i <= data.getRowNumbers(); i++) {
    
    def scenarioName = data.getValue('Test Scenario', i)
    def category = data.getValue('Category', i)
    
    WebUI.comment("=== EXECUTING: " + scenarioName + " ===")


    if (category.contains('UI')) {
        WebUI.verifyElementVisible(findTestObject('Object Repository/SauceDemo_Login/txt_Username'))
        WebUI.verifyElementVisible(findTestObject('Object Repository/SauceDemo_Login/txt_Password'))
        WebUI.verifyElementVisible(findTestObject('Object Repository/SauceDemo_Login/btn_Login'))
        WebUI.verifyElementPresent(findTestObject('Object Repository/SauceDemo_Login/txt_header'), 5)
        continue
    }


    if (category == 'Positive') {
        WebUI.setText(findTestObject('Object Repository/SauceDemo_Login/txt_Username'), data.getValue('Username', i))
        WebUI.setText(findTestObject('Object Repository/SauceDemo_Login/txt_Password'), data.getValue('Password', i))
        WebUI.click(findTestObject('Object Repository/SauceDemo_Login/btn_Login'))
        

        WebUI.verifyElementPresent(findTestObject('Object Repository/SauceDemo_Login/txt_header'), 5)
		
		WebUI.delay(1)
        

        WebUI.click(findTestObject('Object Repository/SauceDemo_Login/btn_burgermenu'))
    
        WebUI.click(findTestObject('Object Repository/SauceDemo_Login/btn_logout'))
        continue
    }


    if (category == 'Negative') {
        WebUI.setText(findTestObject('Object Repository/SauceDemo_Login/txt_Username'), data.getValue('Username', i))
        WebUI.setText(findTestObject('Object Repository/SauceDemo_Login/txt_Password'), data.getValue('Password', i))
        WebUI.click(findTestObject('Object Repository/SauceDemo_Login/btn_Login'))
        

        WebUI.verifyElementText(findTestObject('Object Repository/SauceDemo_Login/msg_Error'), data.getValue('Error Message Validation', i))
        
        WebUI.refresh()
        continue
    }

    if (category == 'Edge Case') {
        WebUI.setText(findTestObject('Object Repository/SauceDemo_Login/txt_Username'), data.getValue('Username', i))
        WebUI.setText(findTestObject('Object Repository/SauceDemo_Login/txt_Password'), data.getValue('Password', i))
        WebUI.click(findTestObject('Object Repository/SauceDemo_Login/btn_Login'))
		
		WebUI.delay(1)

        if (scenarioName.toLowerCase().contains('logout')) {
            WebUI.click(findTestObject('Object Repository/SauceDemo_Login/btn_burgermenu'))
            WebUI.delay(1)
            WebUI.click(findTestObject('Object Repository/SauceDemo_Login/btn_logout'))
            
            WebUI.back()
            WebUI.verifyElementText(findTestObject('Object Repository/SauceDemo_Login/msg_Error'), data.getValue('Error Message Validation', i))
        } else {

            WebUI.back()
			WebUI.delay(1)
            WebUI.forward()
            WebUI.verifyElementPresent(findTestObject('Object Repository/SauceDemo_Login/txt_header'), 3)
        }
    }
}

WebUI.closeBrowser()