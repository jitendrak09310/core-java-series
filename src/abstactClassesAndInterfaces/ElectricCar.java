package abstactClassesAndInterfaces;
//class to class

//interface to interface  -- we will have to use extend
//
//if different -- class to interface or interface to class - use implements for inheritation.

public class ElectricCar extends Vehicle {

	private int batteryCapacity;

	public ElectricCar(String brand, int year, int batteryCapacity) {
		super(brand, year);
		this.batteryCapacity = batteryCapacity;
	}

	@Override
	public double fuelEfficiency() {
		return batteryCapacity * 6.5;
	}

	@Override
	public String getType() {

		return "Electric Car";
	}

	public static void main(String[] args) {

		ElectricCar electricCar = new ElectricCar("Hoshimaru", 2015, 15);
		double fuelEfficiency = electricCar.fuelEfficiency();
		System.out.println(fuelEfficiency);
	}
}
