package generic;

import org.openqa.selenium.WebElement;
import org.testng.asserts.SoftAssert;

import io.qameta.allure.Allure;

public class AndroidHelpers {

	private static SoftAssert softAssert = new SoftAssert()  ;

	/**
	 * @description this method is used to verify element is displayed or not.
	 * @param element <code>WebElement</code>
	 * @return result <code>boolean</code>
	 */
	public static boolean isDisplayed(WebElement element) {
		try{
			element.isDisplayed();
			Allure.step(element +" is displayed.");
			return true;
		}catch (Exception exception) {
			softAssert.fail(element+" element is not found.");
		}
		softAssert.assertAll();
		return false;
	}

	/**
	 * @description this method is used to check the element is presented or not.
	 * @param element <code>WebElement</code>
	 * @return result <code>boolean</code>
	 */
	public static boolean checkElementIsPresented(WebElement element) {
		try{
			element.isDisplayed();
			Allure.step(element +" is displayed.");
			return true;
		}catch (Exception exception) {
			Allure.step(element +" is not displayed.");
			return false;
		}
	}

	/**
	 * @description this method is used to click on element.
	 * @param element <code>WebElement</code>
	 */
	public static void click(WebElement element) {
		try{
			element.click();
			Allure.step(element+" is clicked.");
		}catch (Exception exception) {
			softAssert.fail(element+" element is not found, please check below :: \n"+exception.getMessage());
			softAssert.assertAll();
		}
	}

	/**
	 * @description this method is used to double
	 * @param element <code>WebElement</code>
	 */
	public static void doubleClick(WebElement element) {
		try{
			element.click();
			element.click();
			Allure.step(element+" is double clicked.");
		}catch (Exception exception) {
			softAssert.fail(element+" element is not found, please check below :: \n"+exception.getMessage());
			softAssert.assertAll();
		}
	}

	/**
	 * @description this method is used to enter into element.
	 * @param element <code>Locator</code>
	 * @param input   <code>String</code>
	 */
	public static void enter(WebElement element, String input) {
		try{
			element.sendKeys(input);
			Allure.step(input +" value is enter into "+element+" field.");
		}catch (Exception exception) {
			softAssert.fail(element+" element is not found, please check below :: \n"+exception.getMessage());
			softAssert.assertAll();
		}
	}	
}