package com.ritik;

import java.util.Scanner;

public class AddSubtMultyDivi {

	public static void main(String[] args) {
		
		Scanner sc= new Scanner(System.in);
		
		System.out.print("First Number = ");
		int a = sc.nextInt();
		System.out.print("Second Number = ");
		int b = sc.nextInt();
		
		int add = a+b;
		System.out.println("Addition of two number is = "+add);
		
		int subt = a-b;
		System.out.println("Subtraction of two number is = "+subt);
		
		int multy = a*b;
		System.out.println("Multiplication of two no is = "+multy);
		
		int div = a/b ;
		System.out.println("Division of two no is = "+div);
		
		sc.close();
		

	}

}
