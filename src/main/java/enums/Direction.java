package enums;

public enum Direction {

	UP("up"),DOWN("down"),LEFG("left"), RIGHT("right");

	String direction;

	Direction(String direction) {
		this.direction = direction;
	}

	public String getDirectionValue() {
		return direction;
	}
}
