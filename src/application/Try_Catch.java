package application;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.InputMismatchException;
import java.util.Locale;
import java.util.Scanner;

public class Try_Catch {
	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		
		//method1();
		finallyBlock();
		
		System.out.println("End of program");
	}
	
	public static void method1() {
		System.out.println("***METHOD 1 START***");
		method2();
		System.out.println("***METHOD 1 END***");
	}
	
	public static void method2() {
		System.out.println("***METHOD 2 START***");
		Scanner sc = new Scanner(System.in);
		
		try {			
			String[] vect = sc.nextLine().split(" ");
			int position = sc.nextInt();
			System.out.println(vect[position]);
		}
		catch (ArrayIndexOutOfBoundsException e) {
			System.out.println("Invalid position!");
			e.printStackTrace();
		}
		catch (InputMismatchException e) {
			System.out.println("Input error!");
		}
		
		sc.close();
		System.out.println("***METHOD 2 END***");
	}
	
	public static void finallyBlock() {
		File file = new File("C:\\temp\\in.txt");
		Scanner sc = null;
		
		try {
			sc = new Scanner(file);
			while (sc.hasNextLine()) {
				System.out.println(sc.nextLine());
			}
		}
		catch (FileNotFoundException e) {
			System.out.println("Error opening file: " + e.getMessage());
		} 
		finally {
			if (sc != null) {				
				sc.close();
			}
		}
		
		
		
		sc.close();
	}
}
