package exceptions;

public class ExceptionRunAndCompile {

	public static void main(String[] args) {
		String str = null; // compile time will be syntax..

//		str.toUpperCase(); // after writing and when we run it.

		try {
			throw new InterruptedException();
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
//			e.printStackTrace();
			System.out.println("This is error " + e.getMessage());
		} catch (NullPointerException n) {

		} catch (Exception e) {
		} finally {
			System.out.println("finally");
		}
		// TODO: handle exception
	}

}
