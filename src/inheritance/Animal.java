package inheritance;

public class Animal {

	protected String name;
	protected int age;

	Animal() {

	}

	public Animal(String name, int age) {
		super();
		this.name = name;
		this.age = age;
	}

	@Override
	public String toString() {
		return "Animal [name=" + name + ", age=" + age + "]";
	}

	public void eat() {
		System.out.println(name + " is Eating.");
	}

	public void sleep() {
		System.out.println(name + " is Sleeping.");
	}

}
