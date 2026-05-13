package encapsulation;

public class Employee {

	private int id;
	private String name;
	private double salary;

	public Employee(int id, String name, double salary) {
		super();
		this.id = id;
		this.name = name;
		this.salary = salary;
	}

	// getter
	public double getSalary() {
		return salary;
	}

	public void setSalary(double salary) {
		if (salary < 0) {
			throw new IllegalArgumentException("Salary can't be negative.");
		}
		this.salary = salary;
	}

	public String getname() {
		return name;
	}

	public void setName(String name) {
		if (name == null || name.isBlank()) {
			throw new IllegalArgumentException("Name can't be null or Empty");
		}

		this.name = name;
	}

	public static void main(String[] args) {
		Employee employee = new Employee(1, "Jitendra", 2500000);
		employee.setName("Harvey spectre");
		employee.setSalary(10000);

		System.out.println(employee.getname() + " Salary is  " + employee.getSalary());

	}
}
