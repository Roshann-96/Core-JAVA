/*
1. Problem:
Move all 0’s to the end of the array without changing the order of non-zero elements.
Input: arr = [0, 1, 0, 3, 12]
Output: arr = [1, 3, 12, 0, 0]

*/
public class MOVEZEROS
{
	public static void main(String x[])           // 
	{
		int a[] = { 0,1,0,3,12 };
		int j = 0;       // ind
		
		for(int i=0; i<a.length; i++)
		{
			if( a[i] != 0 )
			{
			   	 int temp = a[i];
				 a[i] = a[j];
				 a[j] = temp;
				 
				 j++;
			}
		}
		
		for(int i=0; i<a.length; i++)
		{
			System.out.printf(" %d ", a[i]);
		}
	}
}