package abstactClassesAndInterfaces;

@FunctionalInterface
public interface Dog {

	public String barks();

	default void plays() {
		System.out.println("Dog is playing");
	}

}
