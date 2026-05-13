package inheritance;

public class Polymorphism {
//overloading - compile time polymorphism (Static Binding)
	public static void getName() {
		System.out.println("JItendra");
	}

	public String getName(String str) {
		return "jitendra";
	}

	private void getName(int a, double b) {
		System.out.println("THis is int and double");
	}

	private void getName(double a, int b) {
		System.out.println("THis is int and double");
	}
}
