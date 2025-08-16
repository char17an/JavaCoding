package charan;

import java.util.Scanner;

public class Max 
{
	public static void main(String args[])
	{
	
		Scanner sc = new Scanner(System.in);
		int a,b;
		
		System.out.println("Enter value of a:");
		a = sc.nextInt();
		System.out.println("Enter value of b:");
		b = sc.nextInt();
		
		
		if (a > b) {
			System.out.println(a + "Is bigger");
		           }
		 else
		   System.out.println(b + "is bigger");
	
	}
	
}
