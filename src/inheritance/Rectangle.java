package inheritance;

public class Rectangle extends Shape {

	private double width, length;

	public Rectangle(double width, double length) {
		super();
		this.width = width;
		this.length = length;
	}

	@Override
	public double area() {
		return width * length;
	}

	@Override
	public double perimeter() {
		return 2 * (length + width);
	}

	public static void main(String[] args) {
		Rectangle rectangle = new Rectangle(3, 2);
		System.out.println(rectangle.area());
		System.out.println(rectangle.perimeter());

	}

}
