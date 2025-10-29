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

ArrayList<String> subjectDatas = subjects;

ArrayList<String> hobbieDatas = hobbies;

String firstName = firstName, 
lastName = lastName, 
email = email, 
gender = gender, 
dateOfBirth = dateOfBirth, 
mobileNumber = mobileNumber, 
picture = picture,
currentAddress = currentAddress,
state = state,
city = city;

String absPath = CustomKeywords.'custom.General.getAbsPath'("Assets/" +picture);

try {
	 WebUI.navigateToUrl(GlobalVariable.BASE_URL)
} catch(BrowserNotOpenedException){
	
	 WebUI.openBrowser(GlobalVariable.BASE_URL)
}

WebUI.maximizeWindow()

WebUI.waitForPageLoad(0)

WebUI.verifyElementPresent(findTestObject('Form/Form-Title'), 0)

WebUI.takeScreenshot()

WebUI.scrollToElement(findTestObject('Form/Input-FirstName'), 0)

if (firstName != "") {
	WebUI.click(findTestObject('Form/Input-FirstName'))
	
	WebUI.sendKeys(findTestObject('Form/Input-FirstName'), firstName)
}

WebUI.scrollToElement(findTestObject('Form/Input-LastName'), 0)

if (lastName != "") {
	WebUI.click(findTestObject('Form/Input-LastName'))
	
	WebUI.sendKeys(findTestObject('Form/Input-LastName'), lastName)
}



WebUI.scrollToElement(findTestObject('Form/Input-Email'), 0)

if (email != "") {
	WebUI.click(findTestObject('Form/Input-Email'))

	WebUI.sendKeys(findTestObject('Form/Input-Email'), email)
}


if (gender != "") {
	WebUI.click(findTestObject('Form/Choose-Gender', [('value') : gender ]))
}


WebUI.scrollToElement(findTestObject('Form/Input-MobileNumber'), 0)

if (mobileNumber != "") {
	WebUI.sendKeys(findTestObject('Form/Input-MobileNumber'), mobileNumber)
}

WebUI.scrollToElement(findTestObject('Form/Input-DateOfBirth'), 0)

if (dateOfBirth != "") {
	WebUI.sendKeys(findTestObject('Form/Input-DateOfBirth'), Keys.chord(Keys.CONTROL, 'A'))
	
	WebUI.sendKeys(findTestObject('Form/Input-DateOfBirth'), Keys.chord(dateOfBirth, Keys.ENTER))
}

if (subjectDatas.size() > 0) {

	for(int i = 0; i < subjectDatas.size(); i++) {
		WebUI.click(findTestObject('Form/Input-SubjectContainer'))
		
		WebUI.sendKeys(findTestObject('Form/Input-SubjectContainer'), subjectDatas.get(i));
		
		WebUI.waitForPageLoad(0)
		
		WebUI.sendKeys(findTestObject('Form/Input-SubjectContainer'), Keys.chord(Keys.ENTER))
		
	}
}

if (hobbieDatas.size() > 0) {

	for (int i = 0; i < hobbieDatas.size(); i++) {
		WebUI.scrollToElement(findTestObject('Form/Choose-Hobbies', ['value' : hobbieDatas.get(i)]), 0)
		
		WebUI.click(findTestObject('Form/Choose-Hobbies', ['value' : hobbieDatas.get(i)]))
	}
}

WebUI.scrollToElement(findTestObject('Form/Upload-Picture'), 0)

if (picture != "") {
	WebUI.uploadFile(findTestObject('Form/Upload-Picture'), absPath)
}

WebUI.scrollToElement(findTestObject('Form/Input-CurrentAddress'), 0)

if (currentAddress != "") {
	WebUI.sendKeys(findTestObject('Form/Input-CurrentAddress'), currentAddress)
}

WebUI.scrollToElement(findTestObject('Form/Select-State'), 0)

if (state != "") {
	WebUI.click(findTestObject('Form/Select-State'))
	
	WebUI.waitForPageLoad(2)
	
	WebUI.waitForElementPresent(findTestObject('Form/Select-State-Input', ['value' : state]), 0)
	
	WebUI.click(findTestObject('Form/Select-State-Input', ['value' : state]))
	
	WebUI.waitForPageLoad(0)
}

if (city != "") {
	WebUI.click(findTestObject('Form/Select-City'))
	
	WebUI.waitForPageLoad(2)
	
	WebUI.waitForElementPresent(findTestObject('Form/Select-City-Input', ['value' : city]), 0)
	
	WebUI.click(findTestObject('Form/Select-City-Input', ['value' : city]))
}

WebUI.click(findTestObject('Form/Button-Submit'))

WebUI.scrollToElement(findTestObject('Form/Form-Title'), 0)

WebUI.takeScreenshot()

// Verify Validation
String inputMobileNumberBorderColor = WebUI.getCSSValue(findTestObject('Form/Input-MobileNumber'), 'border-color');

WebUI.verifyMatch(inputMobileNumberBorderColor,'rgb(220, 53, 69)' , false)

// Assertion Value
String valueFirstName = WebUI.getAttribute(findTestObject('Form/Input-FirstName'), "value");
String valueLastName = WebUI.getAttribute(findTestObject('Form/Input-LastName'), "value");
String valueEmail = WebUI.getAttribute(findTestObject('Form/Input-Email'), "value");
String valueMobileNumber = WebUI.getAttribute(findTestObject('Form/Input-MobileNumber'), "value");
String valueDateOfBirth = WebUI.getAttribute(findTestObject('Form/Input-DateOfBirth'), "value");
String valueCurrentAddress = WebUI.getAttribute(findTestObject('Form/Input-CurrentAddress'), "value");
String valueState = WebUI.getText(findTestObject('Form/Select-State-Value'));
String valueCity = WebUI.getText(findTestObject('Form/Select-City-Value'));
String valuePicture = WebUI.getAttribute(findTestObject('Form/Upload-Picture'), "value");

// Text Field and Text Area
assert firstName == valueFirstName;
assert lastName == valueLastName;
assert email == valueEmail;
assert mobileNumber == valueMobileNumber;
assert dateOfBirth == valueDateOfBirth;
assert currentAddress == valueCurrentAddress;
assert state == valueState;
assert city == valueCity;

// Picture
assert valuePicture.contains(picture);

// Gender Radio
String radioGenderColor = WebUI.getCSSValue(findTestObject('Form/Choose-Gender', [('value') : gender ]), 'color');

WebUI.verifyMatch(radioGenderColor,'rgba(33, 37, 41, 1)' , false)

// Hobbies Checkbox
String hobbiesColor = "";

for (int i = 0; i < hobbieDatas.size(); i++) {
	
	hobbiesColor = WebUI.getCSSValue(findTestObject('Form/Choose-Hobbies', ['value' : hobbieDatas.get(i)]), 'color');
	
	WebUI.verifyMatch(radioGenderColor,'rgba(33, 37, 41, 1)' , false)
}

// Subject
for(int i = 0; i < subjectDatas.size(); i++) {
	
	WebUI.verifyElementPresent(findTestObject('Form/Input-SubjectContainer', ['value' : subjectDatas.get(i)]), 0, FailureHandling.STOP_ON_FAILURE)
	
}

