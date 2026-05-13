package basicJava;

public class HelloWorld {
	static int count = 0;

	public static void main(String[] args) {
		System.out.println("Hello World");
		for (int i = 0; i < 10; i++) {
			count++;// 1
			System.out.println(count);
		}

	}

}
