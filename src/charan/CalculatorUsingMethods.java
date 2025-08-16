package charan;
import java.util.Scanner;

public class CalculatorUsingMethods {

void addition(int a,int b)
  {
	
	int sum=a+b;
	System.out.println("Sum is:"+sum);
	
   }
	void subtraction(int a,int b) {
		int difference=a-b;
		System.out.println("Difference is:"+difference);
		
	}
	
	int multiplication(int a,int b) {
		int product=a*b;
		return product;
	}
	
	float division(int a,int b) {
		float quotient=a/b;
		return quotient;
	}
	
	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		int num1,num2;
		
		System.out.println("Enter numbers");
		
		System.out.println("num1:");
		num1=sc.nextInt();
		
		System.out.println("num2:");
		num2=sc.nextInt();
		
		 CalculatorUsingMethods obj= new  CalculatorUsingMethods();
		obj.addition(num1, num2);
		obj.subtraction(num1, num2);
		
		int product=obj.multiplication(num1, num2);
		System.out.println("Product is:"+product);
		
		float quotient= obj.division(num1, num2);
		System.out.println("quotient is:"+quotient);
		
		
	}
 }
