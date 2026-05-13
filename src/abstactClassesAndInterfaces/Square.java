package abstactClassesAndInterfaces;

public class Square implements Drawable, Resizable {

	private double side;

	public Square() {
		this.side = side;
	}

	@Override
	public double getSize() {
		return side;
	}

	@Override
	public void draw() {
		System.out.println("Drawing is complete." + side);
	}

	@Override
	public void resize(double factor) {
		side = side * factor;

	}

}
