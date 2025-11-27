package generic;

import java.io.IOException;
import java.net.MalformedURLException;

import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;

import enums.ConfigPathEnum;
import io.appium.java_client.AppiumDriver;
import utils.PropertiesReader;

public class BaseTest {

	public static AppiumDriver appiumDriver;
	String platformName;
	String environment;
	String appPackage;
	String appActivity;
	String deviceName;
	PropertiesReader propertiesReader;

	/**
	 * @description this methods is used for get configuration values from xml.
	 * @param  platformName <code>String</code>
	 * @param  environment  <code>String</code>
	 * @param  deviceName   <code>String</code>
	 * @throws IOException
	 */
	@Parameters({"platformName","environment", "deviceName"})
	@BeforeTest
	public void getConfig(String platformName, String environment, String deviceName) throws IOException {
		this.platformName = platformName.toLowerCase();
		this.environment = environment.toLowerCase();
		this.deviceName = deviceName;
		propertiesReader = new PropertiesReader(ConfigPathEnum.CONFIG_PATH.configPathReader());
		appPackage = propertiesReader.getValueOfKey(environment+ConfigPathEnum.APP_PACKAGE.configPathReader());
		appActivity = propertiesReader.getValueOfKey(environment+ConfigPathEnum.APP_ACTIVITY.configPathReader());
	}

	/**
	 * @description this method is used for set up the driver from DriverManager class based on platform name.
	 * @return appiumDriver {@link AppiumDriver}
	 * @throws MalformedURLException
	 */
	@BeforeClass
	public AppiumDriver setup() throws MalformedURLException {
		switch (platformName) {
		case "android":
			return DriverManager.getAndroidDriver(deviceName, appPackage, appActivity);
		case "ios":
			return DriverManager.getIOSDriver(deviceName, appPackage);
		default:
			Assert.fail("System is failed to create instance of platform"+platformName);
			return appiumDriver;
		}
	}

	/**
	 * @description this method is used for tear down the driver.
	 */
	@AfterClass
	public void teardown() {
		if(!(appiumDriver==null))
			appiumDriver.quit();
	}
}