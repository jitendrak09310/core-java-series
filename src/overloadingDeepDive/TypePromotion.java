package overloadingDeepDive;

public class TypePromotion {
	public void show(int x) {
		System.out.println("Int : " + x);
	}

	public void show(long x) {
		System.out.println("long : " + x);
	}

	public void show(double x) {
		System.out.println("double : " + x);
	}

	public static void main(String[] args) {
		TypePromotion tp = new TypePromotion();
		tp.show(10);
		tp.show(10L);
		tp.show(10.0);

		byte b = 4;
		tp.show(b);

	}
}
