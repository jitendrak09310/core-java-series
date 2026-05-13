package overridingDeepDive;

public class Parent1 {

	public static void staticMethod() {
		System.out.println("parent static method");
	}

	public void instanceMethod() {
		System.out.println("parent instance method");
	}

	public static void main(String[] args) {
		Parent1 child = new Child(); // if there are static - will follow the reference class method would be called.

		child.staticMethod();
		child.instanceMethod();

	}

}

class Child extends Parent1 {
	public static void staticMethod() {
		System.out.println("Child static method"); // this is method Hiding not overriding
	}

	@Override
	public void instanceMethod() {
		System.out.println("Child instance method"); // This is pure overriding
	}

}
