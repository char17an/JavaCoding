package charan;

import java.util.Scanner;

public class InsertionSort {

	public static void main(String[] args) {
		
		Scanner sc= new Scanner(System.in);
		int arr[]=new int[5];
		
		for(int i=0;i<5;i++) {
			System.out.println("Enter element "+i);
			arr[i]=sc.nextInt();
		}
		
		System.out.println("Before sorting:");
		for(int nums : arr) {
			System.out.print(nums+" ");
		}
		
		
		for(int i=1;i<5;i++) 
		{
			int key=arr[i];
			 int j=i-1;
			 
		while(j>=0 && arr[j]>key)
		{
			arr[j+1]=arr[j];
			j--;
		}
		arr[j+1]=key;
		}
		
	System.out.println();
	System.out.println("After sorting");
	
	for(int nums : arr)
	{
	System.out.print(nums+" ");	
	}
	sc.close();
	}
}
