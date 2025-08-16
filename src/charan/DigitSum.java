package charan;
import java.util.Scanner;

public class DigitSum {

	public static void main(String[] args)
	{
		Scanner sc=new Scanner(System.in);
		
		int num;
		
		System.out.println("Enter number:");
		num=sc.nextInt();
		
		String s=Integer.toString(num);
		
		int len=s.length();
	
		System.out.println("Number of digits in the number is:"+len);
		
		if(len%2==0) {
			System.out.println("number of digits is even");
			
		}
		else 
			System.out.println("number of digits is odd");
		
	}
}
