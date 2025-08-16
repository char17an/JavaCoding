package charan;
import java.util.Scanner;

public class SelectionSort {

 public static void main(String[] args) {
 
	 Scanner sc=new Scanner(System.in);

	 int arr[]=new int[7];

  for(int i=0;i<7;i++)
  {
	  System.out.println("Enter element "+i+":");
	  arr[i]=sc.nextInt();
  }
  
  System.out.println("Before sorting:");
  for(int nums : arr) 
  {
	  System.out.print(nums+" ");
  }
  
		int size=arr.length;
		int temp=0;
		int minIndex=-1;
		
		for(int i=0;i<size-1;i++)
		{
			minIndex=i;
			for(int j=i+1;j<size;j++)
			{
				if(arr[minIndex]>arr[j]) 
				{
					minIndex=j;
				}
			}
				temp=arr[minIndex];
				arr[minIndex]=arr[i];
				arr[i]=temp;
				
		}
		
		System.out.println();
		System.out.println("After sorting:");
		for(int n : arr) {
			System.out.print(n+" ");
		}
		
		sc.close();
	}
}
