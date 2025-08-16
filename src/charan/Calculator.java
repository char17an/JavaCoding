package charan;
import java.util.Scanner;

public class Calculator
{
	public static void main(String args[])
  {
	Scanner sc = new Scanner(System.in);
		int num1,num2;
		int sum,difference,product,remainder;
		float quotient;
		
		System.out.println("Enter num 1:");
		num1=sc.nextInt();
		System.out.println("Enter num 2:");
		num2=sc.nextInt();
		
		System.out.println("Enter 1 for addition");
		System.out.println("Enter 2 for subtraction");
	    System.out.println("Enter 3 for multiplication");
	    System.out.println("Enter 4 for division");
	    System.out.println("Enter 5 for remainder");
	    System.out.println("Enter your choice:");
	    int choice=sc.nextInt();
		
	    switch(choice) {
	    case 1:
	    	sum=num1+num2;
	    	System.out.println("The sum is:"+sum);
	    	break;
	    case 2:
	    	difference=num1-num2;
	    	System.out.println("The diffrence is:"+difference);
	    	break;
	    case 3:
	    	product=num1*num2;
	    	System.out.println("The product is:"+product);
	    	break;
	    case 4:
	    	try {
		    	quotient=num1/num2;
		    	System.out.println("The qoutient is:"+quotient);
	    	}catch(Exception e) {
	    		System.out.print("Cannot divide number by 0");
	    	}
	    	break;
	    case 5:
	    	 remainder=num1%num2;
	    	System.out.println("The remainder is:"+remainder);
	    	break;
	    default:
	    	System.out.println("Invalid input");

	    }
	    	
  }

}
