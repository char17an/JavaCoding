package charan;

public class TwoDArray
{

	public static void main(String args[])
    	{

		int arr[][]= new int[3][3];
		System.out.println("Initial");
		
		for(int i=0;i<3;i++)
		{
			for(int j=0;j<3;j++)
			{
				arr[i][j]=0;
			System.out.print(arr[i][j]+" ");
			}
			System.out.println();
		}
		
		int num=1;
		
		System.out.println();
		
		
		for(int i=0;i<3;i++)
		{
			for(int j=0;j<3;j++)
			{
				arr[i][j]=num;
				System.out.print(arr[i][j]+" ");
				num++;
			}
			System.out.println();
		}
		
		
	     }
}
	
