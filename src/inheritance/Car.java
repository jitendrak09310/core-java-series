package inheritance;

public class Car extends Vehicle {
	String brand;

	public Car(String brand, int speed) {
		super(brand, speed); // call the vehicle constructor
		this.brand = brand;
	}

	public Car(String brand) {
		this(brand, 120);// call the car( string, int ) constructor
	}

	@Override
	void display() {
		super.display(); // call parent
		System.out.println("brand: " + brand);
	}

	public static void main(String[] args) {

		Car car = new Car("Porche", 200);
		car.display();

		Car car1 = new Car("Porche");
		car1.display();
	}
}
