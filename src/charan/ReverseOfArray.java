package charan;
import java.util.Scanner;

public class ReverseOfArray {

	public static void main(String[] args)
	{
		Scanner sc=new Scanner(System.in);
		
		//System.out.println("enter legth of array:");
		//int len=sc.nextInt();
		
	   
	    int arr2[]= {10,20,30,40,50,70};
	    
	    System.out.print("Original array is:[");
	    
	    for(int i=0;i<arr2.length;i++) {
	    	
	    System.out.print(+arr2[i]+" ");
	    }
	    
	    System.out.println("]");
	    
	    System.out.print("Reverse of the array is:[");
	    for(int i=arr2.length-1;i>=0;i--)
	    {
	    	System.out.print(arr2[i]+" ");
	    	
	    }
	    System.out.print("]");
	}
}
