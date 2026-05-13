package inheritance;

public class Dog extends Animal implements A {
	private String breed;

	public Dog(String name, int age, String breed) {
		super(name, age);
		this.breed = breed;
	}

	public void bark() {
		System.out.println(name + " says woof  !..");
	}

	@Override
	public String toString() {
		return "Dog [breed=" + breed + "]";
	}

	public static void main(String[] args) {
		Dog dog = new Dog("Tony", 3, "Indian");
		dog.eat();
		dog.bark();
		dog.sleep();
		System.out.println(dog);
	}
}
