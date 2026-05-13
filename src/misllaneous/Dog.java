package misllaneous;

public class Dog extends Animal {

	private String name;
	private int age;
	private String breed;

	public Dog(String name, int age, String breed) {
		this.name = name;
		this.age = age;
		this.breed = breed;
	}

	public Dog() {

	}

	public static void main(String[] args) {
		Animal a = new Dog(); // upcasting

		System.out.println(a instanceof Dog);
		System.out.println(a instanceof Animal);
//		System.out.println(a instanceof Cat);
		System.out.println(null instanceof Dog); // null is never instance of

		// casting

		Animal an = new Dog("Tony", 3, "Labrador"); // this is safe to upcast.
		Animal cat = new Cat();
		Animal c = (Cat) cat; // this is not safe.

		Dog g = (Dog) an; // safe because an is an object of dog.

		if (an instanceof Dog) {
			System.out.println();
		} else {

		}

	}

}
