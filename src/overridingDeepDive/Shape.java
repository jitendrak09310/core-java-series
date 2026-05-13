package overridingDeepDive;

public class Shape {
	protected void draw() {
		System.out.println("Drawing the shape");
	}

	public double area() {
		return 0;
	}

	public static void main(String[] args) {
		Shape[] shapes = { new Shape(), new Circle(6), new rectangle(4, 3) };

		for (Shape s : shapes) {
			s.draw();
			System.out.println("Area : " + s.area());
		}
	}

}

class Circle extends Shape {

	private double r;

	Circle(double r) {
		this.r = r;
	}

	@Override
	final public void draw() {
		System.out.println("Drawing Circle");
	}

	@Override
	public double area() {
		return Math.PI * r * r;
	}

}

class rectangle extends Shape {

	private double l;
	private double b;

	public rectangle(double l, double b) {
		this.l = l;
		this.b = b;
	}

	@Override
	public void draw() {
		System.out.println("Drawing Rectangle");
	}

	@Override
	public double area() {
		return l * b;
	}

}
