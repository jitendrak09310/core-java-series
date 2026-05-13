package abstactClassesAndInterfaces;

public abstract class Vehicle {
	// fields
	protected String brand;
	protected int year;

	// abstract classes can have constructors,.
	public Vehicle(String brand, int year) {
		this.brand = brand;
		this.year = year;
	}

	// Abstract methods -- must be overridden
	public abstract double fuelEfficiency();

	public abstract String getType();

	public void printInfo() {
		System.out.println(getType() + " : " + brand + " (" + year + " )" + "Effieciency " + fuelEfficiency() + "km/L");
	}

}
