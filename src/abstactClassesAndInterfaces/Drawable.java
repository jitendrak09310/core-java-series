package abstactClassesAndInterfaces;

public interface Drawable {

	int DEFAULT_COLOR = 0X000000;

	void draw();

	void resize(double factor);

	default void printDescription() {
		System.out.println("This is interface..");
	}
	
//	static Drawable createDrawable() {
////		return new Circle()
//	}
}
