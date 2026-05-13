package exceptions;

import java.io.BufferedReader;
import java.io.FileReader;

public class ExceptionDemo {
	public static void main(String[] args) {

		try {
			int[] arr = new int[5];
			arr[10] = 1; // arrayoutofboundexception
		} catch (ArrayIndexOutOfBoundsException e) {
			System.out.println("Caught :" + e.getMessage());
			System.exit(0);// with system.exit finally will never run.
		} catch (Exception e) {
			System.out.println("General Exception :" + e.getMessage());
		} finally {
			System.out.println("Finally will always executes.. ");// 
		}
		
		
		
//		BufferedReader br  = new BufferedReader(new FileReader(Test.text));
//		
//		br.close();
//		
////		try(BufferedReader br  = new BufferedReader(new FileReader(Test.text));) {
//			
//		} catch (Exception e) {
//			// TODO: handle exception
//		}
	}

}
