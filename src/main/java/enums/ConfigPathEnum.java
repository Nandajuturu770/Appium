package enums;

public enum ConfigPathEnum {

	CONFIG_PATH("./src/main/resources/Config.properties"),
	APP_PACKAGE(".appPackage"), APP_ACTIVITY(".appActive"),
	USER_NAME(".userNumber"),USER_PASSWORD(".userPassword");
	
	String configPathData;
	
	ConfigPathEnum(String configPathData) {
		this.configPathData = configPathData;
	}
	
	public String configPathReader() {
		return configPathData;
	}
}
