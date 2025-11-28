package generic;

import java.time.Duration;
import java.util.Arrays;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Pause;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.PointerInput.Kind;
import org.openqa.selenium.interactions.PointerInput.MouseButton;
import org.openqa.selenium.interactions.Sequence;

import enums.Direction;
import io.appium.java_client.AppiumDriver;


public class W3CActions {

	private static AppiumDriver driver = BaseTest.appiumDriver;
	private static int screenWidth;
	private static int screenHeight;
	private static Dimension dimension;
	private static PointerInput finger;
	private static Sequence actions;


	static {
		dimension = driver.manage().window().getSize();
		screenWidth = dimension.getWidth();
		screenHeight = dimension.getHeight();
	}

	/**
	 * @description this method is used for tap on the element.
	 * @param element {@link WebElement}
	 */
	public static void tapOnElement(WebElement element) {
		Dimension dimension = element.getSize();
		int x = dimension.width/2;
		int y = dimension.height/2;
		finger = new PointerInput(PointerInput.Kind.MOUSE, "finger");
		actions = new Sequence(finger, 1);
		actions.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), x, y))
		.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()))
		.addAction(new Pause(finger, Duration.ofMillis(50)))
		.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
		driver.perform(Arrays.asList(actions));
	}

	/**
	 * @description this method is used for tap on coordinates.
	 * @param x <code>int</code>
	 * @param y <code>int</code>
	 */
	public static void tapOnCoordinates(int x, int y) {
		finger = new PointerInput(PointerInput.Kind.MOUSE, "finger");
		actions = new Sequence(finger, 1);
		actions.addAction(finger.createPointerMove(Duration.ZERO,PointerInput.Origin.viewport(),x, y ))
		.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()))
		.addAction(new Pause(finger, Duration.ofMillis(50)))
		.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
		driver.perform(Arrays.asList(actions));
	}

	/**
	 * @description this method is used for long press on element.
	 * @param element {@link WebElement}
	 * @param seconds <code>int</code>
	 */
	public static void longPressOnElement(WebElement element, int seconds) {
		Dimension dimension = element.getSize();
		int x = dimension.getWidth()/2;
		int y = dimension.getHeight()/2;
		finger = new PointerInput(Kind.MOUSE, "finger");
		actions = new Sequence(finger, 1);
		actions.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), x,y))
		.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()))
		.addAction(new Pause(finger, Duration.ofSeconds(seconds)))
		.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
		driver.perform(Arrays.asList(actions));
	}

	/**
	 * @description this method is used for long press on coordinate.
	 * @param x       <code>int</code>
	 * @param y       <code>int</code>
	 * @param seconds <code>int</code>
	 */
	public static void longPressOnCoordinates(int x, int y, int seconds) {
		finger = new PointerInput(Kind.MOUSE, "finger");
		actions = new Sequence(finger, 1);
		actions.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), x, y))
		.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()))
		.addAction(new Pause(finger, Duration.ofSeconds(seconds)))
		.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
		driver.perform(Arrays.asList(actions));
	}

	/**
	 * @descripion this method is used for swipe the secreen up or down.
	 * @param direction       {@link Direction}
	 * @param swipePercentage <code>double</code>
	 */
	public static void swipeUpOrDown(Direction direction, double swipePercentage) {
		int x, startY, endY;
		switch (direction) {
		case UP:
			x = (int)screenWidth/2;
			startY = (int)(screenHeight*0.8);
			endY = (int)(startY - screenHeight*swipePercentage);
			break;
		case DOWN:
			x = (int)screenWidth/2;
			startY = (int)(screenHeight*0.2);
			endY = (int)(startY + screenHeight*swipePercentage);
			break;
		default:
			throw new IllegalArgumentException(direction + " is not matched...");
		}
		finger = new PointerInput(Kind.MOUSE, "finger");
		actions = new Sequence(finger, 1);
		actions.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), x, startY))
		.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()))
		.addAction(finger.createPointerMove(Duration.ofMillis(100), PointerInput.Origin.viewport(), x , endY))
		.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
		driver.perform(Arrays.asList(actions));
	}

	/**
	 * @descriont thid mehod is used for swipe the screen right or left.
	 * @param direction       {@link WebElement}
	 * @param swipePercentage <code>int</code>
	 */
	public static void swipeRightOrLeft(Direction direction, double swipePercentage) {
		int startX, y, endX;
		switch (direction) {
		case LEFG:
			startX = (int)(screenWidth*0.8);
			endX = (int) (screenWidth * (1 - swipePercentage));
			y = (int) screenHeight/2;
			break;
		case RIGHT:
			startX = (int)(screenWidth*0.2);
			endX = (int)(screenWidth*swipePercentage);
			y = (int) screenHeight/2;
			break;
		default:
			throw new IllegalArgumentException(direction + " is not matched...");
		}
		finger = new PointerInput(Kind.MOUSE, "finger");
		actions = new Sequence(finger, 1);
		actions.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), startX, y))
		.addAction(finger.createPointerDown(PointerInput.MouseButton.BACK.LEFT.asArg()))
		.addAction(finger.createPointerMove(Duration.ofMillis(100),PointerInput.Origin.viewport(), endX, y))
		.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
		driver.perform(Arrays.asList(actions));
	}

	/**
	 * @description this method is used for scrool up or down until element is visible.
	 * @param element   {@link WebElement}
	 * @param direction {@link Direction}
	 * @param maxScroll <code>int</code>
	 */
	public static void scrollUntilVisibleUporDown(WebElement element, Direction direction , int maxScroll){
		int i = 0;
		while(i <= maxScroll) {
			try {
				element.isDisplayed();
				return;
			} catch (Exception ignore) {
				if(maxScroll == i)
					throw new IllegalArgumentException("element is not found within "+maxScroll+" scrolls :: please check here ==> "+ignore.getMessage());
				swipeUpOrDown(direction, 1);
				i++;
			}
		}
	}
	
	/**
	 * @description this method is used for scrool right or left until element is visible .
	 * @param element   {@link WebElement}
	 * @param direction {@link Direction}
	 * @param maxScroll <code>int</code>
	 */
	public static void scrollUntilVisibleRightOrLeft(WebElement element, Direction direction , int maxScroll){
		int i = 0;
		while(i <= maxScroll) {
			try {
				element.isDisplayed();
				return;
			} catch (Exception ignore) {
				if(maxScroll == i)
					throw new IllegalArgumentException("element is not found within "+maxScroll+" scrolls :: please check here ==> "+ignore.getMessage());
				swipeRightOrLeft(direction, 1);
				i++;
			}
		}
	}
	
	/**
	 * @description this method is used for drag and drop.
	 * @param startX <code>int</code>
	 * @param startY <code>int</code>
	 * @param endX   <code>int</code>
	 * @param endY   <code>int</code>
	 */
	public static void dragAndDrop(int startX, int startY, int endX, int endY) {
		finger = new PointerInput(Kind.MOUSE, "finger");
		actions = new Sequence(finger, 1);
		actions.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), startX, startY))
		.addAction(finger.createPointerDown(MouseButton.LEFT.asArg()))
		.addAction(finger.createPointerMove(Duration.ofMillis(600), PointerInput.Origin.viewport(), endX, endY))
		.addAction(finger.createPointerUp(MouseButton.LEFT.asArg()));
		driver.perform(Arrays.asList(actions));
	}
	
	/**
	 * @description this method is used for drag and drop elements.
	 * @param source {@link WebElement}
	 * @param target {@link WebElement}
	 */
	public static void dragAndDropElements(WebElement source, WebElement target) {
		Dimension sourceDimensions = source.getSize();
		int startX = sourceDimensions.getWidth()/2;
		int startY = sourceDimensions.getHeight()/2;
		Dimension targetDimensions = target.getSize();
		int endX = targetDimensions.getWidth()/2;
		int endY = targetDimensions.getHeight()/2;
		dragAndDrop(startX, startY, endX, endY);
	}
}











