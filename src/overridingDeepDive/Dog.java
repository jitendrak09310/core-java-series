package overridingDeepDive;

public class Dog extends Animal {
	@Override
	public Dog create() { // dog is the subtype of Animal -- which is valid covariant.
		return new Dog();
	}

	public static void main(String[] args) {
		Animal a = new Dog();
		Animal newAnimal = a.create(); // returns the instance of dog at runtime
	}
}
