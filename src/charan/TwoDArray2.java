package charan;

public class TwoDArray2 {

	public static void main(String args[])
	{
		int arr[]= {1,2,3,4,5};
		
		for(int i=0;i<5;i++) {
			System.out.print(arr[i]+" ");
			
		}
		System.out.println();
		
		System.out.println("Two D-array:");
		int arr2[][]= {{1,2,3},{4,5,6},{7,8,9}};
		
		for(int i=0;i<3;i++) {
			
			for(int j=0;j<3;j++) {
			System.out.print(arr2[i][j]+" ");	
			             }
			 
			   System.out.println("");
			
			
		}
	}
}
