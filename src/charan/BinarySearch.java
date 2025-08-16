package charan;

import java.util.Scanner;

public class BinarySearch {

	public static void main(String[] args) {
		
		Scanner sc= new Scanner(System.in);
		
		int arr[]= new int[10];
		int key;
		
		for(int i=0;i<10;i++) {
			System.out.println("Enter element["+i+"](in ascending order)");
			arr[i]=sc.nextInt();
			}
		System.out.println("Enter element to find");
		key=sc.nextInt();
		
		int index=-1;
		int low=0;
		int high=arr.length-1;
		while(low<=high)
		{
			int mid=(low+high)/2;
			if(arr[mid]==key) {
				 index=mid;
				 break;
			}
			else if(key<arr[mid]) {
				high=mid-1;
			}
			else {
				low=mid+1;
			}
		}
	    if(index!=-1) {
		System.out.println("Element found at:"+index);
	    }
	    else
	    	System.out.println("Element not found");
	    sc.close();
	}


}
