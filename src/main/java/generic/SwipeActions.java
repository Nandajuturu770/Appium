package generic;

import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;

import enums.Direction;
import io.appium.java_client.android.AndroidDriver;

public class SwipeActions {

	private static AndroidDriver driver = (AndroidDriver) BaseTest.appiumDriver;
	private static JavascriptExecutor jse = (JavascriptExecutor) driver;
	private static int width;
	private static int height;
	
	static{
		width = driver.manage().window().getSize().getWidth();
		height= driver.manage().window().getSize().getHeight();
	}

	/**
	 * @description this method is used for tap on the element.
	 * @param element {@link WebElement}
	 */
	public static void tapOnElement(WebElement element) {
		// Gesture - mobile: tapGesture
		String elementId = ((RemoteWebElement)element).getId();
		Map<String, Object> params = new HashMap<String, Object>();
		params.put("elementId", elementId);
		jse.executeScript("mobile: clickGesture", Map.of(
				"elementId", params));
	}

	/**
	 * @description this method is used for tap on given coordinates.
	 * @param x <code>int</code>
	 * @param y <code>int</code>
	 */
	public static void tapOnCoordinates(int x, int y) {
		// Gesture - mobile: tapGesture
		Map<String, Object> params = new HashMap<String, Object>();
		params.put("x", x);
		params.put("y", y);
		jse.executeScript("mobile: clickGesture", params);
	}

	/**
	 * @description this method is used for long press on element.
	 * @param element {@link WebElement}
	 */
	public static void longPressOnElement(WebElement element) {
		// Gesture - mobile: longPressGesture
		String elementId = ((RemoteWebElement)element).getId();
		Map<String, Object> params = new HashMap<String, Object>();
		params.put("elementId", elementId);
		params.put("duration", 2000);
		jse.executeScript("mobile: longPressGesture", params);
	}

	/**
	 * @description this method is used for long press on element until time.
	 * @param element {@link WebElement}
	 * @param seconds <code>int</code>
	 */
	public static void longPressOnElementUntilTime(WebElement element, int seconds) {
		// Gesture - mobile: longPressGesture
		String elementId = ((RemoteWebElement)element).getId();
		Map<String, Object> params = new HashMap<String, Object>();
		params.put("elementId", elementId);
		params.put("duration", seconds*1000);
		jse.executeScript("mobile: longPressGesture", params);
	}
	
	/**
	 * @description this method is used for long press on given coordinates.
	 * @param x <code>int</code>
	 * @param y <code>int</code>
	 */
	public static void longPressOnCoordinates(int x, int y) {
		// Gesture - mobile: longPressGesture
		Map<String , Object> params = new HashMap<String, Object>();
		params.put("x", x);
		params.put("y", y);
		params.put("duration", 2000);
		jse.executeScript("mobile : longPressGesture", params);
	}
	
	/**
	 * @description this method is used for double click on element.
	 * @param element {@link WebElement}
	 */
	public static void doubleClickOnElement(WebElement element) {
		// Gesture - mobile: doubleClickGesture
		String elementId = ((RemoteWebElement)element).getId();
		Map<String, Object> params = new HashMap<String, Object>();
		params.put("elementId", elementId);
		jse.executeScript("mobile: doubleClickGesture", params);
	}
	
	/**
	 * @description this method is used for double on coordinates.
	 * @param x <code>int</code>
	 * @param y <code>int</code>
	 */
	public static void doubleClickOnCoordinates(int x, int y) {
		// Gesture - mobile: doubleClickGesture
		Map<String, Object> params = new HashMap<String, Object>();
		params.put("x", x);
		params.put("y", y);
		jse.executeScript("mobile: doubleClickGesture", params);
	}
	
	/**
	 * @descrition this method is used for swipe on element.
	 * @param element   {@link WebElement}
	 * @param direction {@link Direction}
	 */
	public static void swipeOnElement(WebElement element, Direction direction) {
		// Gesture- mobile: swipeGesture
		String elementId = ((RemoteWebElement)element).getId();
		Map<String , Object> params = new HashMap<String, Object>();
		params.put("elementId", elementId);
		switch (direction) {
		case UP:
			params.put("direction", Direction.UP.getDirectionValue());
			break;
		case DOWN:
			params.put("direction", Direction.DOWN.getDirectionValue());
			break;
		case LEFG:
			params.put("direction", Direction.LEFG.getDirectionValue());
			break;
		case RIGHT:
			params.put("direction", Direction.RIGHT.getDirectionValue());
			break;
		default:
			throw new IllegalArgumentException("Invalid direction: " + direction);
		}
		params.put("percent", 0.75);
		jse.executeScript("mobile: swipeGesture", params);
	}
	
	/**
	 * @description this method is ussed for swipe by coordinates.
	 * @param direction {@link Direction}
	 * @param percent   <code>double</code>
	 */
	public static void swipeByCoordinates(Direction direction, double percent) {
		// Gesture - mobiel: swipeGesture
		Map<String , Object> params = new HashMap<String, Object>();
		params.put("left", 0);
		params.put("top", 0);
		params.put("width", width);
		params.put("height", height);
		switch (direction) {
		case UP:
			params.put("direction", Direction.UP.getDirectionValue());
			break;
		case DOWN:
			params.put("direction", Direction.DOWN.getDirectionValue());
			break;
		case LEFG:
			params.put("direction", Direction.LEFG.getDirectionValue());
			break;
		case RIGHT:
			params.put("direction", Direction.RIGHT.getDirectionValue());
			break;
		default:
			throw new IllegalArgumentException("Invalid direction: " + direction);
		}
		params.put("percent", percent);
		jse.executeScript("mobile: swipeGesture", params);	
	}
	
	/**
	 * @descriotion this method is used for swipe screen until element is visible.
	 * @param element   {@link WebElement}
	 * @param direction {@link Direction}
	 * @param percent   <code>int</code>
	 * @param maxSwipes <code>int</code>
	 */
	public static void swipeUntilElementIsVisible(WebElement element, Direction direction, double percent, int maxSwipes) {
		// Gesture - mobile : scrollGesture
        Map<String, Object> params = new HashMap<>();
        params.put("left", 0);
        params.put("top", 0);
        params.put("width", driver.manage().window().getSize().width);
        params.put("height", driver.manage().window().getSize().height);
        params.put("direction", direction);
        params.put("percent", percent);
		do {
			try {
				element.isDisplayed();
				break;
			} catch (Exception ignore) {
		        jse.executeScript("mobile: scrollGesture", params);
				maxSwipes--;
				if(maxSwipes < 1)
					throw new IllegalArgumentException("Element is not found, pelase check here " + ignore.getMessage());
			}
		}while(maxSwipes>1);	
	}
	
	/**
	 * @description this method is used for drag elemnt to another element.
	 * @param source {@link WebElement}
	 * @param target {@link WebElement}
	 */
	public static void dragElementToElement(WebElement source, WebElement target) {
		// Gesture - mobile : dragGesture
		String elementId = ((RemoteWebElement)source).getId();
		String endElementId = ((RemoteWebElement)target).getId();
		Map<String, Object> params = new HashMap<String, Object>();
		params.put("elementId", elementId);
		params.put("endElementId", endElementId);
		jse.executeScript("mobile: dragGesture", params);
	}
	
	/**
	 * @description this method is used for drag elemnt to the point.
	 * @param element {@link WebElement}
	 * @param x       <code>int</code>
	 * @param y       <code>int</code>
	 */
	public static void dragElementToPoint(WebElement element, int x, int y) {
		// Gesture - mobile: dragGesture
		String elementId = ((RemoteWebElement)element).getId();
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("elementId", elementId);
		param.put("endX", x);
		param.put("endY", y);
		param.put("speed", 1000);
		jse.executeScript("mobile: dragGesture", param);
	}
	
	/**
	 * @description this method is used for drop element to target elemet.
	 * @param source {@link WebElement}
	 * @param target {@link WebElement}
	 */
	public static void dropElementToTarget(WebElement source, WebElement target) {
		// Gesture - mobile: dropGesture
		String elementId = ((RemoteWebElement)source).getId();
		String endElementId = ((RemoteWebElement)target).getId();
		Map<String, Object> params = new HashMap<String, Object>();
		params.put("elementId", elementId);
		params.put("endElementId", endElementId);
		params.put("speed", 1000);
		jse.executeScript("mobile: dropGesture", params);
	}
	
	/**
	 * @description this method is used for drop the element at points.
	 * @param source {@link WebElement}
	 * @param x      <code>int</code>
	 * @param y      <code>int</code>
	 */
	public static void dropElementAtPoints(WebElement source, int x, int y) {
		// Gesture - mobile: dropGesture
		String elementId = ((RemoteWebElement)source).getId();
		Map<String, Object> params = new HashMap<String, Object>();
		params.put("elementId", elementId);
		params.put("endX", x);
		params.put("endY", y);
		params.put("speed", 1000);
		jse.executeScript("mobile: dropGesture", params);
	}
}