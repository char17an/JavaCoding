package charan;
import java.util.Scanner;

public class SumOfArrayElements {
	
public static void main(String[] args)
  {
	Scanner sc=new Scanner(System.in);
	
	System.out.println("Enter length of array:");
	int size=sc.nextInt();
	
	int arr[]=new int[size];
	
     for(int i=0;i<size;i++) {
		System.out.println("enter array elements["+i+"]");
	    arr[i]=sc.nextInt() ;
	    
	}
	
	int sum=0;
	
     for(int i=0;i<size;i++)
     {
    	 sum=sum+arr[i];
    	 
     }
  System.out.println("The sum of elemnts in the array is:"+sum);
  }
}
