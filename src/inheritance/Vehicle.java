package inheritance;

public class Vehicle {

	String type;
	int speed;

	public Vehicle(String type, int speed) {
		this.type = type;
		this.speed = speed;
	}

	void display() {
		System.out.println(type + " @ " + speed + " km/h");
	}

}
