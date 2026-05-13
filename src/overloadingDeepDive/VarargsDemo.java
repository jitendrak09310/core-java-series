package overloadingDeepDive;

public class VarargsDemo {

	public void show(int x) {
		System.out.println("Single int: " + x);
	}

	public void show(int... x) {
		System.out.println("varargs: " + x.length + " args");
	}

	public static void main(String[] args) {
		VarargsDemo vd = new VarargsDemo();
		vd.show(10);
		vd.show(10, 20);
		vd.show(10, 20, 30);
	}
	
//	exact match > Widening > autoboxing > Varargs

}
