package overloadingDeepDive;

public class BoxingDemo {
//
//	public void method(int x) {
//		System.out.println("Primitive Int ");
//	}
	
	public void method(long x) {
		System.out.println("Primitive long ");
	}

	public void method(Integer x) {
		System.out.println("Integer Wrapper ");
	}

	public static void main(String[] args) {
		BoxingDemo b = new BoxingDemo();
		b.method(5);
		b.method(new Integer(5));
	}

}
