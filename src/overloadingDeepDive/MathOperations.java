package overloadingDeepDive;

public class MathOperations {
//same int type of parameters here
	public int add(int a, int b) {
		return a + b;
	}

	public int add(int a, int b, int c) {
		return a + b + c;
	}

//	different types of parameters

	public double add(double a, double b) {
		return a + b;
	}

	public String add(String a, String b) {
		return a + b;
	}

	// different parameters and different order

	public String format(int value, String label) {
		return value + ": " + label;
	}

	public String format(String label, int value) {
		return value + ": " + label;
	}

	// varargs overloading
	public int sum(int... numbers) {

		int total = 0;
		for (int n : numbers) {
			total += n;
		}
		return total;
	}

	public static void main(String[] args) {

		MathOperations m = new MathOperations();

		System.out.println(m.add(4, 6));
		System.out.println(m.add(4, 6, 8));
		System.out.println(m.add(4.5, 6.1));
		System.out.println(m.add("Jitendra", "Kashyap"));
		System.out.println(m.format(10, "Ten"));
		System.out.println(m.format("Twenty", 20));
		System.out.println(m.sum(1, 2, 3, 4, 5, 6));
	}

}
