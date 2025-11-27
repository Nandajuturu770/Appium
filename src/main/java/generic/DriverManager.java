package generic;

import java.net.MalformedURLException;
import java.net.URL;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.ios.options.XCUITestOptions;

public class DriverManager {

	private static String androidAutomationName = "UiAutomator2";
	private static String iosAutomationName = "XCUITest";
	private static URL serverUrl;

	static {
		try {
			serverUrl = new URL("http://127.0.0.1:4723");
		} catch (MalformedURLException e) {
			e.printStackTrace();
		} 
	}

	/**
	 * @description this method is used for create and get Android driver.
	 * @param deviceName     <code>String</code>
	 * @param appPackage     <code>String</code>
	 * @param appActivity    <code>String</code>
	 * @return androidDriver {@link AndroidDriver}
	 * @throws MalformedURLException
	 */
	public static AndroidDriver getAndroidDriver(String deviceName, String appPackage, String appActivity) throws MalformedURLException {
		UiAutomator2Options capabilities = new UiAutomator2Options();
		capabilities.setAutomationName(androidAutomationName);
		capabilities.setAutoGrantPermissions(true);
		capabilities.setDeviceName(deviceName);
		capabilities.setAppPackage(appPackage);
		capabilities.setAppActivity(appActivity);
		return new AndroidDriver(serverUrl, capabilities);	
	}


	/**
	 * @description this method is used for create and get IOS driver.
	 * @param deviceName <code>String</code>
	 * @param bundleId   <code>String</code>
	 * @return iosDriver {@link IOSDriver}
	 */
	public static IOSDriver getIOSDriver(String deviceName, String bundleId) {
		XCUITestOptions options = new XCUITestOptions();
		options.setAutomationName(iosAutomationName);
		options.setDeviceName(deviceName);
		options.setBundleId(bundleId);
		return new IOSDriver(serverUrl, options);
	}
}